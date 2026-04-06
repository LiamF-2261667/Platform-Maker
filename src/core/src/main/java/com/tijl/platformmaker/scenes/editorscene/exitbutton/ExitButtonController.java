package com.tijl.platformmaker.scenes.editorscene.exitbutton;

import com.tijl.platformmaker.designpatterns.Controller;

public class ExitButtonController extends Controller<ExitButton, ExitButtonView> {

    public void exit() {
        _model.exit();
    }
}
