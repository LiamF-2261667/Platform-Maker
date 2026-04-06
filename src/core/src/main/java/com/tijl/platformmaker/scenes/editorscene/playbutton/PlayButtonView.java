package com.tijl.platformmaker.scenes.editorscene.playbutton;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

/**
 * A view to represent the play button in the editor
 */
public class PlayButtonView extends UIActor<PlayButton, PlayButtonController> {

    // Attributes
    private Image _playIcon;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        // Load the images
        _playIcon = new Image(new Texture("Play.png"));

        // Set up icon
        this.addActor(_playIcon);
        this.setWidth(100);
        this.setHeight(100);

        // Add a listener to toggle the eraser
        _playIcon.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _controller.play();
                return true;
            }
        });
    }

    /**
     * Updates the view according to the state of the model
     * @param observable the model
     * @param o the object that is passed along with the update
     */
    @Override
    public void update(Observable observable, Object o) {

    }
}
