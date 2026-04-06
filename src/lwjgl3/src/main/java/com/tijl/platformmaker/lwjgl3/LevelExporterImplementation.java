package com.tijl.platformmaker.lwjgl3;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.scenes.shared.level.FileManager;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenes.shared.level.LevelExporter;
import com.tijl.platformmaker.scenes.shared.level.LevelPackager;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;
import com.tijl.platformmaker.ui.popupsystem.WarningPopup.WarningPopup;

import java.io.IOException;

import games.spooky.gdx.nativefilechooser.NativeFileChooser;
import games.spooky.gdx.nativefilechooser.NativeFileChooserCallback;
import games.spooky.gdx.nativefilechooser.NativeFileChooserConfiguration;
import games.spooky.gdx.nativefilechooser.NativeFileChooserIntent;
import games.spooky.gdx.nativefilechooser.desktop.DesktopFileChooser;

/**
 * Export a level
 */
public class LevelExporterImplementation implements LevelExporter {
    // Attributes

    // Constructors

    // Interfaces
    private interface SuccessCallback {
        void onSuccess(FileHandle file);
    }

    // Methods
    /**
     * Export a level
     * @param level A level
     */
    public void export(Level level) {
        // Check if level has a goal
        LevelData levelData = level.getLevelData();

        if (!levelData.hasGoal()) {
            new WarningPopup(
                "Waarschuwing",
                "Dit level bevat geen doel. Het kan niet uitgespeeld worden!",
                "icons/noFinish.png",
                () -> executeExport(level, levelData)
            ).open();
        }
        else {
            executeExport(level, levelData);
        }
    }

    private void executeExport(Level level, LevelData levelData) {
        // Get folder location
        String location = level.getFolderName();

        // Get the store location
        showFileDialog((FileHandle writeFile) -> {
            try {
                String writeLocation = writeFile.file().getAbsolutePath();

                // Package the level folder
                LevelPackager packager = new LevelPackager();
                packager.pack(Gdx.files.local( FileManager.LEVELS_FOLDER + "/" + location), writeLocation);
            }
            catch (IOException e) {
                new ErrorPopup("Kan level niet exporteren", "Er liep iets mis bij het exporteren van het gekozen level.", "icons/cannotExportLevel.png").open();
            }
        });
    }

    private void showFileDialog(SuccessCallback callback) {
        // Configure the file chooser
        NativeFileChooserConfiguration config = new NativeFileChooserConfiguration();

        // Start from the user's dir
        config.directory = Gdx.files.absolute(System.getProperty("user.home"));

        // Add the title
        config.title = "Kies de locatie waar het level opgeslagen moet worden";

        // Set the intent
        config.intent = NativeFileChooserIntent.SAVE;

        // Show the file dialog
        try {
            NativeFileChooser chooser = new DesktopFileChooser();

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
                    new ErrorPopup("Kan level niet exporteren naar de gekozen locatie", "De gekozen locatie kan niet worden gebruik om een level naar te exporteren.", "icons/cannotExportLevel.png").open();
                }
            });
        }
        catch (Exception e) {
            new ErrorPopup("Kan level niet exporteren", "Er liep iets mis bij het exporteren van het gekozen level.", "icons/cannotExportLevel.png").open();
        }
    }
}
