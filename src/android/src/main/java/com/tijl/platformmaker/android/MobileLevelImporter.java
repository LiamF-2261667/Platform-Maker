package com.tijl.platformmaker.android;

import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview.LevelImportedEvent;
import com.tijl.platformmaker.scenes.shared.level.LevelPackager;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;

/**
 * Import a level on mobile
 */
public class MobileLevelImporter {
    // Attributes

    // Constructors

    // Methods
    /**
     * Import a level package
     * @param levelPackage A packaged level folder
     */
    public void importPackage(FileHandle levelPackage) {
        try {
            // Import the level package
            LevelPackager packager = new LevelPackager();
            FileHandle levelFolder = packager.unpack(levelPackage);

            new LevelImportedEvent(levelFolder).fire();
        }
        catch (Exception e) {
            new ErrorPopup("Kan level niet importeren", "Het gegeven bestand kan niet geïmporteerd worden.", "icons/cannotShareLevel.png").open();
        }
    }
}
