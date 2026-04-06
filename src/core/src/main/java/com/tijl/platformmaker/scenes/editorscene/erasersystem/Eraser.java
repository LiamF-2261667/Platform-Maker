package com.tijl.platformmaker.scenes.editorscene.erasersystem;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelectionEvent;

/**
 * Manages the state of the eraser
 */
public class Eraser extends Model implements EventHandler {

    // Attributes
    private boolean _isErasing = false;

    // Constructors
    public Eraser() {
        EventManager.getInstance().registerEvent(this, MaterialSelectionEvent.class);
    }

    // Methods
    /**
     * Start erasing the tiles
     */
    public void erase() {
        _isErasing = true;
        changed(_isErasing);
    }

    /**
     * Stop erasing the tiles
     */
    public void stopErasing() {
        _isErasing = false;
        changed(_isErasing);
    }

    /**
     * Toggle erasing the tiles
     * If erasing, stop erasing
     * If not erasing, start erasing
     */
    public void toggleErasing() {
        _isErasing = !_isErasing;
        changed(_isErasing);
    }

    /**
     * Check if the eraser is erasing
     * @return True if the eraser is erasing, false otherwise
     */
    public boolean isErasing() {
        return _isErasing;
    }

    public void update() {
        if (Controls.isPressed(ControlAction.ERASE, true))
            toggleErasing();
    }

    @Override
    public void handle(Object event) {
        if (event instanceof MaterialSelectionEvent) {
            if (_isErasing)
                toggleErasing();
        }
    }
}
