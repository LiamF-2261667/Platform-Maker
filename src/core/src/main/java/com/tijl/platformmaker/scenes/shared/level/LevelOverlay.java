package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.shared.tile.Tile;
import com.tijl.platformmaker.scenesystem.WorldActor;

import java.util.Observable;

/**
 * An overlay over a level to show player loss and win
 * @pre This is the topmost world actor drawn on screen
 */
public class LevelOverlay  extends WorldActor<Level, NullController<Level, LevelOverlay>> {
    // Attributes
    private Color _fadeColor;
    private Texture _overlayTexture;
    private Viewport _viewport;
    private boolean _isFading;
    private float _fadeAlpha;
    private Texture _deadPlayer = new Texture("tex/material_0.png");
    private FloatPosition _playerPosition;
    private ParticleEffect _winEffect = new ParticleEffect();
    private boolean _isCelebrating;
    // Constructors

    // Methods
    public void setViewport(Viewport viewport) { _viewport = viewport; }

    @Override
    public void setup() {
        _isFading = false;
        _fadeAlpha = 0;
        _fadeColor = Color.BLACK;
        _isCelebrating = false;

        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(_fadeColor);
        pixmap.fill();
        _overlayTexture = new Texture(pixmap);
        pixmap.dispose(); // Dispose Pixmap after creating the texture

        _winEffect.load(Gdx.files.internal("fireworks/fireworks.p"), Gdx.files.internal("fireworks"));
    }

    @Override
    public void draw(SpriteBatch batch) {
        if(_model.playerLost()){
            drawPlayerLoss(batch);
        } else if (_model.playerWon() && !_model.isOpenPopup()) {
            drawPlayerWin(batch);
        }
    }

    /**
     * Draw what happens when player lost
     * @param batch The sprite batch to draw in
     */
    private void drawPlayerLoss(SpriteBatch batch){
        if (_model.playerLost() && !_isFading) {
            startFade();
        }
        if (_fadeAlpha >= 1){ stopFade(); }
        if (_isFading) {
            _fadeAlpha += Gdx.graphics.getDeltaTime() * 0.75f;
            repositionPlayer();
            drawOverlay(batch);
        }
    }

    /**
     * Draw an overlay
     * @param batch The sprite batch to draw in
     */
    private void drawOverlay(SpriteBatch batch) {
        Vector2 lowerLeft = new Vector2(0, _viewport.getScreenHeight());
        _viewport.unproject(lowerLeft);

        Vector2 upperRight = new Vector2(_viewport.getScreenWidth(), 0);
        _viewport.unproject(upperRight);

        float visibleWidth = upperRight.x - lowerLeft.x;
        float visibleHeight = upperRight.y - lowerLeft.y;

        //batch.draw(_deadPlayer, _playerPosition.x * Tile.SIZE, _playerPosition.y * Tile.SIZE);
        batch.setColor(1, 1, 1, _fadeAlpha); // Set alpha for fade effect
        batch.draw(_overlayTexture,
            lowerLeft.x, lowerLeft.y,
            visibleWidth, visibleHeight);
        batch.setColor(1, 1, 1, 1); // Reset color to avoid affecting other sprites
    }

    /**
     * Draw what happens when player won
     * @param batch The sprite batch to draw in
     */
    private void drawPlayerWin(SpriteBatch batch){
        if (_model.playerWon() && !_isCelebrating) {
            startCelebrating();
        }
        if (_winEffect.isComplete()){
            stopCelebrating();
        }
        if (_isCelebrating){
            repositionPlayer();
            _winEffect.update(Gdx.graphics.getDeltaTime());
            _winEffect.draw(batch);
        }
    }

    /**
     * Keep the player at the same position on loss and win
     * @post The player is reset to the position he lost or won
     */
    private void repositionPlayer(){
        _model.getPlayer().setPosition(_playerPosition);
        _model.getPlayer().setSpeed(new Vector2(0, 0));
    }

    @Override
    public void update(Observable observable, Object o) { }

    /**
     * Start the screen fade
     */
    private void startFade(){
        _isFading = true;
        _playerPosition = _model.getPlayer().getPosition();
    }

    /**
     * Stop the screen fade
     * @post level is marked to restart
     */
    private void stopFade(){
        _isFading = false;
        _fadeAlpha = 0;

        _model.shouldRestart();
    }

    /**
     * Start the celebrations
     */
    private void startCelebrating(){
        _isCelebrating = true;
        _playerPosition = _model.getPlayer().getPosition();

        _winEffect.setPosition(_playerPosition.x * Tile.SIZE, _playerPosition.y * Tile.SIZE);
        _winEffect.start();
    }

    /**
     * Stop the celebrations
     * @post level is marked to quit
     */
    private void stopCelebrating(){
        _isCelebrating = false;

//        _model.shouldQuit();
        _model.shouldOpenPopup();
    }

    public void dispose(){
        _overlayTexture.dispose();
        _deadPlayer.dispose();
        _winEffect.dispose();
    }
}
