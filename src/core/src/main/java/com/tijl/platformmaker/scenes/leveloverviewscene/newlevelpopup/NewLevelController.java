package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelpopup;

import com.tijl.platformmaker.designpatterns.Controller;

public class NewLevelController extends Controller<NewLevelModel, NewLevelView> {
    // Attributes

    // Constructors

    // Methods
    public void cancel(){ _model.cancel(); }
    public void confirm(String input){_model.confirm(input);}
    public void onInput(String input) { _model.checkInput(input); }
}
