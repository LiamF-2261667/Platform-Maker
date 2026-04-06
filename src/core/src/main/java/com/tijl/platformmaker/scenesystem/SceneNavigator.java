package com.tijl.platformmaker.scenesystem;

/**
 * A singleton to navigate between scenes
 */
public class SceneNavigator {

    // Attributes
    private static SceneManager _sceneManager;
    private static Scenes _prevScene;

    // Constructors

    // Methods
    /**
     * Sets the scene manager to navigate with
     * @param sceneManager the scene manager
     */
    public static void setSceneManager(SceneManager sceneManager) {
        _sceneManager = sceneManager;
    }

    /**
     * Loads a new scene
     * @param scene the scene that will be loaded
     */
    public static void loadScene(Scenes scene) {
        _prevScene = _sceneManager.getCurrentSceneType();
        _sceneManager.loadScene(scene);
    }

    /**
     * Loads the previous scene
     */
    public static void returnToPreviousScene() {
        if (_prevScene == null) {
            _sceneManager.loadScene(Scenes.LEVEL_OVERVIEW);
            return;
        }

        Scenes temp = _sceneManager.getCurrentSceneType();
        _sceneManager.loadScene(_prevScene);
        _prevScene = temp;
    }

    public static Scenes getCurrentScene() {
        return _sceneManager.getCurrentSceneType();
    }
    public static Scenes getPreviousScene() { return _prevScene; }
}
