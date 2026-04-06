package com.tijl.platformmaker.scenes.editorscene.action;

import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.List;

/**
 * Factory that creates actions
 */
public class ActionFactory {

    // Attributes

    // Constructors

    // Methods
    /**
     * Create a PlaceAction object
     * @param material The material a tile is made of
     * @param position The position of the tile
     * @return An action containing a tile placement
     */
    public static PlaceAction createPlaceAction(Material material, Position position){
        return new PlaceAction(new Tile(position, material));
    }

    /**
     * Create a MoveAction object
     * @param tiles All tiles to move
     * @param translation How much to move the tiles
     * @return An action containing movement of tiles
     */
    public static MoveAction createMoveAction(List<Tile> tiles, Vector2 translation){
        return new MoveAction(tiles, translation);
    }

    /**
     * Create a RemoveAction object
     * @param tiles All tiles to remove
     * @return An action containing removing tiles
     */
    public static RemoveAction createRemoveAction(List<Tile> tiles){
        return new RemoveAction(tiles);
    }
}
