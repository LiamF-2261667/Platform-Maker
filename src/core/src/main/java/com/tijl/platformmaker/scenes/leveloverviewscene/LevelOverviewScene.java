package com.tijl.platformmaker.scenes.leveloverviewscene;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.designpatterns.MVC;
import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.leveloverviewscene.background.StaticBackground;
import com.tijl.platformmaker.scenes.leveloverviewscene.background.StaticBackgroundView;
import com.tijl.platformmaker.scenes.leveloverviewscene.importButton.ImportButton;
import com.tijl.platformmaker.scenes.leveloverviewscene.importButton.ImportButtonController;
import com.tijl.platformmaker.scenes.leveloverviewscene.importButton.ImportButtonView;
import com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview.LevelOverview;
import com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview.LevelOverviewController;
import com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview.LevelOverviewView;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelSelectedEvent;
import com.tijl.platformmaker.scenes.leveloverviewscene.newlevelButton.NewLevelButtonController;
import com.tijl.platformmaker.scenes.leveloverviewscene.newlevelButton.NewLevelButton;
import com.tijl.platformmaker.scenes.leveloverviewscene.newlevelButton.NewLevelButtonView;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenesystem.Scene;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.ui.widgets.Logo;

/**
 * Manages all the elements of the level overview
 */
public class LevelOverviewScene extends Scene {

    // Attributes
    private MVC<LevelOverview, LevelOverviewView, LevelOverviewController> _levelOverviewMVC;
    private MVC<StaticBackground, StaticBackgroundView, NullController<StaticBackground, StaticBackgroundView>> _backgroundMVC;
    private MVC<ImportButton, ImportButtonView, ImportButtonController> _importButtonMVC;
    private MVC<NewLevelButton, NewLevelButtonView, NewLevelButtonController> _newLevelMVC;

    private Music _backgroundMusic;

    // Constructors
    /**
     * Creates a new level overview scene
     * @param uiViewport The viewport for the user interface
     * @param wvViewport The viewport for the world view
     */
    public LevelOverviewScene(Viewport uiViewport, Viewport wvViewport) {
        super(uiViewport, wvViewport);
    }

    // Methods
    /**
     * Gets called every frame
     * Updates the interface and world elements
     */
    @Override
    public void update() {

    }

    /**
     * This function gets called upon the scene being loaded
     * Initialises elements of this scene
     */
    @Override
    protected void start() {
        _userInterface.addActor(new Logo()).size(500, 250);

        LevelOverviewView levelOverviewView = new LevelOverviewView();
        _userInterface.addActor(levelOverviewView).fill().expand().space(20);
        _levelOverviewMVC = MVCFactory.createMVC(LevelOverview.class, levelOverviewView, LevelOverviewController.class);

        StaticBackground staticBackground = new StaticBackground(_worldView.getViewport(), "levelOverview/bg.png");
        _backgroundMVC = MVCFactory.createMVC(staticBackground, StaticBackgroundView.class, new NullController<>());
        _worldView.addActor(_backgroundMVC.getView());

        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            Table buttonsTable = new Table();
            _userInterface.addActor(buttonsTable).fill().expandX().space(20);

            _importButtonMVC = MVCFactory.createMVC(ImportButton.class, ImportButtonView.class, ImportButtonController.class);
            buttonsTable.add(_importButtonMVC.getView()).size(400, 100).center().bottom().padBottom(20).padRight(20);

            _newLevelMVC = MVCFactory.createMVC(NewLevelButton.class, NewLevelButtonView.class, NewLevelButtonController.class);
            buttonsTable.add(_newLevelMVC.getView()).size(400, 100).center().bottom().padBottom(20);
        }
        else {
            _newLevelMVC = MVCFactory.createMVC(NewLevelButton.class, NewLevelButtonView.class, NewLevelButtonController.class);
            _userInterface.addActor(_newLevelMVC.getView()).size(400, 100).center().bottom().padBottom(20);
        }

        // start background music
        _backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("backgroundOverview.mp3"));
        _backgroundMusic.setLooping(true);
        _backgroundMusic.setVolume(.2f);
        _backgroundMusic.play();
    }

    /**
     * This function gets called upon the scene being unloaded
     * Decomposes elements of this scene
     */
    @Override
    protected void end() {
        _userInterface.clear();

        // Stop music
        _backgroundMusic.dispose();
    }
}
