package com.tijl.platformmaker.scenesystem;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.ui.UserInterface;

/**
 * Manages all the elements in one "page" of the application.
 */
public abstract class Scene {

    // Attributes
    protected UserInterface _userInterface;
    protected WorldView _worldView;
    protected Camera _camera;

    // Constructors
    public Scene(Viewport uiViewport, Viewport wvViewport) {
        _userInterface = new UserInterface(uiViewport);
        _worldView = new WorldView(wvViewport);
        _camera = wvViewport.getCamera();
    }

    // Methods
    /**
     * Gets called every frame
     * Renders the interface and the world
     */
    public void render() {
        _worldView.render();
        onWorldRender();
        _userInterface.render();
        onInterfaceRender();
    }

    public void load() {
        _userInterface.load();
        start();
    }

    public void unload() {
        // close ui & wv
        end();
    }

    /**
     * Gets called every frame
     * Updates the interface and world elements
     */
    public abstract void update();

    /**
     * This function gets called upon the scene being loaded
     * Initialises elements of this scene
     */
    protected abstract void start();

    /**
     * This function gets called upon the scene being unloaded
     * Decomposes elements of this scene
     */
    protected abstract void end();

    /**
     * This function gets called upon the world being rendered
     */
    protected void onWorldRender() { }

    /**
     * This function gets called upon the interface being rendered
     */
    protected void onInterfaceRender() { }
    
    /**
     * Disposes the scene
     */
    public void dispose() { }
}
