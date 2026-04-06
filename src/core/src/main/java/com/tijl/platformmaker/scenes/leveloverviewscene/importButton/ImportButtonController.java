package com.tijl.platformmaker.scenes.leveloverviewscene.importButton;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Class Description
 */
public class ImportButtonController extends Controller<ImportButton, ImportButtonView> {

    // Attributes

    // Constructors

    // Methods
    /**
     * On button click
     */
    public void onClick() {
        _model.importAny();
    }

}
