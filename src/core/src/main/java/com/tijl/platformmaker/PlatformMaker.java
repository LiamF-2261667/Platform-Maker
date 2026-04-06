package com.tijl.platformmaker;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenesystem.SceneManager;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

/**
 * The main class for the PlatformMaker application
 */
public class PlatformMaker extends ApplicationAdapter {

    // Attributes
    /**
     * The width of the application
     */
    public static final int WIDTH = (Tile.SIZE * 20) / 2;

    /**
     * The height of the application
     */
    public static final int HEIGHT = Tile.SIZE * 10;

    private Viewport _uiViewport;
    private Viewport _wvViewport;
    private SceneManager _sceneManager;

    // Constructors

    // Methods
    /**
     * Gets called when the application is starting
     */
    @Override
    public void create() {
        _uiViewport = new ExtendViewport(1920, 1080);
        _wvViewport = new ExtendViewport(WIDTH, HEIGHT);
        _sceneManager = new SceneManager(_uiViewport, _wvViewport);

        SceneNavigator.setSceneManager(_sceneManager);
        new Controls().setWorldView(_wvViewport);
    }

    /**
     * Gets called every frame
     */
    @Override
    public void render() {
        ScreenUtils.clear(Color.LIGHT_GRAY);

        _sceneManager.update();
        _sceneManager.render();
        Controls.update();
    }

    /**
     * Gets called when the application closes
     */
    @Override
    public void dispose() {
        _sceneManager.dispose();
    }

    /**
     * Gets called when the application is resized
     */
    @Override
    public void resize(int width, int height) {
        _uiViewport.update(width, height, true);
        _wvViewport.update(width, height, true);
    }
}
