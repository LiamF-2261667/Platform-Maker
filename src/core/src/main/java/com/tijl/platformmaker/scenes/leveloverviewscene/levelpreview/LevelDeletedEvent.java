package com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview;

import com.tijl.platformmaker.eventsystem.Event;

public class LevelDeletedEvent extends Event {

    // Attributes
    private LevelPreview _levelPreview;

    // Constructors
    public LevelDeletedEvent(LevelPreview levelPreview) {
        _levelPreview = levelPreview;
    }

    // Methods
    public LevelPreview getLevelPreview() {
        return _levelPreview;
    }
}
