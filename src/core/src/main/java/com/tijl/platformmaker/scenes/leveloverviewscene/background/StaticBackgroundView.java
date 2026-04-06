package com.tijl.platformmaker.scenes.leveloverviewscene.background;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenesystem.WorldActor;

import java.util.Observable;

/**
 * Class Description
 */
public class StaticBackgroundView extends WorldActor<StaticBackground, NullController<StaticBackground, StaticBackgroundView>> {

    // Attributes
    private Texture _backgroundTexture;

    // Constructors

    // Methods
    /**
     * Draws this object
     * @param batch contains the texture of this object
     */
    @Override
    public void draw(SpriteBatch batch) {
        int backgroundDuplicates = (int)Math.ceil((double)_model.getViewport().getScreenWidth() / _backgroundTexture.getWidth());
        for (int i = 0; i <= backgroundDuplicates; ++i)
            drawBackground(batch, i);
    }

    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _backgroundTexture = new Texture(_model.getBackgroundPath());
        _backgroundTexture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
    }

    @Override
    public void update(Observable observable, Object o) {
        _backgroundTexture.dispose();

        _backgroundTexture = new Texture(_model.getBackgroundPath());
        _backgroundTexture.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
    }

    /**
     * Draw the background
     * @param batch spritebatch
     * @param position the position of the background relative to other duplicates of the background
     */
    public void drawBackground(SpriteBatch batch, int position) {
        Vector2 lowerLeft = new Vector2(0, _model.getViewport().getScreenHeight());
        _model.getViewport().unproject(lowerLeft);

        Vector2 upperRight = new Vector2(_model.getViewport().getScreenWidth(), 0);
        _model.getViewport().unproject(upperRight);

        float visibleWidth = upperRight.x - lowerLeft.x;
        float visibleHeight = upperRight.y - lowerLeft.y;

        batch.draw(
            _backgroundTexture,
            lowerLeft.x + _backgroundTexture.getWidth() * position, lowerLeft.y,
            _backgroundTexture.getWidth(), visibleHeight,
            0, 1,
            1, 0
        );
    }
}
