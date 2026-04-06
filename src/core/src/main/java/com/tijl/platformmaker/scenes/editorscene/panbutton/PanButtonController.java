package com.tijl.platformmaker.scenes.editorscene.panbutton;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * The controller for the pan button
 */
public class PanButtonController extends Controller<PanButton, PanButtonView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * Toggles the active state of the pan button
     */
    public void toggle() {
        _model.toggle();
    }
}
