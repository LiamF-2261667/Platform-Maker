package com.tijl.platformmaker.scenes.editorscene.erasersystem;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

/**
 * A view that displays the state of the eraser and allows the user to toggle it
 */
public class EraserView extends UIActor<Eraser, EraserController> {

    // Attributes
    private Container<Image> _container = new Container<Image>();
    private Image _iconOn;
    private Image _iconOff;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        // Load the images
        _iconOff = new Image(new Texture("EraserOff.png"));
        _iconOn = new Image(new Texture("EraserOn.png"));

        // Set up the container
        _container.setActor(_model.isErasing() ? _iconOn : _iconOff);
        _container.width(100);
        _container.height(100);

        // Add a listener to toggle the eraser
        _container.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _controller.toggleEraser();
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
        // Update the icon
        _container.setActor(_model.isErasing() ? _iconOn : _iconOff);
    }
}
