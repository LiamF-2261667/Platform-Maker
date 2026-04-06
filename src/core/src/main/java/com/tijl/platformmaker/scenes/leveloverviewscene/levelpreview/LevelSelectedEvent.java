package com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview;

import com.tijl.platformmaker.eventsystem.Event;
import com.tijl.platformmaker.scenes.shared.level.Level;

public class LevelSelectedEvent extends Event {

    // Attributes
    private final Level _level;

    // Constructors
    public LevelSelectedEvent(Level level) {
        _level = level;
    }

    // Methods
    public Level getLevel() {
        return _level;
    }
}
