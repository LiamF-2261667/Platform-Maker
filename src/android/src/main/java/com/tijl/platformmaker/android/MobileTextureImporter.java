package com.tijl.platformmaker.android;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.scenes.shared.material.OnTextureUpload;
import com.tijl.platformmaker.scenes.shared.material.TextureImporter;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;

import games.spooky.gdx.nativefilechooser.NativeFileChooser;
import games.spooky.gdx.nativefilechooser.NativeFileChooserCallback;
import games.spooky.gdx.nativefilechooser.NativeFileChooserConfiguration;
import games.spooky.gdx.nativefilechooser.android.AndroidFileChooser;;

public class MobileTextureImporter implements TextureImporter {
    // Attributes

    // Constructors

    // Interfaces
    private interface SuccessCallback {
        void onSuccess(FileHandle file);
    }

    // Methods
    /**
     * Import a texture
     */
    public void importAny(OnTextureUpload callback) {
        showFileDialog((FileHandle file) -> {
            try {
                // Crop texture
                Pixmap pixmap = new Pixmap(file);
                Pixmap croppedPixmap = new Pixmap(64, 64, pixmap.getFormat());
                croppedPixmap.drawPixmap(pixmap,
                    0, 0, pixmap.getWidth(), pixmap.getHeight(),
                    0, 0, croppedPixmap.getWidth(), croppedPixmap.getHeight()
                );
                Texture texture = new Texture(croppedPixmap);
                callback.success(texture);

                pixmap.dispose();
                croppedPixmap.dispose();
            }
            catch (Exception e) {
                new ErrorPopup("Kan file niet importeren", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportTexture.png").open();
            }
        });
    }

    private void showFileDialog(MobileTextureImporter.SuccessCallback callback) {
        // Configure the file chooser
        NativeFileChooserConfiguration config = new NativeFileChooserConfiguration();

        // Start from the user's dir
        config.directory = Gdx.files.absolute(Gdx.files.getExternalStoragePath());

        // Add the title
        config.title = "Kies het texture om te laden";

        // Filter to only allow images
        config.mimeFilter = "image/png";

        // Show the file dialog
        try {
            NativeFileChooser chooser = new AndroidFileChooser(AndroidLauncher.getInstance());

            chooser.chooseFile(config, new NativeFileChooserCallback() {
                @Override
                public void onFileChosen(FileHandle file) {
                    callback.onSuccess(file);
                }

                @Override
                public void onCancellation() {

                }

                @Override
                public void onError(Exception exception) {
                    new ErrorPopup("Kan bestand niet openen", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportTexture.png").open();
                }
            });
        }
        catch (Exception e) {
            new ErrorPopup("Kan level niet importeren", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportTexture.png").open();
        }
    }
}

