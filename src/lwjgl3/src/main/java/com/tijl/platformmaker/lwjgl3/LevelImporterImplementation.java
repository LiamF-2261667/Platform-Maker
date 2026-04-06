package com.tijl.platformmaker.lwjgl3;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview.LevelImportedEvent;
import com.tijl.platformmaker.scenes.shared.level.LevelImporter;
import com.tijl.platformmaker.scenes.shared.level.LevelPackager;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;

import java.io.File;

import games.spooky.gdx.nativefilechooser.NativeFileChooser;
import games.spooky.gdx.nativefilechooser.NativeFileChooserCallback;
import games.spooky.gdx.nativefilechooser.NativeFileChooserConfiguration;
import games.spooky.gdx.nativefilechooser.desktop.DesktopFileChooser;

/**
 * Import a level
 */
public class LevelImporterImplementation implements LevelImporter {
    // Attributes
    private static String PREVIOUS_FILE_PATH = System.getProperty("user.home");

    // Constructors

    // Interfaces
    private interface SuccessCallback {
        void onSuccess(FileHandle file);
    }

    // Methods
    /**
     * Import a level
     */
    public void importAny() {
        showFileDialog((FileHandle file) -> {
            try {
                // Import the level package
                LevelPackager packager = new LevelPackager();
                FileHandle levelFolder = packager.unpack(file);

                new LevelImportedEvent(levelFolder).fire();
            }
            catch (Exception e) {
                new ErrorPopup("Kan level niet importeren", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportLevel.png").open();
            }
        });
    }

    private void showFileDialog(SuccessCallback callback) {
        // Configure the file chooser
        NativeFileChooserConfiguration config = new NativeFileChooserConfiguration();

        // Start from the user's dir
        config.directory = Gdx.files.absolute(PREVIOUS_FILE_PATH);

        // Add the title
        config.title = "Kies het level om te laden";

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
                    new ErrorPopup("Kan gegeven bestand niet openen", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportLevel.png").open();
                }
            });
        }
        catch (Exception e) {
            new ErrorPopup("Kan level niet importeren", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotImportLevel.png").open();
        }
    }
}
