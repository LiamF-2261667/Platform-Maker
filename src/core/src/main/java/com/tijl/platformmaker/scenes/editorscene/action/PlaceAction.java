package com.tijl.platformmaker.scenes.editorscene.action;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditedEvent;

import java.util.ArrayList;

/**
 * An action to place tiles
 */
public class PlaceAction extends Action {

    // Attributes
    private final Sound SOUND_FX = Gdx.audio.newSound(Gdx.files.internal("placeSound.mp3"));

    // Constructors
    /**
     * The constructor for a place action
     * @param tile The tile to place on the map
     */
    public PlaceAction(Tile tile) {
        super(new ArrayList<Tile>(){{add(tile);}});
    }

    // Methods
    /**
     * Execute this action
     */
    @Override
    public void execute() {
        new TilesEditedEvent(_influencedTiles, TilesEditType.PLACED).fire();
        SOUND_FX.play(1.0f);
    }

    /**
     * Undo this action
     */
    @Override
    public void revert() {
        new TilesEditedEvent(_influencedTiles, TilesEditType.REMOVED).fire();
    }
}
