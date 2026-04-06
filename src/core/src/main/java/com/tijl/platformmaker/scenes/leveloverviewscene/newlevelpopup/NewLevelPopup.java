package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelpopup;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.ui.popupsystem.Popup;

public class NewLevelPopup extends Popup<NewLevelModel, NewLevelView, NewLevelController> {
    // Attributes

    // Constructors

    // Methods
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(new NewLevelModel(this), new NewLevelView(900, 400, true), NewLevelController.class);
    }
}
