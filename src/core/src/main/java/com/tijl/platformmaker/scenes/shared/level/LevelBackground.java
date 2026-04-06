package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenesystem.WorldActor;

import java.util.Observable;

public class LevelBackground extends WorldActor<Level, NullController<Level, LevelBackground>> {
    // Attributes
    private Texture _backgroundTexture;
    private Viewport _viewport;
    private float _playerPositionX = 0.0f;
    private final float _panSpeed = 2.0f;

    // Constructors

    // Methods
    public void setViewport(Viewport viewport) { _viewport = viewport; }
    public void pan(float playerPositionX) { _playerPositionX = playerPositionX; }

    @Override
    public void setup() {
        _backgroundTexture = _model.getLevelData().getBackgroundImage();
        _backgroundTexture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
    }

    @Override
    public void draw(SpriteBatch batch) {
        int backgroundDuplicates = (int)Math.ceil((double)_viewport.getScreenWidth() / _backgroundTexture.getWidth());
        for (int i = 0; i <= backgroundDuplicates; ++i)
            drawBackground(batch, i);
    }

    /**
     * Draw the background
     * @param batch spritebatch
     * @param position the position of the background relative to other duplicates of the background
     */
    public void drawBackground(SpriteBatch batch, int position) {
        Vector2 lowerLeft = new Vector2(0, _viewport.getScreenHeight());
        _viewport.unproject(lowerLeft);

        Vector2 upperRight = new Vector2(_viewport.getScreenWidth(), 0);
        _viewport.unproject(upperRight);

        float visibleWidth = upperRight.x - lowerLeft.x;
        float visibleHeight = upperRight.y - lowerLeft.y;

        float zoom = ((OrthographicCamera)_viewport.getCamera()).zoom;
        float actualWidth = _backgroundTexture.getWidth() * zoom;
        batch.draw(_backgroundTexture,
            lowerLeft.x + actualWidth * position, lowerLeft.y,
            actualWidth, visibleHeight,
            (_playerPositionX / visibleWidth) * _panSpeed, 1.0f,
            1.0f + (_playerPositionX / visibleWidth) * _panSpeed, 0.0f);
    }

    @Override
    public void update(Observable observable, Object o) { }
}
