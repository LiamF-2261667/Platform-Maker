package com.tijl.platformmaker.inputs;

import com.badlogic.gdx.InputAdapter;
import com.tijl.platformmaker.dataobjects.Position;

public class ControlsInputProcessor extends InputAdapter {
    // Attributes
    private float _scrollAmount = 0.0f;
    private final Position _mousePosition = new Position(0, 0);

    // Constructors

    // Methods
    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        _mousePosition.x = screenX;
        _mousePosition.y = screenY;
        return false;
    }

    public Position getMousePosition() { return _mousePosition; }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        _scrollAmount = amountY;
        return false;
    }

    public float getScrollAmount() { return _scrollAmount; }

    /**
     * Resets the scroll amount
     */
    public void resetScrollAmount() { _scrollAmount = 0.0f; }
}
