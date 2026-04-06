package com.tijl.platformmaker.scenes.editorscene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.designpatterns.MVC;
import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.editorscene.editor.CanvasController;
import com.tijl.platformmaker.scenes.editorscene.editor.CanvasModel;
import com.tijl.platformmaker.scenes.editorscene.editor.CanvasView;
import com.tijl.platformmaker.scenes.editorscene.editor.Editor;
import com.tijl.platformmaker.scenes.editorscene.erasersystem.Eraser;
import com.tijl.platformmaker.scenes.editorscene.erasersystem.EraserController;
import com.tijl.platformmaker.scenes.editorscene.erasersystem.EraserView;
import com.tijl.platformmaker.scenes.editorscene.exitbutton.ExitButton;
import com.tijl.platformmaker.scenes.editorscene.exitbutton.ExitButtonController;
import com.tijl.platformmaker.scenes.editorscene.exitbutton.ExitButtonView;
import com.tijl.platformmaker.scenes.editorscene.zoombutton.ZoomButtons;
import com.tijl.platformmaker.scenes.editorscene.zoombutton.ZoomButtonsController;
import com.tijl.platformmaker.scenes.editorscene.zoombutton.ZoomButtonsView;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelSaver;
import com.tijl.platformmaker.scenes.shared.level.LevelView;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelector;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelectorController;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelectorView;
import com.tijl.platformmaker.scenes.editorscene.panbutton.PanButton;
import com.tijl.platformmaker.scenes.editorscene.panbutton.PanButtonController;
import com.tijl.platformmaker.scenes.editorscene.panbutton.PanButtonView;
import com.tijl.platformmaker.scenes.editorscene.playbutton.PlayButton;
import com.tijl.platformmaker.scenes.editorscene.playbutton.PlayButtonController;
import com.tijl.platformmaker.scenes.editorscene.playbutton.PlayButtonView;
import com.tijl.platformmaker.scenes.shared.material.MaterialIDGenerator;
import com.tijl.platformmaker.scenesystem.Scene;
import com.tijl.platformmaker.scenes.shared.level.LevelBackground;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;
import com.tijl.platformmaker.ui.widgets.Toolbar;
import com.tijl.platformmaker.scenes.editorscene.undosystem.UndoController;
import com.tijl.platformmaker.scenes.editorscene.undosystem.UndoManager;
import com.tijl.platformmaker.scenes.editorscene.undosystem.UndoView;

/**
 * Manages all the elements in the editor
 */
public class EditorScene extends Scene {

    // Attributes
    private MVC<MaterialSelector, MaterialSelectorView, MaterialSelectorController> _materialSelectorMVC = null;
    private MVC<Level, LevelView, NullController<Level, LevelView>> _levelMVC = null;
    private MVC<CanvasModel, CanvasView, CanvasController> _canvasMVC = null;
    private MVC<Eraser, EraserView, EraserController> _eraserMVC = null;
    private MVC<UndoManager, UndoView, UndoController> _undoMVC = null;
    private MVC<PlayButton, PlayButtonView, PlayButtonController> _playButtonMVC = null;
    private MVC<Level, LevelBackground, NullController<Level, LevelBackground>> _backgroundMVC = null;
    private MVC<PanButton, PanButtonView, PanButtonController> _panButtonMVC = null;
    private MVC<ExitButton, ExitButtonView, ExitButtonController> _exitButtonMVC = null;
    private MVC<ZoomButtons, ZoomButtonsView, ZoomButtonsController> _zoomButtonMVC = null;

    private final Toolbar _toolbar = new Toolbar();
    private final Editor _editor = new Editor();
    private final EditorCameraHandler _cameraHandler = new EditorCameraHandler(_camera, _editor.getPanButton());
    private LevelSaver _saver;

    private Music _backgroundMusic;

    // Constructors
    /**
     * The constructor for an editor scene
     * @param uiViewport The viewport for the user interface
     * @param wvViewport The viewport for the world view
     */
    public EditorScene(Viewport uiViewport, Viewport wvViewport) {
        super(uiViewport, wvViewport);
    }

    // Methods
    /**
     * Open a level in the editor
     * @param level The level to edit
     */
    public void openLevel(Level level){
        // Close the previous level MVC
        if (_levelMVC != null) {
            _levelMVC.getModel().dispose();
            _worldView.removeActor(_levelMVC.getView());
        }

        // Set the level in the editor
        _editor.setLevel(level);

        // Create the MVCs for the level
        _levelMVC = MVCFactory.createMVC(level, LevelView.class, new NullController<>());

        if(_canvasMVC == null){
            _canvasMVC = MVCFactory.createMVC(new CanvasModel(_editor), new CanvasView(_worldView.getViewport()), CanvasController.class);
        }
        _saver = new LevelSaver(_levelMVC.getModel(), _canvasMVC.getModel(), _cameraHandler, new LevelSaver.RenderCallback() {
            @Override
            public void renderWorld() {
                _worldView.render();
                onWorldRender();
            }

            @Override
            public void renderAll() {
                render();
            }
        });

        // Reset the material ID generator
        MaterialIDGenerator.reset(_levelMVC.getModel().getLevelData().getMaterials());
    }

