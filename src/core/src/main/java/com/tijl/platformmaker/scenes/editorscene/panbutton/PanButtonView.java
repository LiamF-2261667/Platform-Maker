package com.tijl.platformmaker.scenes.editorscene.panbutton;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

public class PanButtonView extends UIActor<PanButton, PanButtonController> {

    // Attributes
    private Container<Image> _container = new Container<Image>();
    private Image _panInactiveIcon;
    private Image _panActiveIcon;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        // Load the images
        _panInactiveIcon = new Image(new Texture("pan_inactive.png"));
        _panActiveIcon = new Image(new Texture("pan_active.png"));

        // Set up the container
        _container.setActor(_model.isActive() ? _panActiveIcon : _panInactiveIcon);
        _container.width(100);
        _container.height(100);

        // Add a listener to toggle the eraser
        _container.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _controller.toggle();
                return true;
            }
        });

        // Add the container to the view
        _container.setFillParent(true);
        _container.right();
        this.addActor(_container);
        this.setWidth(100);
        this.setHeight(100);
    }

    /**
     * Updates the view according to the state of the model
     * @param observable the model
     * @param o the object that is passed along with the update
     */
    @Override
    public void update(Observable observable, Object o) {
        _container.setActor(_model.isActive() ? _panActiveIcon : _panInactiveIcon);
    }
}
