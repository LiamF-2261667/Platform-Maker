package com.tijl.platformmaker.scenes.gamescene.stopbutton;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.level.Level;

/**
 * Represents the stop button in the editor
 */
public class StopButton extends Model {

    // Attributes
    private final Level _level;

    // Constructors
    /**
     * Constructor for the StopButton
     * @param level the level that will be stopped
     */
    public StopButton(Level level) {
        _level = level;
    }

    // Methods
    /**
     * Stops playing the level
     */
    public void stop() {
        _level.quit();
    }
}
