package com.tijl.platformmaker.scenes.editorscene.MaterialCreation;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.ui.popupsystem.Popup;

public class MaterialCreationPopup extends Popup<MaterialCreation, MaterialCreationView, MaterialCreationController> {
    // Attributes

    // Constructors

    // Methods
    /**
     * Sets up the popup.
     */
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(new MaterialCreation(this), MaterialCreationView.class, MaterialCreationController.class);
    }
}
