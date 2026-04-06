package com.tijl.platformmaker.scenes.gamescene.stopbutton;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Controller for the stop button, to handle interactions with the view
 */
public class StopButtonController extends Controller<StopButton, StopButtonView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * Stops playing the level
     */
    public void stop() {
        _model.stop();
    }
}
