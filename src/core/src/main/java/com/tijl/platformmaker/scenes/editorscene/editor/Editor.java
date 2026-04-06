package com.tijl.platformmaker.scenes.editorscene.editor;

import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.scenes.editorscene.action.ActionExecuter;
import com.tijl.platformmaker.scenes.editorscene.action.ActionFactory;
import com.tijl.platformmaker.scenes.editorscene.action.MoveAction;
import com.tijl.platformmaker.scenes.editorscene.action.PlaceAction;
import com.tijl.platformmaker.scenes.editorscene.action.RemoveAction;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenes.editorscene.erasersystem.Eraser;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.editorscene.panbutton.PanButton;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupManager;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelector;
import com.tijl.platformmaker.scenes.editorscene.undosystem.UndoManager;

import java.util.ArrayList;

/**
 * An platform level editor
 */
public class Editor {

    // Attributes
    private Level _level;
    private MaterialSelector _materialSelector;
    private final ActionExecuter _actionExecuter = new ActionExecuter();
    private final Eraser _eraser = new Eraser();
    private final UndoManager _undoManager = new UndoManager(this);
    private final PanButton _panButton = new PanButton();

    private boolean _isPlacing = false;
    private Tile _beginEraseTile = null;
    private Tile _selectionOriginTile = null;

    // Constructors

    // Methods
    public void setLevel(Level level) {
        _level = level;
        _materialSelector = new MaterialSelector(level.getLevelData().getMaterials());
        _actionExecuter.clearHistory();
        _eraser.stopErasing();
    }

    public Level getLevel() { return _level; }
    public MaterialSelector getMaterialSelector() { return _materialSelector; }
    public Eraser getEraser() { return _eraser; }
    public UndoManager getUndoManager() { return _undoManager; }
    public PanButton getPanButton() { return _panButton; }

    /**
     * Updates all the necessary components of the editor
     */
    public void update() {
        executeActionAt(Controls.getCurrentDragPosition());

        _undoManager.update();
        _eraser.update();
    }

    /**
     * Undoes the latest action if possible
     */
    public void undoLatestAction() {
        if (_beginEraseTile != null) {
            _beginEraseTile = null;
            _actionExecuter.finalizeLatestAction();
        }

        if (_actionExecuter.canRevert())
            _actionExecuter.revertLastAction();
    }

    /**
     * Executes the necessary action at the given position
     * @param position The position where the action should be executed
     */
    public void executeActionAt(Position position) {
        // If the player is in PAN mode, don't do anything
        if (_panButton.isActive())
            return;

        TileGroupManager tileGroupManager = _level.getLevelData().getTileGroupManager();
        boolean objectSelected = (tileGroupManager.getSelectedTile() != null || tileGroupManager.getSelectedTileGroup() != null);

        // If nothing was touched
        if (position == null) {
            if (!Controls.isDragging()) {
                // Was moving tiles previously
                if (MoveAction.canFinalizeMoves() && objectSelected) {
                    _selectionOriginTile = null;
                    tileGroupManager.deselect();

                    // Finalize the previous actions
                    _actionExecuter.finalizeLatestAction();
                    return;
                }

                // Was erase tiles previously
                if (_eraser.isErasing()) {
                    if (_beginEraseTile != null && Controls.getTouchPosition() == null) {
                        _beginEraseTile = null;
                        _actionExecuter.finalizeLatestAction();
                        return;
                    }
                    else if (_beginEraseTile == null) {
                        _actionExecuter.finalizeLatestAction();
                        return;
                    }
                }
            }

            return;
        }

        //If the player is trying to execute an action out of bounds, don't do anything.
        if (position.y < 0) return;

        // If the eraser is active, remove the tile
        if (_eraser.isErasing()) {
            if (_beginEraseTile == null)
                _beginEraseTile = tileGroupManager.getTileAtPosition(position);

            else if (Controls.isDragging())
                _beginEraseTile = null;

            else if (!_beginEraseTile.equals(tileGroupManager.getTileAtPosition(position))) {
                _actionExecuter.finalizeLatestAction();
                _beginEraseTile = tileGroupManager.getTileAtPosition(position);
            }

            executeEraseActionAt(position);
            return;
        }

        // If the eraser isn't active, then the player hasn't just started erasing
        if (_beginEraseTile != null) {
            _beginEraseTile = null;
            _actionExecuter.finalizeLatestAction();
        }

        // If the user is dragging and was placing tiles, place the tiles
        if (_isPlacing) {
            if (Controls.isDragging()) {
                if (tileGroupManager.isFree(position))
                    executePlaceActionAt(position);

                return;
            }

            // Otherwise, the user has stopped dragging => stop placing
            _isPlacing = false;
            _actionExecuter.finalizeLatestAction();
        }

        // if the user is dragging (but isn't placing)
        if (Controls.isDragging()) {
            // If the user is dragging and nothing was selected, he should start placing tiles
            // This means however, that there was period were the user wasn't placing tiles but was dragging
            // So we need to place the tiles that were dragged over
            // (It can happen when the player had selected something, but then immediately starts dragging to place tiles)
            // (The first drag positions would have been interpreted as a deselect, hence no tiles were placed)
            if (!objectSelected) {
                _isPlacing = true;
                for (Position dragPosition : Controls.getCurrentDragPositions()) {
                    executePlaceActionAt(dragPosition);
                }
            }

            // Otherwise, the user is dragging something that was selected
            // So we need to move the selected tiles to the new position
            else {
                executeMoveAction();
            }

            return;
        }

        // Not dragging:
        // Clicked group
        if (!tileGroupManager.isFree(position)) {
            // select the tile(group)
            tileGroupManager.toggleSelect(position);
            _selectionOriginTile = tileGroupManager.getTileAtPosition(position);

            return;
        }

        // Clicked air:
        // while a tile(group) is selected
        if (objectSelected) {
            tileGroupManager.deselect();
            _selectionOriginTile = null;
            return;
        }

        // Place action
        executePlaceActionAt(position);
    }

