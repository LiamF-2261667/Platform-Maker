package com.tijl.platformmaker.scenes.editorscene.action;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditedEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * An action to move tiles
 */
public class MoveAction extends Action{

    // Attributes
    private static final Sound SOUND_FX = Gdx.audio.newSound(Gdx.files.internal("moveSound.mp3"));
    private final Vector2 _translation;

    private static ArrayList<MoveAction> _movesToFinalize = new ArrayList<>();
    private static ArrayList<MoveAction> _movesToRevert = new ArrayList<>();

    // Constructors
    /**
     * The constructor for a place action
     * @param tiles All tiles that are affected by this action
     */
    public MoveAction(List<Tile> tiles, Vector2 translation) {
        super(tiles);
        _translation = translation;
    }

    // Methods
    /**
     * Finalize all moves
     */
    public static void finalizeMoves() {
        if (_movesToFinalize.isEmpty()) return;

        _movesToFinalize.get(_movesToFinalize.size() - 1)._isFinal = true;

        new TilesEditedEvent(_movesToFinalize.get(0)._influencedTiles, TilesEditType.MOVED).fire();
        _movesToFinalize.clear();

        SOUND_FX.play(1.0f);
    }

    /**
     * Finalize all move reversions
     */
    public static void finalizeRevertMoves() {
        if (_movesToRevert.isEmpty()) return;

        new TilesEditedEvent(_movesToRevert.get(0)._influencedTiles, TilesEditType.MOVED).fire();
        _movesToRevert.clear();

        SOUND_FX.play(1.0f);
    }

    /**
     * Check if there are moves to finalize
     * @return true if there are moves to finalize
     */
    public static boolean canFinalizeMoves() {
        return !_movesToFinalize.isEmpty();
    }

    /**
     * Execute this action
     */
    @Override
    public void execute() {
        for (Tile tile : _influencedTiles) {
            // move the tile
            tile.getPosition().set(
                tile.getPosition().x + (int)_translation.x,
                tile.getPosition().y + (int)_translation.y
            );
        }

        _movesToFinalize.add(this);
    }

    /**
     * Undo this action
     */
    @Override
    public void revert() {
        for (Tile tile : _influencedTiles) {
            // move the tile back
            tile.getPosition().set(
                tile.getPosition().x - (int)_translation.x,
                tile.getPosition().y - (int)_translation.y
            );
        }

        _movesToRevert.add(this);
    }
}
