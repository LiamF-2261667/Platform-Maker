package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.PlatformMaker;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenes.editorscene.EditorCameraHandler;
import com.tijl.platformmaker.scenes.editorscene.editor.CanvasModel;
import com.tijl.platformmaker.scenesystem.SceneNavigator;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.Deflater;

/**
 * A class that saves levels
 */
public class LevelSaver {

    // Attributes
    private final Level _level;
    private final CanvasModel _canvas;
    private float _time;
    private RenderCallback _renderCallback;
    private EditorCameraHandler _cameraHandler;

    // Constructors
    /**
     * Constructor for the LevelSaver
     * @param level The level to save
     * @param canvas The canvas to disable while saving
     * @param cameraHandler The camera handler
     * @param renderCallback The callback to render the scene
     */
    public LevelSaver(Level level, CanvasModel canvas, EditorCameraHandler cameraHandler, RenderCallback renderCallback) {
        _time = 0.0f;
        _level = level;
        _canvas = canvas;
        _renderCallback = renderCallback;
        _cameraHandler = cameraHandler;
    }

    // Interfaces
    public interface RenderCallback {
        void renderWorld();
        void renderAll();
    }

    // Methods
    /**
     * Updates the level saver
     */
    public void update() {
        _time += Gdx.graphics.getDeltaTime();
        if (_time >= 10) {
            //System.out.println("Save");
            save();
            _time = 0.0f;
        }
    }

    /**
     * Saves the level
     */
    public void save() {
        // Clear the screen
        Gdx.gl.glClearColor(0, 0, 0, 1);

        FloatPosition camPos = _cameraHandler.getPosition();
        float camZoom = _cameraHandler.getZoom();

        _canvas.setVisible(false);
        _cameraHandler.zoomOutMax(new FloatPosition(PlatformMaker.WIDTH, PlatformMaker.HEIGHT));
        _renderCallback.renderWorld();

        Pixmap pixmap = Pixmap.createFromFrameBuffer(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        _level.getLevelData().setThumbnail(new Texture(pixmap));

        _canvas.setVisible(true);
        _cameraHandler.setZoom(camZoom, camPos);
        _renderCallback.renderAll();

        FileManager fileManager = new FileManager();
        fileManager.exportLevel(_level);
    }
}
