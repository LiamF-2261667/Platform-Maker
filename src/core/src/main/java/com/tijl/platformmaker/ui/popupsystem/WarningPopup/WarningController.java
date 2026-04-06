package com.tijl.platformmaker.ui.popupsystem.WarningPopup;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Class Description
 */
public class WarningController extends Controller<WarningModel, WarningView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * React to the okay button being pressed
     */
    public void onOk() {
        _model.ok();
    }
}
