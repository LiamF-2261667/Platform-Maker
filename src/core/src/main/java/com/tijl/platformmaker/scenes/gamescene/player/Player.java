package com.tijl.platformmaker.scenes.gamescene.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.List;

/**
 * The playable character which responds to inputs and is affected by objects and physics
 */
public class Player extends Model {
    // Attributes
    public static final Rectangle HITBOX = new Rectangle(0,0,52,92);
    private final PlayerMovement _playerMovement;
    private final CollisionDetector _collisionDetector;
    private final PlayerCollisionHandler _playerCollisionHandler;

    // Constructors
    public Player(CollisionDetector collisionDetector) {
        _collisionDetector = collisionDetector;
        _playerMovement = new PlayerMovement();
        _playerCollisionHandler = new PlayerCollisionHandler(this);
    }

    // Methods
    public FloatPosition getPosition() { return _playerMovement.getPosition(); }
    public Vector2 getSpeed() { return _playerMovement.getSpeed(); }
    public Rectangle getHitbox() { return HITBOX; }
    public PlayerCollisionHandler getPlayerCollisionHandler() { return _playerCollisionHandler; }

    public void setSpeed(Vector2 speed) { _playerMovement.setSpeed(speed); }
    public void setPosition(FloatPosition position) { _playerMovement.setPosition(position); }

    /**
     * Gets the hitbox of the player at a certain position
     * Given in pixel-space
     * @param position The position to get the hitbox at
     * @return The hitbox of the player at the given position
     */
    public static Rectangle getHitboxAt(FloatPosition position) {
        return new Rectangle(
            position.x * Tile.SIZE,
            position.y * Tile.SIZE,
            HITBOX.width,
            HITBOX.height
        );
    }

    /**
     * Gets called every frame
     * Updates the player position and speed according to inputs, physics and collisions
     * @post the player potentially collided with tiles
     * @post the player's speed and position are updated
     */
    public void update() {
        _playerMovement.handleInputs();
        _playerMovement.applyPhysics();

        List<Tile> colliders = _collisionDetector.getCollisions(
            HITBOX,
            _playerMovement.getPosition(),
            _playerMovement.calculateTargetPosition()
        );

        List<Tile> remainingColliders = _playerMovement.respectCollisions(colliders);
        _playerMovement.move();

        _playerCollisionHandler.handleCollisions(remainingColliders);

        //Kills player if he's out of bounds.
        if (_playerMovement.getPosition().y < -2) new PlayerDeathEvent(this).fire();;

        changed();
    }
}
