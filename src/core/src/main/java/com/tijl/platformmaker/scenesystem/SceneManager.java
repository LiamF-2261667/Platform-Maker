package com.tijl.platformmaker.scenesystem;

import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelSelectedEvent;
import com.tijl.platformmaker.scenes.editorscene.EditorScene;
import com.tijl.platformmaker.scenes.gamescene.GameScene;
import com.tijl.platformmaker.scenes.leveloverviewscene.LevelOverviewScene;
import com.tijl.platformmaker.scenes.shared.level.FileManager;
import com.tijl.platformmaker.scenes.shared.material.TextureUploader;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages the several scenes in the application.
 * Decides which scene should be loaded and rendered.
 */
public class SceneManager implements EventHandler {

    // Attributes
    private Scene _currentScene = null;
    private HashMap<Scenes, Scene> _scenes = new HashMap<Scenes, Scene>();

    // Constructors
    public SceneManager(Viewport uiViewport, Viewport wvViewport) {
        setupScenes(uiViewport, wvViewport);

        // Register the scene manager as an event handler
        EventManager.getInstance().registerEvent(this, LevelSelectedEvent.class);
    }

    // Methods
    /**
     * Gets the current scene type
     * @return the current scene type
     */
    public Scenes getCurrentSceneType() {
        // Gets the key of the current scene
        return _scenes.entrySet().stream()
                .filter(entry -> entry.getValue() == _currentScene)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    /**
     * Loads a given scene
     * @param scene the scene that will be loaded
     * @post unloads the previous scene
     * @post scene will be set as the current scene
     */
    public void loadScene(Scenes scene) {
        _currentScene.unload();
        _currentScene = _scenes.get(scene);
        _currentScene.load();
    }

    /**
     * Gets called every frame
     * Renders the current scene
     */
    public void render() {
        if (_currentScene == null)
            return;

        _currentScene.render();
    }

    /**
     * Gets called every frame
     * Updates the current scene
     */
    public void update() {
        if (_currentScene == null)
            return;

        _currentScene.update();
    }

    /**
     * Disposes the scenes
     */
    public void dispose() {
        for (Scene scene : _scenes.values()) {
            scene.dispose();
        }
    }

    /**
     * Initialise the scenes that the manager supports
     * @param uiViewport the viewport for all the interface elements
     * @param wvViewport the viewport for the world objects
     */
    private void setupScenes(Viewport uiViewport, Viewport wvViewport) {
        // Create the scenes
        LevelOverviewScene levelOverviewScene = new LevelOverviewScene(uiViewport, wvViewport);
        EditorScene editorScene = new EditorScene(uiViewport, wvViewport);
        GameScene gameScene = new GameScene(uiViewport, wvViewport);

        // Save the scenes in the hashmap
        _scenes.put(Scenes.LEVEL_OVERVIEW, levelOverviewScene);
        _scenes.put(Scenes.EDITOR, editorScene);
        _scenes.put(Scenes.GAME, gameScene);

        // Load the first scene
        _currentScene = _scenes.get(Scenes.LEVEL_OVERVIEW);
        _currentScene.load();
    }

    @Override
    public void handle(Object event) {
        if (event instanceof LevelSelectedEvent) {
            LevelSelectedEvent levelSelectedEvent = (LevelSelectedEvent) event;
            TextureUploader.setCurrentWorkingDirectory(
                FileManager.LEVELS_FOLDER + "/" + levelSelectedEvent.getLevel().getFolderName() + "/"
            );

            levelSelectedEvent.getLevel().load();
            ((GameScene)_scenes.get(Scenes.GAME)).openLevel(levelSelectedEvent.getLevel());
            ((EditorScene)_scenes.get(Scenes.EDITOR)).openLevel(levelSelectedEvent.getLevel());
        }
    }
}
