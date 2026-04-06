package com.tijl.platformmaker.scenes.gamescene.player;

import static com.tijl.platformmaker.scenes.gamescene.player.Player.HITBOX;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.dataobjects.Line;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles the movement of the player.
 */
public class PlayerMovement {
    // Attributes
    /**
     * The maximum speed the player can move at.
     */
    public static final float MAX_SPEED = 6f;

    /**
     * The acceleration of the player.
     */
    public static final float ACCELERATION = MAX_SPEED * 4;

    /**
     * The drag of the player.
     */
    public static final float DRAG = ACCELERATION;

    /**
     * The initial speed of the player when jumping.
     */
    public static final float INITIAL_JUMP_SPEED = 10f;

    /**
     * The gravity of the player.
     */
    public static final float GRAVITY = 20f;

    /**
     * The maximum speed the player can fall at.
     */
    public static final float MAX_FALL_SPEED = 20f;

    private FloatPosition _position = new FloatPosition(0, 0);
    private FloatPosition _targetPosition = new FloatPosition(_position.x, _position.y);
    private Vector2 _speed = new Vector2(0, 0);
    private boolean _isGrounded = false;
    private static final Sound SOUND_FX = Gdx.audio.newSound(Gdx.files.internal("jumpSound.mp3"));

    // Constructors

    // Methods
    public FloatPosition getPosition() { return _position; }
    public Vector2 getSpeed() { return _speed; }

    public void setSpeed(Vector2 speed) { _speed = speed; }
    public void setPosition(FloatPosition position) { _position = position; }

    /**
     * Custom written alternative for Math.clamp which is unavailable below Java 21
     * @param val value to be clamped
     * @param min lower bound of result
     * @param max upper bound of result
     * @return clamped value.
     */
    private float clamp(float val, float min, float max) {
        return Math.max(min, Math.min(max, val));
    }
    /**
     * Handles the player's inputs.
     * This includes moving the player left and right, and jumping.
     * @post The player's speed is updated based on the inputs.
     */
    public void handleInputs() {
        handleHorizontalMovement();
        handleVerticalMovement();
    }

    /**
     * Handles the player's inputs
     * This includes moving the player left and right
     * @post The player's horizontal speed is updated based on inputs
     */
    private void handleHorizontalMovement() {
        int xMoveDir = 0;
        if (Controls.isHeld(ControlAction.RIGHT))
            xMoveDir += 1;
        if (Controls.isHeld(ControlAction.LEFT))
            xMoveDir += -1;

        if (xMoveDir == 0) {
            // If not moving, cancel any remaining movement inputs for this frame
            Controls.setCancelled(ControlAction.RIGHT, true);
            Controls.setCancelled(ControlAction.LEFT, true);
        }
        else {
            float targetXSpeed = _speed.x + xMoveDir * ACCELERATION * Gdx.graphics.getDeltaTime();
            _speed.x = clamp(targetXSpeed, -MAX_SPEED, MAX_SPEED);
        }
    }

    /**
     * Handles the player's inputs
     * This includes jumping
     * @post The player's vertical speed is updated based on inputs
     */
    private void handleVerticalMovement() {
        if (Controls.isPressed(ControlAction.JUMP) && _isGrounded) {
            _speed.y = INITIAL_JUMP_SPEED;
            SOUND_FX.play(1.0f);
        }
    }

    /**
     * Applies physics to the player.
     */
    public void applyPhysics() {
        if (!(Controls.isHeld(ControlAction.RIGHT) && _speed.x >= 0))
            if (!(Controls.isHeld(ControlAction.LEFT) && _speed.x <= 0))
                applyDrag();

        _speed.y -= GRAVITY * Gdx.graphics.getDeltaTime();
        _speed.y = Math.max(_speed.y, -MAX_FALL_SPEED);
    }

    /**
     * Calculates the target position of the player.
     * Eg. the position the player will move to when the move() method is called.
     * @return The target position of the player.
     * @post the target position is updated based on the player's speed.
     */
    public FloatPosition calculateTargetPosition() {
        _targetPosition.x = _position.x + _speed.x * Math.min(Gdx.graphics.getDeltaTime(), 0.05f);
        _targetPosition.y = _position.y + _speed.y * Math.min(Gdx.graphics.getDeltaTime(), 0.05f);

        return _targetPosition;
    }