    /**
     * Gets called every frame
     * Updates the interface and world elements
     * @pre openLevel is called first
     */
    @Override
    public void update() {
        _saver.update();
        _cameraHandler.update();
        _editor.update();
        _zoomButtonMVC.getModel().update();
    }

    /**
     * This function gets called upon the scene being loaded
     * Initialises elements of this scene
     */
    @Override
    protected void start() {
        // Add the toolbar to the user interface
        _userInterface.addActor(_toolbar);

        // Create the MVCs for the canvas, material selector, eraser and undo manager
        if(_canvasMVC == null){
            _canvasMVC = MVCFactory.createMVC(new CanvasModel(_editor), new CanvasView(_worldView.getViewport()), CanvasController.class);
        }
        _materialSelectorMVC = MVCFactory.createMVC(_editor.getMaterialSelector(), MaterialSelectorView.class, MaterialSelectorController.class);
        _eraserMVC = MVCFactory.createMVC(_editor.getEraser(), EraserView.class, new EraserController());
        _undoMVC = MVCFactory.createMVC(_editor.getUndoManager(), UndoView.class, new UndoController());
        _playButtonMVC = MVCFactory.createMVC(new PlayButton(_levelMVC.getModel()), PlayButtonView.class, PlayButtonController.class);
        _backgroundMVC = MVCFactory.createMVC(_levelMVC.getModel(), LevelBackground.class, new NullController<>());
        _panButtonMVC = MVCFactory.createMVC(_editor.getPanButton(), PanButtonView.class, PanButtonController.class);
        _exitButtonMVC = MVCFactory.createMVC(ExitButton.class, ExitButtonView.class, ExitButtonController.class);
        _zoomButtonMVC = MVCFactory.createMVC(new ZoomButtons(_cameraHandler), ZoomButtonsView.class, ZoomButtonsController.class);

        // Set the viewport of the background
        _backgroundMVC.getView().setViewport(_worldView.getViewport());

        // Add the canvas to the world
        _worldView.addActor(_backgroundMVC.getView());
        _worldView.addActor(_canvasMVC.getView());
        _worldView.addActor(_levelMVC.getView());

        // Add the views to the toolbar
        _toolbar.addItem(_exitButtonMVC.getView());
        _toolbar.addItem(_playButtonMVC.getView());
        _toolbar.addItem(_panButtonMVC.getView());
        _toolbar.addItem(_undoMVC.getView());
        _toolbar.addItem(_eraserMVC.getView());
        _toolbar.addItem(_zoomButtonMVC.getView());
        _toolbar.addItem(_materialSelectorMVC.getView());

        // start background music
        _backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("backgroundEditor.mp3"));
        _backgroundMusic.setLooping(true);
        _backgroundMusic.setVolume(.15f);
        _backgroundMusic.play();

        // save the level the moment they enter to avoid new levels from being unsaved.
        _saver.save();
    }

    /**
     * This function gets called upon the scene being unloaded
     * Decomposes elements of this scene
     */
    @Override
    protected void end() {
        // Save the level
        _saver.save();

        // Remove the toolbar from the user interface
        _userInterface.clear();

        // Remove the views from the toolbar
        _toolbar.removeItem(_materialSelectorMVC.getView());
        _toolbar.removeItem(_eraserMVC.getView());
        _toolbar.removeItem(_undoMVC.getView());
        _toolbar.removeItem(_playButtonMVC.getView());
        _toolbar.removeItem(_panButtonMVC.getView());
        _toolbar.removeItem(_exitButtonMVC.getView());
        _toolbar.removeItem(_zoomButtonMVC.getView());

        // Remove the views from the world
        _worldView.removeActor(_canvasMVC.getView());
        _worldView.removeActor(_levelMVC.getView());

        _levelMVC.getModel().quit(false);

        // Stop music
        _backgroundMusic.dispose();

        // Reset camera
        _cameraHandler.resetZoom();
    }

    /**
     * This function gets called after the world view is rendered
     */
    @Override
    protected void onWorldRender() {
        SpriteBatch batch = _worldView.openBatch();
        _levelMVC.getView().drawFront(batch);
        _worldView.closeBatch();
    }

    @Override
    public void dispose() {
        if (SceneNavigator.getCurrentScene() == Scenes.EDITOR){
            _saver.save();
        }
    }
}
