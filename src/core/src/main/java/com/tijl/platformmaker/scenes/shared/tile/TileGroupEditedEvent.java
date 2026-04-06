package com.tijl.platformmaker.scenes.shared.tile;

import com.tijl.platformmaker.eventsystem.Event;

public class TileGroupEditedEvent extends Event {

    // Attributes
    private final TileGroup _tileGroup;
    private final TilesEditType _editType;

    // Constructors
    public TileGroupEditedEvent(TileGroup tileGroup, TilesEditType editType) {
        _tileGroup = tileGroup;
        _editType = editType;
    }

    // Methods
    public TileGroup getTileGroup() {
        return _tileGroup;
    }

    public TilesEditType getEditType() {
        return _editType;
    }
}
