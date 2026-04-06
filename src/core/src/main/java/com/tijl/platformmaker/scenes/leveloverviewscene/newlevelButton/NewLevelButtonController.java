package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelButton;

import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.scenes.leveloverviewscene.newlevelpopup.NewLevelPopup;

public class NewLevelButtonController extends Controller<NewLevelButton, NewLevelButtonView> {
    // Attributes

    // Constructors

    // Methods
    public void onClick() {
        new NewLevelPopup().open();
    }
}
