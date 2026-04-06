package com.tijl.platformmaker.scenes.editorscene.exitbutton;

import com.tijl.platformmaker.ui.UIActor;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

public class ExitButtonView extends UIActor<ExitButton, ExitButtonController> {

    // Attributes
    private SimpleImageButton _button;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _button = new SimpleImageButton("editor/exit.png");
        _button.setSize(100, 100);

        _button.addClickListener(() -> _controller.exit());

        addActor(_button);
        setWidth(100);
        setHeight(100);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
