package com.tijl.platformmaker.scenes.gamescene.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenesystem.WorldActor;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.Observable;

/**
 * The view for the player character
 */
public class PlayerView extends WorldActor<Player, NullController<Player, PlayerView>> {
    // Attributes
    Animation<TextureRegion> _walkingAnimation;
    Animation<TextureRegion> _jumpAnimation;
    Animation<TextureRegion> _fallAnimation;
    Animation<TextureRegion> _idleAnimation;
    Animation<TextureRegion> _currentAnimation;
    Sprite _currentFrame;

    private final int _frameWidth = 120;
    private final int _frameHeight = 80;
    private final float _frameInterval = 0.1f;
    private boolean _isFlipped = false;
    private float _stateTime = 0.0f;
    private float _scale = 2.65f;
    private float _offset = 50.0f;

    // Constructors

    // Methods
    /**
     * Draws this object
     * @param batch contains the texture of this object
     */
    @Override
    public void draw(SpriteBatch batch) {
        _currentFrame.draw(batch);
    }

    @Override
    public void setup() {
        loadTextures();
        updateSprite();
        updateSpritePosition();
    }

    @Override
    public void update(Observable observable, Object o) {
        _stateTime += Gdx.graphics.getDeltaTime();
        updateSprite();
        updateSpriteDirection();
        updateSpritePosition();
    }

    /**
     * Updates the position of the sprite in the scene
     */
    private void updateSpritePosition() {
        float x = _model.getPosition().x;
        float y = _model.getPosition().y;

        float xPixels =  (x * Tile.SIZE);
        float yPixels =  (y * Tile.SIZE);

        _currentFrame.setPosition(xPixels - _offset * (_scale/4) + ((_isFlipped) ? -_offset/4 : _offset/4), yPixels);
    }

    /**
     * Updates the direction in which the sprite is facing depending on whether the user is walking
     * to the left or to the right. This flip in direction is maintained until the user moves again
     */
    private void updateSpriteDirection() {
        if (Controls.isHeld(ControlAction.RIGHT)) {
            _isFlipped = false;
        }
        else if (Controls.isHeld(ControlAction.LEFT)) {
            _isFlipped = true;
        }

        _currentFrame.setFlip(_isFlipped, false);
    }

    /**
     * Initially loads textures and creates animations for them
     */
    private void loadTextures() {
        Texture textureSheet = new Texture("walkSheet.png");
        TextureRegion[][] region = TextureRegion.split(textureSheet, _frameWidth, _frameHeight);
        _walkingAnimation = new Animation<>(_frameInterval, region[0]);

        textureSheet = new Texture("jumpSheet.png");
        region = TextureRegion.split(textureSheet, _frameWidth, _frameHeight);
        _jumpAnimation = new Animation<>(_frameInterval, region[0]);

        textureSheet = new Texture("fallSheet.png");
        region = TextureRegion.split(textureSheet, _frameWidth, _frameHeight);
        _fallAnimation = new Animation<>(_frameInterval, region[0]);

        textureSheet = new Texture("idleSheet.png");
        region = TextureRegion.split(textureSheet, _frameWidth, _frameHeight);
        _idleAnimation = new Animation<>(_frameInterval, region[0]);

        _currentAnimation = _idleAnimation;
        _currentFrame = new Sprite(_currentAnimation.getKeyFrame(_stateTime, true));
        _currentFrame.setOrigin(_frameWidth / 2.0f, 0.0f);
    }

    /**
     * Update the sprite based on movement and animation interval
     */
    private void updateSprite() {
        // Player is grounded
        if (_model.getSpeed().y == 0.0f)
            if (Controls.isHeld(ControlAction.RIGHT) || Controls.isHeld(ControlAction.LEFT))
                _currentAnimation = _walkingAnimation;
            else
                _currentAnimation = _idleAnimation;
        // Player is in air
        else
            _currentAnimation = (_model.getSpeed().y > 0.0f) ? _jumpAnimation : _fallAnimation;

        _currentFrame = new Sprite(_currentAnimation.getKeyFrame(_stateTime, true));
        _currentFrame.setOrigin(_frameWidth / 2.0f, 0.0f);
        _currentFrame.setScale(_scale);
    }
}
