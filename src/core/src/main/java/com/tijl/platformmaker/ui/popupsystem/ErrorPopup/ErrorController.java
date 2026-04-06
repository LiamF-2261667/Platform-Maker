package com.tijl.platformmaker.ui.popupsystem.ErrorPopup;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Class Description
 */
public class ErrorController extends Controller<ErrorModel, ErrorView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * React on the "okay"-button press
     */
    public void onOk() {
        _model.ok();
    }
}
