package com.tijl.platformmaker.scenes.editorscene.playbutton;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.level.Level;

/**
 * Represents the play button in the editor
 */
public class PlayButton extends Model {

    // Attributes
    private final Level _level;

    // Constructors
    /**
     * Creates a new play button
     * @param level The level to play
     */
    public PlayButton(Level level) {
        _level = level;
    }

    // Methods
    /**
     * Starts playing the level
     */
    public void play() {
        _level.play(true);
    }
}
