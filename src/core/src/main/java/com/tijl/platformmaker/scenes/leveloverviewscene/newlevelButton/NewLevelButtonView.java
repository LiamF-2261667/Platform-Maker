package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelButton;

import com.tijl.platformmaker.ui.UIActor;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

public class NewLevelButtonView extends UIActor<NewLevelButton, NewLevelButtonController> {

    // Attributes
    private SimpleImageButton _button;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _button = new SimpleImageButton("levelOverview/newLevel.png");


        _button.addClickListener(() -> {
            _controller.onClick();
        });


        _button.setSize(400, 100);

        addActor(_button);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
