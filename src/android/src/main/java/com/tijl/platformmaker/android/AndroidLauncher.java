package com.tijl.platformmaker.android;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.PlatformMaker;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/** Launches the Android application. */
public class AndroidLauncher extends AndroidApplication {

    public static Context context;
    private static AndroidLauncher _instance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidApplicationConfiguration configuration = new AndroidApplicationConfiguration();
        configuration.useImmersiveMode = true; // Recommended, but not required.

        context = getContext();
        _instance = this;

        initialize(new PlatformMaker(), configuration);
        handleIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent); // Update the intent
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        if (Intent.ACTION_VIEW.equals(intent.getAction()) && intent.getData() != null) {
            Uri fileUri = intent.getData();
            String filePath = fileUri.getPath();

            try (InputStream inputStream = getContentResolver().openInputStream(fileUri)) {
                if (inputStream == null) return;

                File lvlFile = inputStreamToTemporaryFile(inputStream);

                MobileLevelImporter importer = new MobileLevelImporter();
                importer.importPackage(new FileHandle(lvlFile));
            }
            catch (Exception e) {
                System.err.println("Failed to import level package: " + filePath);
                e.printStackTrace();
                // ignored
            }
        }
    }

    private File inputStreamToTemporaryFile(InputStream inputStream) {
        File file = new File(context.getCacheDir(), "temp");

        // Write the input stream to the file
        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            return null;
        }

        return file;
    }

    public static AndroidLauncher getInstance() { return _instance; }
}
