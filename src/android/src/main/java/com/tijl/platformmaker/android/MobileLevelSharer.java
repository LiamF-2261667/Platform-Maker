package com.tijl.platformmaker.android;

import static com.tijl.platformmaker.android.AndroidLauncher.context;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.core.content.FileProvider;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.scenes.shared.level.FileManager;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenes.shared.level.LevelExporter;
import com.tijl.platformmaker.scenes.shared.level.LevelPackager;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;
import com.tijl.platformmaker.ui.popupsystem.WarningPopup.WarningPopup;

import java.io.File;
import java.io.IOException;

/**
 * Share a level on mobile
 */
public class MobileLevelSharer implements LevelExporter {
    // Attributes

    // Constructors

    // Methods
    /**
     * Export a level
     * @param level A level
     */
    public void export(Level level) {
        try {
            // Check if level has a goal
            LevelData levelData = level.getLevelData();

            if (!levelData.hasGoal()) {
                new WarningPopup(
                    "Waarschuwing",
                    "Dit level bevat geen doel. Het kan niet uitgespeeld worden!",
                    "icons/noFinish.png",
                    () -> {
                        try {
                            executeExport(level, levelData);
                        } catch (IOException e) {
                            new ErrorPopup("Kan level niet exporteren", "Er liep iets mis bij het exporteren van het gekozen level.", "icons/cannotShareLevel.png").open();
                        }
                    }
                ).open();
            }
            else {
                executeExport(level, levelData);
            }
        }
        catch (IOException e) {
            new ErrorPopup("Kan level niet exporteren", "Er liep iets mis bij het exporteren van het gekozen level.", "icons/cannotShareLevel.png").open();
        }
    }

    private void executeExport(Level level, LevelData levelData) throws IOException {
        // Get folder location
        String location = level.getFolderName();

        // Make temporary level store file
        File tempFolder = new File(context.getFilesDir(), "temp");
        tempFolder.mkdir();
        File tempLevel = new File(tempFolder.getPath(), levelData.getName() + ".lvl");
        FileHandle tempLevelHandle = new FileHandle(tempLevel);

        // Package the level folder
        LevelPackager packager = new LevelPackager();
        packager.pack(Gdx.files.local( FileManager.LEVELS_FOLDER + "/" + location), tempLevelHandle.file().getAbsolutePath());

        // Share the level
        Uri uri = FileProvider.getUriForFile(context, context.getPackageName(), tempLevel);

        Intent shareIntent = new Intent();
        shareIntent.setAction(Intent.ACTION_SEND);
        shareIntent.setType("application/octet-stream");
        shareIntent.putExtra(Intent.EXTRA_TEXT,
            "Dit is een level gemaakt met Platform Maker.\n" +
                "Download de app om het level te spelen: https://github.com/INF-Vakken-SENG-24-25/project-software-engineering-groep_1_tijl/releases");
        shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        context.startActivity(Intent.createChooser(shareIntent, "Level delen..."));
    }
}
