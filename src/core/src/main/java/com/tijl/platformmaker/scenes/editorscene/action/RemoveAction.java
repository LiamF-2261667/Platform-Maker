package com.tijl.platformmaker.scenes.editorscene.action;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditedEvent;

import java.util.List;

/**
 * An action to remove tiles
 */
public class RemoveAction extends Action{

    // Attributes
    private final Sound SOUND_FX = Gdx.audio.newSound(Gdx.files.internal("removeSound.mp3"));

    // Constructors
    /**
     * The constructor for a remove action
     * @param tiles All tiles that are affected by this action
     */
    public RemoveAction(List<Tile> tiles) {
        super(tiles);
    }

    // Methods
    /**
     * Execute this action
     */
    @Override
    public void execute() {
        _influencedTiles.removeIf(tile -> tile.getMaterial().equals(Materials.SPAWN));
        new TilesEditedEvent(_influencedTiles, TilesEditType.REMOVED).fire();
        if (!_influencedTiles.isEmpty())
            SOUND_FX.play(1.0f);
    }

    /**
     * Undo this action
     */
    @Override
    public void revert() {
        new TilesEditedEvent(_influencedTiles, TilesEditType.PLACED).fire();
    }
}
