package com.tijl.platformmaker.scenes.editorscene.zoombutton;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.editorscene.EditorCameraHandler;

public class ZoomButtons extends Model {
    // Attributes
    private final EditorCameraHandler _cameraHandler;
    private boolean _isPressed;

    // Constructors
    public ZoomButtons(EditorCameraHandler cameraHandler) {
        _cameraHandler = cameraHandler;
    }

    // Methods
    public void update() {
        if (!_isPressed)
            changed();
    }

    /**
     * Updates the camera so that it zooms in
     * @post Button is set as pressed
     */
    public void zoomIn() {
        _isPressed = true;
        _cameraHandler.zoomIn(0.25f);
    }

    /**
     * Updates the camera so that it zooms out
     * @post Button is set as pressed
     */
    public void zoomOut() {
        _isPressed = true;
        _cameraHandler.zoomOut(0.25f);
    }

    /**
     * @return whether the camera can be further zoomed out
     */
    public boolean isMaximum() { return !_cameraHandler.canZoomOut(); }

    /**
     * @return whether the camera can be further zoomed in
     */
    public boolean isMinimum() { return !_cameraHandler.canZoomIn(); }

    public void setReleased() { _isPressed = false; }
}
