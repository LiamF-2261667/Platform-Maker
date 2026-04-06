package com.tijl.platformmaker.scenes.editorscene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.editorscene.panbutton.PanButton;

/**
 * A class to handle the camera in the editor
 */
public class EditorCameraHandler {

    // Attributes
    private final OrthographicCamera _camera;
    private final PanButton _panButton;

    private final float _maxZoom = 2.0f;
    private final float _standardZoom = 1.0f;
    private final float _minZoom = 0.2f;
    private final float _zoomAmount = 0.04f;

    // Constructors
    /**
     * The constructor for an editor camera handler
     * @param camera The camera that will be handled
     * @param panButton The button that will be used to pan the camera
     */
    public EditorCameraHandler(Camera camera, PanButton panButton) {
        _camera = (OrthographicCamera) camera;
        _panButton = panButton;
    }

    // Methods
    /**
     * Updates the camera
     */
    public void update() {
        // Scrolling
        float scrollAmount = Controls.getScrollAmount();
        if (Controls.isScrollingDown())
            zoomIn(scrollAmount * _zoomAmount, Controls.getMousePosition());
        if (Controls.isScrollingUp())
            zoomOut(scrollAmount * _zoomAmount, Controls.getMousePosition());

        // Panning
        Vector2 panning = _panButton.isActive() ? Controls.getAnyPanning() : Controls.getPanning();
        float xpos = panning.x * _camera.zoom;
        float ypos = panning.y * _camera.zoom;

        if ((_camera.position.y + ypos) / _camera.zoom < _camera.viewportHeight / 2.0f) {
            ypos = ((_camera.viewportHeight / 2.0f) - _camera.position.y / _camera.zoom) * _camera.zoom;
        }

        _camera.translate(xpos, ypos, 0);
    }

    public float getZoom() { return _camera.zoom; }
    public FloatPosition getPosition() { return new FloatPosition(_camera.position.x, _camera.position.y); }

    /**
     * Zooms the camera out
     */
    public void zoomOut() { zoomOut(_zoomAmount); }

    /**
     * Zooms the camera to the given zoom
     * @param zoom the zoom to set the camera to
     */
    public void setZoom(float zoom) {
        if (zoom < _minZoom) {
            _camera.zoom = _minZoom;
        } else if (zoom > _maxZoom) {
            _camera.zoom = _maxZoom;
        } else {
            _camera.zoom = zoom;
        }
    }

    /**
     * Zooms the camera to the given zoom
     * @param zoom the zoom to set the camera to
     * @param position the position to zoom in on
     */
    public void setZoom(float zoom, FloatPosition position) {
        setZoom(zoom);
        _camera.position.set(position.x, position.y, 0);
    }

    /**
     * Zooms the camera out to the maximum zoom
     */
    public void zoomOutMax() {
        _camera.zoom = _maxZoom;
    }

    /**
     * Zooms the camera out to the minimum zoom
     * @param position the position to zoom out on
     */
    public void zoomOutMax(FloatPosition position) {
        zoomOutMax();
        _camera.position.set(position.x, position.y, 0);
    }

    /**
     * Zooms the camera in to the minimum zoom
     */
    public void zoomInMax() {
        _camera.zoom = _minZoom;
    }

    /**
     * Zooms the camera in to the maximum zoom
     * @param position the position to zoom in on
     */
    public void zoomInMax(FloatPosition position) {
        zoomInMax();
        _camera.position.set(position.x, position.y, 0);
    }

    /**
     * Zooms the camera out
     * @param amount the amount the camera is zoomed out
     */
    public void zoomOut(float amount) {
        _camera.zoom += amount;
        if (_camera.zoom > _maxZoom)
            _camera.zoom = _maxZoom;
    }

    /**
     * Zooms the camera out
     * @param amount the amount the camera is zoomed out
     * @param position the position to zoom out on
     */
    public void zoomOut(float amount, Position position) {
        if (canZoomOut()) {
            zoomOut(amount);

            float centerX = position.x - Gdx.graphics.getWidth() / 2.0f;
            float centerY = position.y - Gdx.graphics.getHeight() / 2.0f;

            // Update the camera position to zoom out on the mouse position
            _camera.translate(-centerX * amount, -centerY * amount, 0);
        }
    }

    /**
     * Zooms the camera in
     */
    public void zoomIn() { zoomIn(_zoomAmount); }

    /**
     * Zooms the camera in
     * @param amount the amount the camera is zoomed in
     */
    public void zoomIn(float amount) {
        _camera.zoom -= amount;
        if (_camera.zoom < _minZoom)
            _camera.zoom = _minZoom;
    }

    /**
     * Zooms the camera in
     * @param amount the amount the camera is zoomed in
     * @param position the position to zoom in on
     */
    public void zoomIn(float amount, Position position) {
        if (canZoomIn()) {
            zoomIn(amount);

            float centerX = position.x - Gdx.graphics.getWidth() / 2.0f;
            float centerY = position.y - Gdx.graphics.getHeight() / 2.0f;

            // Update the camera position to zoom in on the mouse position
            _camera.translate(centerX * amount, -centerY * amount, 0);
        }
    }

    /**
     * Resets the camera to the default zoom amount
     */
    public void resetZoom() {
        _camera.zoom = _standardZoom;
    }

    public boolean canZoomIn() { return _camera.zoom > _minZoom; }
    public boolean canZoomOut() { return _camera.zoom < _maxZoom; }
}
