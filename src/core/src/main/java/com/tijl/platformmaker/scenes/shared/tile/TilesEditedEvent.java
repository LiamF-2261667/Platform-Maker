package com.tijl.platformmaker.scenes.shared.tile;

import com.tijl.platformmaker.eventsystem.Event;

import java.util.List;

public class TilesEditedEvent extends Event {

    // Attributes
    private final List<Tile> _tiles;
    private TilesEditType _editType;

    // Constructors
    public TilesEditedEvent(List<Tile> tiles, TilesEditType editType) {
        _tiles = tiles;
        _editType = editType;
    }

    // Methods
    public List<Tile> getTiles() {
        return _tiles;
    }

    public TilesEditType getEditType() {
        return _editType;
    }
}
