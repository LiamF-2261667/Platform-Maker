package com.tijl.platformmaker.scenes.gamescene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.tijl.platformmaker.scenes.gamescene.player.Player;
import com.tijl.platformmaker.scenes.gamescene.player.PlayerMovement;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

/**
 * A class to handle the camera in the game
 */
public class GameCameraHandler {

    // Attributes
    private static final float MAX_SPEED = 0.5f;
    private static final float Y_OFFSET = 1f;

    private static final float MAX_X_TRAVEL_TIME = 4.0f;
    private static final float START_X_TRAVEL_TIMER = 1f;
    private static final float X_DISTANCE = 2f;
    private static final float X_RESTORE_TIMER_SPEED = 2f;

    private Camera _camera;
    private Player _player;

    private float _camXTimer = 0;
    private float _camYTimer = 0;

    // Constructors
    /**
     * The constructor for a game camera handler
     * @param camera The camera that will be handled
     * @param player The player that the camera will follow
     */
    public GameCameraHandler(Camera camera, Player player) {
        _camera = camera;
        _player = player;

        update();
    }

    // Methods
    /**
     * Updates the camera
     */
    public void update() {
        float xpos = calculateX();
        float ypos = Math.max(calculateY(), _camera.viewportHeight / 2);
        _camera.position.set(xpos, ypos, 0);
    }

    private int getSign(float value) {
        if (value > 0)
            return 1;
        else if (value < 0)
            return -1;
        else
            return 0;
    }

    private float calculateX() {
        float playerX = getPlayerX();
        float camX = getCamX();
        float playerXSpeed = _player.getSpeed().x;

        // Moving
        if (playerXSpeed != 0) {
            // Increment timer until max travel time
            if (Math.abs(_camXTimer) < MAX_X_TRAVEL_TIME)
                _camXTimer += Gdx.graphics.getDeltaTime() * playerXSpeed;
            else
                _camXTimer = getSign(playerXSpeed) * MAX_X_TRAVEL_TIME;
        }

        // Not moving
        else {
            if (_camXTimer > 0)
                _camXTimer -= Gdx.graphics.getDeltaTime();
            else if (_camXTimer < 0)
                _camXTimer += Gdx.graphics.getDeltaTime();
            else
                _camXTimer = 0;
        }

        if (Math.abs(_camXTimer) >= START_X_TRAVEL_TIMER)
            camX = playerX + ((Math.abs(_camXTimer) - START_X_TRAVEL_TIMER) / (MAX_X_TRAVEL_TIME - START_X_TRAVEL_TIMER)) * X_DISTANCE * getSign(_camXTimer);
        else
            camX = playerX;

//        return camX * Tile.SIZE;
        return getPlayerX() * Tile.SIZE;
    }

    private float calculateY() {
        float camY = getCamY() - Y_OFFSET;
        float playerY = getPlayerY();

        float playerYSpeed = _player.getSpeed().y;

        if (playerYSpeed < -PlayerMovement.MAX_FALL_SPEED * 0.5f) {
            camY = playerY - (float)Math.pow(((playerYSpeed + (PlayerMovement.MAX_FALL_SPEED * 0.5f)) / PlayerMovement.MAX_FALL_SPEED), 2) * MAX_SPEED * 8;
        }

        // ease camera to player Y, if cam is below player
        else if (camY < playerY) {
            camY = camY + ((playerY - camY) * MAX_SPEED * 0.1f);
        }
        else {
            camY = playerY;
        }

        return (camY + Y_OFFSET) * Tile.SIZE;
    }

    private float getCamX() {
        return _camera.position.x / Tile.SIZE;
    }

    private float getCamY() {
        return _camera.position.y / Tile.SIZE;
    }

    private float getPlayerX() {
        return _player.getPosition().x + (_player.getHitbox().width / 2 / Tile.SIZE);
    }

    private float getPlayerY() {
        return _player.getPosition().y + (_player.getHitbox().height / 2 / Tile.SIZE);
    }
}