    /**
     * Calculates the corrected target position of the player.
     * Based on the player's target position and the tiles the player is colliding with.
     * @param tile The tile the player is colliding with.
     * @return The corrected target position of the player.
     */
    private FloatPosition getCorrectedTargetPosition(Tile tile) {
        // Declare all the lines
        Line topOrigin = new Line(new FloatPosition(_position.x, _position.y + (HITBOX.height / Tile.SIZE)), new FloatPosition(_position.x + (HITBOX.width / Tile.SIZE), _position.y + (HITBOX.height / Tile.SIZE)));
        Line bottomOrigin = new Line(_position, new FloatPosition(_position.x + (HITBOX.width / Tile.SIZE), _position.y));

        Line topTile = new Line(new FloatPosition(tile.getPosition().x, tile.getPosition().y + 1), new FloatPosition(tile.getPosition().x + 1, tile.getPosition().y + 1));
        Line bottomTile = new Line(new FloatPosition(tile.getPosition().x, tile.getPosition().y), new FloatPosition(tile.getPosition().x + 1, tile.getPosition().y));

        Vector2 moveDirection = new Vector2(_targetPosition.x - _position.x, _targetPosition.y - _position.y);

        // Calculate the intersection point
        float x = _targetPosition.x;
        float y = _targetPosition.y;

        // Calculate necessary boolean values
        boolean movingUp = moveDirection.y > 0;
        boolean movingDown = moveDirection.y < 0;
        boolean movingRight = moveDirection.x > 0;
        boolean movingLeft = moveDirection.x < 0;

        // Moving Right
        if (movingRight) {
            if (!(movingUp && topOrigin.getStart().y <= bottomTile.getStart().y) && !(movingDown && bottomOrigin.getStart().y >= topTile.getStart().y)) {
                x = tile.getPosition().x - HITBOX.width / Tile.SIZE;
                _speed.x = 0;
            }
        }

        // Moving Left
        else if (movingLeft) {
            if (!(movingUp && topOrigin.getStart().y <= bottomTile.getStart().y) && !(movingDown && bottomOrigin.getStart().y >= topTile.getStart().y)) {
                x = tile.getPosition().x + 1;
                _speed.x = 0;
            }
        }

        // Moving Up
        if (moveDirection.y > 0) {
            if (topOrigin.getStart().y <= bottomTile.getStart().y) {
                y = tile.getPosition().y - HITBOX.height / Tile.SIZE;
                _speed.y = 0;
            }
        }

        // Moving Down
        if (moveDirection.y < 0) {
            if (bottomOrigin.getStart().y >= topTile.getStart().y) {
                y = tile.getPosition().y + 1;
                _speed.y = 0;
            }
        }

        return new FloatPosition(x, y);
    }

    /**
     * Respects the collisions between the player and the colliders.
     * @param colliders The colliders to respect. These are the tiles the player is colliding with.
     * @pre The player's target position is calculated.
     * @pre The player has actually collided with the colliders if it would move to the current target position.
     * @post The player's target position is updated based on the colliders.
     * @return The remaining non-solid tiles that the player still collides with after corrections
     */
    public List<Tile> respectCollisions(List<Tile> colliders) {
        _isGrounded = false;
        List<Tile> remainingColliders = new ArrayList<>();

        // If there are no colliders, then there is no need to respect them
        if (colliders.isEmpty())
            return remainingColliders;

        // Get the corrected target position for each collider
        for (Tile collider : colliders) {
            // If the collider is not a solid tile, then add it to remaining colliders
            if (!BehaviourDatabase.getBehaviour(collider.getMaterial()).isSolid()) {
                remainingColliders.add(collider);
                continue;
            }

            Rectangle tileHitbox = collider.getHitBox();

            // If the collider doesn't collide with the player anymore, then skip it
            // Could be the case of a previously corrected location is now valid for this collider as well
            if (!Player.getHitboxAt(_targetPosition).overlaps(tileHitbox))
                continue;

            // Get the corrected position, keeping in mind the given collider
            FloatPosition correctedTargetPosition = getCorrectedTargetPosition(collider);

            // Set target position to intersection point
            _targetPosition.x = correctedTargetPosition.x;
            _targetPosition.y = correctedTargetPosition.y;
        }

        // After the player is set to the correct destination, check if it is grounded
        // Go over every collider, if it's below the player, then it's grounded (if it's jumpable)
        for (Tile collider : colliders) {
            if (collider.getPosition().y + 1 == _targetPosition.y)
                if (BehaviourDatabase.getBehaviour(collider.getMaterial()).isJumpable())
                    _isGrounded = true;
        }
        // After the player is set to the correct destination, keep the remaining tiles that are still
        // collided with the player
        remainingColliders.removeIf(collider -> !Player.getHitboxAt(_targetPosition).overlaps(collider.getHitBox()));
        return remainingColliders;
    }

    /**
     * Moves the player to the target position.
     * @pre The player's target position is calculated.
     * @post The player's position is updated to the target position.
     */
    public void move() {
        _position.x = _targetPosition.x;
        _position.y = _targetPosition.y;
    }

    /**
     * Applies drag to the player.
     * @post The player's speed is updated based on the drag.
     */
    private void applyDrag() {
        // When moving right
        if (_speed.x > 0) {
            _speed.x -= DRAG * Gdx.graphics.getDeltaTime();
            if (_speed.x < 0)
                _speed.x = 0;
        }

        // When moving left
        if (_speed.x < 0) {
            _speed.x += DRAG * Gdx.graphics.getDeltaTime();
            if (_speed.x > 0)
                _speed.x = 0;
        }
    }
}