    /**
     * Executes the move action for the selected tile(group) to the current drag position
     * @pre The user is dragging
     * @pre The user has selected a tile(group)
     * @pre _selectionOriginTile is the tile the drag started from
     */
    private void executeMoveAction() {
        TileGroupManager tileGroupManager = _level.getLevelData().getTileGroupManager();

        Position newDragPosition = Controls.getCurrentDragPosition();

        //Check if the player isn't dragging a tile out of bounds.
        if (newDragPosition.y < 0) return;

        Position startPosition = _selectionOriginTile.getPosition();

        Vector2 translation = new Vector2(newDragPosition.x - startPosition.x, newDragPosition.y - startPosition.y);
        if (translation.x == 0 && translation.y == 0) return;

        // Get the tiles to move
        ArrayList<Tile> tilesToMove = new ArrayList<>();

        if (tileGroupManager.getSelectedTile() != null)
            tilesToMove.add(tileGroupManager.getSelectedTile());
        else if (tileGroupManager.getSelectedTileGroup() != null)
            tilesToMove.addAll(tileGroupManager.getSelectedTileGroup().getTiles());

        // Check if the move action may be executed
        ArrayList<Position> oldPositions = new ArrayList<Position>();
        for (Tile tile : tilesToMove) {
            oldPositions.add(tile.getPosition());
        }

        ArrayList<Position> newPositions = new ArrayList<Position>();
        for (Tile tile : tilesToMove) {
            newPositions.add(new Position(
                (int)(tile.getPosition().x + translation.x),
                (int)(tile.getPosition().y + translation.y)
            ));

            if (newPositions.get(newPositions.size() - 1).y < 0) return;
        }
        newPositions.removeIf(oldPositions::contains);
        if (!tileGroupManager.canPlace(newPositions)) return;

        // Execute the move action
        MoveAction moveAction = ActionFactory.createMoveAction(tilesToMove, translation);
        _actionExecuter.execute(moveAction);
    }

    /**
     * Executes the remove action at the given position
     * @param position The position where the action should be executed
     */
    private void executeEraseActionAt(Position position) {
        TileGroupManager tileGroupManager = _level.getLevelData().getTileGroupManager();
        Tile tile = tileGroupManager.getTileAtPosition(position);
        if (tile == null) return;

        ArrayList<Tile> tilesToRemove = new ArrayList<>();
        tilesToRemove.add(tile);

        RemoveAction removeAction = ActionFactory.createRemoveAction(tilesToRemove);
        _actionExecuter.execute(removeAction);
    }

    /**
     * Executes the place action at the given position
     * @param position The position where the action should be executed
     * @post _isPlacing is true
     */
    private void executePlaceActionAt(Position position) {
        _isPlacing = true;

        PlaceAction placeAction = ActionFactory.createPlaceAction(_materialSelector.getSelectedMaterial(), position);
        if (_level.getLevelData().getTileGroupManager().canPlace(position))
            _actionExecuter.execute(placeAction);
    }

}
