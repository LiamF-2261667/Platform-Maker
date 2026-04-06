package com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview;

import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.eventsystem.Event;

/**
 * Event that is fired when a level is imported
 */
public class LevelImportedEvent extends Event {

    // Attributes
    private FileHandle _levelFolder;

    // Constructors
    public LevelImportedEvent(FileHandle levelFolder) {
        _levelFolder = levelFolder;
    }

    // Methods
    public FileHandle getLevelFolder() {
        return _levelFolder;
    }
}
