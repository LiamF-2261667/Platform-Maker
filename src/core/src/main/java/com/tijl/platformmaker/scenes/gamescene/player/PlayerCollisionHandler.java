package com.tijl.platformmaker.scenes.gamescene.player;

import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.List;

/**
 * Handles all collisions and their behaviours that affect the player
 */
public class PlayerCollisionHandler {
    // Attributes
    private final Player _player;

    // Constructors
    public PlayerCollisionHandler(Player player) {
        _player = player;
    }

    // Methods
    /**
     * Apply the collision behaviour of each tile that the player collided with
     * @param colliders list of tiles the player collided with
     */
    public void handleCollisions(List<Tile> colliders) {
        for (Tile tile : colliders) {
            Material mat = tile.getMaterial();
            BehaviourDatabase.getBehaviour(mat).onCollision(_player);
        }
    }
}
