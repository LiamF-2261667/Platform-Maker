package com.tijl.platformmaker.inputs;

import com.badlogic.gdx.input.GestureDetector;
import com.tijl.platformmaker.dataobjects.Position;

public class ControlsGestureProcessor extends GestureDetector.GestureAdapter {
    // Attributes
    private boolean _isZooming = false;
    private boolean _isTapping = false;
    private boolean _isHolding = false;

    private double _initialHoldTime = 0.0;
    private float _zoomAmount = 0.0f;
    private Position _zoomPosition = new Position(0, 0);
    private Position _tapPosition = new Position(0, 0);

    // Constructors

    // Methods
    @Override
    public boolean touchDown(float x, float y, int pointer, int button) {
        _zoomPosition = new Position((int)x, (int)y);
        _initialHoldTime = System.currentTimeMillis();
        _isHolding = true;
        return false;
    }

    @Override
    public boolean tap(float x, float y, int count, int button) {
        if (Controls.isCancelled(ControlAction.TOUCH_WORLD))
            return false;

        _isTapping = true;
        _tapPosition = new Position((int)x, (int)y);
        return false;
    }

    @Override
    public boolean zoom(float initialDistance, float distance) {
        _isZooming = true;
        _zoomAmount = (distance - initialDistance) / 500.0f;
        Controls.setCancelled(ControlAction.DRAG_WORLD, true);
        Controls.setCancelled(ControlAction.TOUCH_WORLD, true);
        return true;
    }

    public float getZoomAmount() { return _zoomAmount; }
    public Position getZoomPosition() { return _zoomPosition; }
    public Position getTapPosition() { return _tapPosition; }

    public boolean zoomed() { return _isZooming; }
    public boolean tapped() { return _isTapping; }
    public boolean holding(double heldMs) {
        return _isHolding && System.currentTimeMillis() - _initialHoldTime >= heldMs;
    }

    public void resetZoom() {
        _isZooming = false;
        _zoomAmount = 0.0f;
    }

    public void resetTap() { _isTapping = false; }

    public void resetHold() { _isHolding = false; }
}
