package com.tijl.platformmaker.scenes.gamescene;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.designpatterns.MVC;
import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelOverlay;
import com.tijl.platformmaker.scenes.shared.level.LevelView;
import com.tijl.platformmaker.scenes.gamescene.movementbuttons.MovementButtons;
import com.tijl.platformmaker.scenes.gamescene.movementbuttons.MovementButtonsController;
import com.tijl.platformmaker.scenes.gamescene.movementbuttons.MovementButtonsView;
import com.tijl.platformmaker.scenes.gamescene.player.Player;
import com.tijl.platformmaker.scenes.gamescene.player.PlayerView;
import com.tijl.platformmaker.scenesystem.Scene;
import com.tijl.platformmaker.scenes.gamescene.stopbutton.StopButton;
import com.tijl.platformmaker.scenes.gamescene.stopbutton.StopButtonController;
import com.tijl.platformmaker.scenes.gamescene.stopbutton.StopButtonView;
import com.tijl.platformmaker.scenes.shared.level.LevelBackground;

/**
 * The scene where the game is played
 */
public class GameScene extends Scene {

    // Attributes
    private MVC<Player, PlayerView, NullController<Player, PlayerView>> _player;
    private MVC<Level, LevelView, NullController<Level, LevelView>> _levelMVC;
    private MVC<StopButton, StopButtonView, StopButtonController> _stopButton;
    private MVC<Level, LevelBackground, NullController<Level, LevelBackground>> _backgroundMVC;
    private MVC<Level, LevelOverlay, NullController<Level, LevelOverlay>> _overlayMVC;
    private MVC<MovementButtons, MovementButtonsView, MovementButtonsController> _movementButtons;
    private GameCameraHandler _cameraHandler;

    private Music _backgroundMusic;

    // Constructors
    /**
     * Constructor for the GameScene
     * @param uiViewport the viewport for the user interface
     * @param wvViewport the viewport for the world view
     */
    public GameScene(Viewport uiViewport, Viewport wvViewport) {
        super(uiViewport, wvViewport);
    }

    // Methods
    /**
     * Loads a level
     * @param level the level that will be loaded
     * @pre GameScene isn't loaded
     */
    public void openLevel(Level level) {
        // Close the previous level MVC
        if (_levelMVC != null) {
            _levelMVC.getModel().dispose();
            _worldView.removeActor(_levelMVC.getView());
        }

        // Create the level MVC
        _levelMVC = MVCFactory.createMVC(level, LevelView.class, new NullController<>());
    }

    /**
     * Gets called every frame
     * Updates the interface and world elements
     * @pre openLevel is called first
     */
    @Override
    public void update() {
        _movementButtons.getModel().update();
        _levelMVC.getModel().update();

        _cameraHandler.update();
        _backgroundMVC.getView().pan(_player.getModel().getPosition().x);
    }

    /**
     * This function gets called upon the scene being loaded
     * Initialises elements of this scene
     * @pre openLevel is called first
     */
    @Override
    protected void start() {
        // Start the level
        _levelMVC.getModel().play(false);

        // Create new MVCs
        _player = MVCFactory.createMVC(_levelMVC.getModel().getPlayer(), PlayerView.class, new NullController<>());
        _stopButton = MVCFactory.createMVC(new StopButton(_levelMVC.getModel()), StopButtonView.class, StopButtonController.class);
        _backgroundMVC = MVCFactory.createMVC(_levelMVC.getModel(), LevelBackground.class, new NullController<>());
        _movementButtons = MVCFactory.createMVC(new MovementButtons(), MovementButtonsView.class, MovementButtonsController.class);
        _backgroundMVC.getView().setViewport(_worldView.getViewport());
        _overlayMVC = MVCFactory.createMVC(_levelMVC.getModel(), LevelOverlay.class, new NullController<>());
        _overlayMVC.getView().setViewport(_worldView.getViewport());

        // Add the new MVCs to the world view
        _worldView.addActor(_backgroundMVC.getView());
        _worldView.addActor(_levelMVC.getView());
        _worldView.addActor(_player.getView());
//        _worldView.addActor(_overlayMVC.getView());   // overlay is drawn in onWorldRender()

        // Add the stop button to the user interface
        _userInterface.addActor(_stopButton.getView().getTable()).left();
        if (Gdx.app.getType() == Application.ApplicationType.Android)
            _userInterface.addActor(_movementButtons.getView().getTable()).expand().bottom().left();
        else
            _userInterface.addActor(new Actor()).expand();

        // Create the camera handler
        _cameraHandler = new GameCameraHandler(_camera, _levelMVC.getModel().getPlayer());

        // start background music
        _backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("backgroundGame.mp3"));
        _backgroundMusic.setLooping(true);
        _backgroundMusic.setVolume(.05f);
        _backgroundMusic.play();
    }

    /**
     * This function gets called upon the scene being unloaded
     * Decomposes elements of this scene
     * @pre start is called first
     */
    @Override
    protected void end() {
        _userInterface.clear();
        _worldView.removeActor(_player.getView());

        _levelMVC.getModel().quit(false);

        _overlayMVC.getView().dispose();    // dispose of particle effect if ended prematurely

        // Stop music
        _backgroundMusic.dispose();
    }

    /**
     * This function gets called after the world view is rendered
     */
    @Override
    protected void onWorldRender() {
        SpriteBatch batch = _worldView.openBatch();
        _levelMVC.getView().drawFront(batch);
        _overlayMVC.getView().draw(batch);
        _worldView.closeBatch();
    }
}
