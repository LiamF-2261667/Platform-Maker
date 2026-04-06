package com.tijl.platformmaker.scenes.editorscene.panbutton;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.editorscene.materialselector.MaterialSelectionEvent;

/**
 * Decides whether the pan button is active or not
 */
public class PanButton extends Model implements EventHandler {

    // Attributes
    private boolean _active = false;

    // Constructors
    public PanButton() {
        EventManager.getInstance().registerEvent(this, MaterialSelectionEvent.class);
    }

    // Methods
    public boolean isActive() { return _active; }

    /**
     * Toggles the active state of the pan button
     */
    public void toggle() {
        _active = !_active;
        changed(_active);
    }

    @Override
    public void handle(Object event) {
        if (event instanceof MaterialSelectionEvent) {
            if (_active)
                toggle();
        }
    }
}
