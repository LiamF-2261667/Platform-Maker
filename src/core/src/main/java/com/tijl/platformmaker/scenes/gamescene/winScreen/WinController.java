package com.tijl.platformmaker.scenes.gamescene.winScreen;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Class Description
 */
public class WinController extends Controller<WinModel, WinView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * Handles the event when the again button is clicked.
     */
    public void againButtonClicked() {
        _model.playAgain();
    }

    /**
     * Handles the event when the return button is clicked.
     */
    public void returnButtonClicked() {
        _model.returnToOverview();
    }
}
