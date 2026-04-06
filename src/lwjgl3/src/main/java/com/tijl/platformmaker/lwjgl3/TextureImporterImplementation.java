package com.tijl.platformmaker.lwjgl3;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.scenes.shared.material.OnTextureUpload;
import com.tijl.platformmaker.scenes.shared.material.TextureImporter;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;

import java.io.File;

import games.spooky.gdx.nativefilechooser.NativeFileChooser;
import games.spooky.gdx.nativefilechooser.NativeFileChooserCallback;
import games.spooky.gdx.nativefilechooser.NativeFileChooserConfiguration;
import games.spooky.gdx.nativefilechooser.desktop.DesktopFileChooser;

public class TextureImporterImplementation implements TextureImporter {
    // Attributes
    private static String PREVIOUS_FILE_PATH = System.getProperty("user.home");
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
                croppedPixmap.setFilter(Pixmap.Filter.NearestNeighbour);
                croppedPixmap.drawPixmap(pixmap,
                    0, 0, pixmap.getWidth(), pixmap.getHeight(),
                    0, 0, croppedPixmap.getWidth(), croppedPixmap.getHeight()
                );
                Texture texture = new Texture(croppedPixmap);
                callback.success(texture);

                pixmap.dispose();
            }
            catch (Exception e) {
                new ErrorPopup("Kan texture niet laden", "Er is een fout opgetreden bij het laden van de texture", "icons/cannotImportTexture.png").open();
            }
        });
    }

    private void showFileDialog(TextureImporterImplementation.SuccessCallback callback) {

        // Configure the file chooser
        NativeFileChooserConfiguration config = new NativeFileChooserConfiguration();

        // Start from the user's dir
        config.directory = Gdx.files.absolute(PREVIOUS_FILE_PATH);

        // Add the title
        config.title = "Kies de texture om te laden";

        // Filter to only allow images
        config.mimeFilter = "image/*";

        // Show the file dialog
        try {
            NativeFileChooser chooser = new DesktopFileChooser();

            chooser.chooseFile(config, new NativeFileChooserCallback() {
                @Override
                public void onFileChosen(FileHandle file) {
                    PREVIOUS_FILE_PATH = new File(file.path()).getParent();
                    callback.onSuccess(file);
                }

                @Override
                public void onCancellation() {

                }

                @Override
                public void onError(Exception exception) {
                    new ErrorPopup("Kan bestand niet openen", "Er is een fout opgetreden bij het laden van de texture", "icons/cannotImportTexture.png").open();
                }
            });
        }
        catch (Exception e) {
            new ErrorPopup("Kan texture niet laden", "Er is een fout opgetreden bij het laden van de texture", "icons/cannotImportTexture.png").open();
        }
    }
}
