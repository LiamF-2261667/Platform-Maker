package com.tijl.platformmaker.scenes.gamescene.player;

import com.badlogic.gdx.math.Rectangle;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenes.shared.tile.TileGroup;

import java.util.ArrayList;

/**
 * Calculates all collisions with a player and the tiles in a given level
 */
public class CollisionDetector {
    // Attributes
    private final LevelData _levelData;

    // Constructors
    public CollisionDetector(LevelData levelData) {
        _levelData = levelData;
    }

    // Methods
    /**
     * Creates a tile hitbox
     * @param tile the tile object
     * @return the hitbox of the tile in which the coordinates are described in world coordinates
     */
    private Rectangle getTileHitBox(Tile tile) {
        return new Rectangle(
            tile.getPosition().x * Tile.SIZE,
            tile.getPosition().y * Tile.SIZE,
            Tile.SIZE,
            Tile.SIZE
        );
    }

    /**
     * Creates a player hitbox at the given location
     * @param hitbox the standard player hitbox
     * @param position the position the hitbox should be created at
     * @return the hitbox of the player at the given position
     *         in which the coordinates are described in world coordinates
     */
    private Rectangle getPlayerHitBox(Rectangle hitbox, FloatPosition position) {
        return new Rectangle(
            position.x * Tile.SIZE + hitbox.x,
            position.y * Tile.SIZE + hitbox.y,
            hitbox.width,
            hitbox.height
        );
    }

    /**
     * Calculates all tile collisions with the player
     * @param hitbox The hitbox to check for collisions
     * @param startPosition The position of the hitbox at the start of the update cycle
     * @param endPosition The position of the hitbox at the end of the update cycle
     * @return all the tiles that the hitbox collides with | sorted from closest to furthest
     */
    public ArrayList<Tile> getCollisions(Rectangle hitbox, FloatPosition startPosition,
                                         FloatPosition endPosition) {
        ArrayList<Tile> collisions = new ArrayList<>();
        Rectangle playerHitBox = getPlayerHitBox(hitbox, endPosition);

        // Go over all the tiles in the level
        // TODO: Optimization so it only checks nearby tiles for collisions
        for (TileGroup tileGroup : _levelData.getTileGroupManager().getTileGroups()) {
            for (Tile tile : tileGroup.getTiles()) {
                // Check if the tile collides with the hitbox
                Rectangle tileHitBox = getTileHitBox(tile);
                if (tileHitBox.overlaps(playerHitBox)) {
                    collisions.add(tile);
                }
            }
        }
        return sortCollisions(collisions, startPosition);
    }

    /**
     * Sorts tile collisions from closest to furthest from the given position
     * @param collisions list of tiles that the player collides with
     * @param position reference position from which the tiles get sorted based on distance
     * @return the sorted list of tile collisions
     */
    private ArrayList<Tile> sortCollisions(ArrayList<Tile> collisions, FloatPosition position) {
        collisions.sort((tile1, tile2) -> {
            float distance1 = Math.abs(tile1.getPosition().x - position.x)
                + Math.abs(tile1.getPosition().y - position.y);
            float distance2 = Math.abs(tile2.getPosition().x - position.x)
                + Math.abs(tile2.getPosition().y - position.y);
            return Float.compare(distance1, distance2);
        });

        return collisions;
    }
}
