package com.tijl.platformmaker.scenes.editorscene.action;

import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.List;

/**
 * A basic action the user can perform in editor mode
 */
public abstract class Action {

    // Attributes
    protected List<Tile> _influencedTiles;
    protected boolean _isFinal = false;

    // Constructors
    /**
     * The constructor for an action
     * @param tiles All tiles that are affected by this action
     */
    protected Action(List<Tile> tiles){
        _influencedTiles = tiles;
    }

    // Methods
    /**
     * Execute this action
     */
    public abstract void execute();

    /**
     * Undo this action
     */
    public abstract void revert();

    /**
     * Check if this action is final
     * @return true if this action is final
     */
    public boolean isFinal() {
        return _isFinal;
    }
}
