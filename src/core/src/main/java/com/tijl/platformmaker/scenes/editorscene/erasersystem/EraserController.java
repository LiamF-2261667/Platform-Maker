package com.tijl.platformmaker.scenes.editorscene.erasersystem;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Handles the interaction between the eraser model and view
 */
public class EraserController extends Controller<Eraser, EraserView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * Toggle the eraser
     */
    public void toggleEraser() {
        _model.toggleErasing();
    }
}
