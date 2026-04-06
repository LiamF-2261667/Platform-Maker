package com.tijl.platformmaker.scenes.shared.tile;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.material.TextureDatabase;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.scenesystem.WorldActor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Observable;

public class TileGroupView extends WorldActor<TileGroup, NullController<?, ?>> {

    // Attributes
    private static final boolean DRAW_SPAWN_IN_GAME = false;

    private HashMap<Tile, Sprite> _sprites = new HashMap<>();
    private  HashMap<Tile, ArrayList<Direction>> _tileSelectedDirections = new HashMap<>();
    private static final HashMap<Direction, Sprite> _selectionEdgeSprites = new HashMap<Direction, Sprite>(){
        {
            put(Direction.UP, new Sprite(new Texture("SelectUpWhite.png")));
            put(Direction.DOWN, new Sprite(new Texture("SelectDownWhite.png")));
            put(Direction.LEFT, new Sprite(new Texture("SelectLeftWhite.png")));
            put(Direction.RIGHT, new Sprite(new Texture("SelectRightWhite.png")));
        }
    };
    private static final HashMap<Direction, Position> _neighbourOffsets = new HashMap<Direction, Position>(){
        {
            put(Direction.UP, new Position(0, 1));
            put(Direction.DOWN, new Position(0, -1));
            put(Direction.LEFT, new Position(-1, 0));
            put(Direction.RIGHT, new Position(1, 0));
        }
    };
    private static final Sprite _tileSelectSprite = new Sprite(new Texture("GridTileWhite.png"));;

    // Methods
    /**
     * Draws this object
     *
     * @param batch contains the texture of this object
     */
    @Override
    public void draw(SpriteBatch batch) {
        if (!DRAW_SPAWN_IN_GAME && _model.getMaterial().equals(Materials.SPAWN) && SceneNavigator.getCurrentScene() == Scenes.GAME)
            return;

        for (java.util.Map.Entry<Tile, Sprite> tile : _sprites.entrySet()){
            tile.getValue().setPosition(tile.getKey().getPosition().x * Tile.SIZE, tile.getKey().getPosition().y * Tile.SIZE);
            tile.getValue().draw(batch);

            if(_model.isSelected()){    // the whole tile group is selected
                for(Direction direction : _tileSelectedDirections.get(tile.getKey())){
                    // draw all directions
                    _selectionEdgeSprites.get(direction).setPosition(tile.getKey().getPosition().x * Tile.SIZE, tile.getKey().getPosition().y * Tile.SIZE);
                    _selectionEdgeSprites.get(direction).draw(batch);
                }
            }
            else if(_model.isTileSelected(tile.getKey())){   // Only one tile is selected
                _tileSelectSprite.setPosition(tile.getKey().getPosition().x * Tile.SIZE, tile.getKey().getPosition().y * Tile.SIZE);
                _tileSelectSprite.draw(batch);
            }
        }
    }

    @Override
    public void setup() {
        populateSprites();
    }

    @Override
    public void update(Observable observable, Object o) {
        populateSprites();
        if(_model.isSelected()){
            populateSelectionSprites();
        }
    }

    /**
     * Save the appropriate sprite for all tiles
     */
    private void populateSprites(){
        _sprites.clear();
        // for all tiles in model -> get sprite
        for (Tile tile : _model.getTiles()){
            Sprite tileSprite = new Sprite(TextureDatabase.getTexture(tile.getMaterial(), tile.getConnections()));
            tileSprite.setPosition(tile.getPosition().x * Tile.SIZE, tile.getPosition().y * Tile.SIZE);
            _sprites.put(tile, tileSprite);
        }
    }

    /**
     * Save the appropriate selection sprite for all tiles
     */
    private void populateSelectionSprites(){
        _tileSelectedDirections.clear();
        for(Tile groupTile : _model.getTiles()){
            _tileSelectedDirections.put(groupTile, getNeighbourDirections(groupTile));
        }
    }

    /**
     * Get all directions of tile that border a neighbour
     * @param tile A tile
     * @return A list of directions where tile has a neighbour
     */
    private ArrayList<Direction> getNeighbourDirections(Tile tile){
        Position tilePosition = tile.getPosition();
        ArrayList<Direction> neighbours = new ArrayList<>(_selectionEdgeSprites.keySet());

        for(Direction direction : _neighbourOffsets.keySet()){  // find up, down, left, right neighbour of tile
            Position neighbourPosition = Position.add(tilePosition, _neighbourOffsets.get(direction));

            for(Tile groupTile : _model.getTiles()){
                if(neighbourPosition.equals(groupTile.getPosition())){   // groupTile is neighbour of tile
                    neighbours.remove(direction);
                }
            }
        }
        return neighbours;
    }
}
