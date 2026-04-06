package com.tijl.platformmaker.scenes.editorscene.playbutton;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Controller for the play button, to handle interactions with the view
 */
public class PlayButtonController extends Controller<PlayButton, PlayButtonView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * Starts playing the level
     */
    public void play() {
        _model.play();
    }
}
