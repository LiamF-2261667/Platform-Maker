package com.tijl.platformmaker.scenes.gamescene.stopbutton;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

/**
 * A view to represent the stop button in the editor
 */
public class StopButtonView extends UIActor<StopButton, StopButtonController> {

    // Attributes
    private static final int SIZE = 100;
    private Table _table;
    private Image _stopIcon;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        // Set up the table
        _table = new Table();
        _table.setFillParent(true);
        _table.left().bottom();
        _table.pad(10);
        addActor(_table);

        // Load the images
        _stopIcon = new Image(new Texture("exit.png"));
        _stopIcon.setColor(0, 0, 0, 0.5f);
        _stopIcon.setSize(SIZE, SIZE);

        // Set up the container
        _table.add(_stopIcon).size(SIZE, SIZE);

        // Add a listener to toggle the eraser
        _stopIcon.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _controller.stop();
                Controls.setCancelled(ControlAction.TOUCH_WORLD, true);
                return true;
            }
        });
    }

    public Table getTable() { return _table; }

    /**
     * Updates the view according to the state of the model
     * @param observable the model
     * @param o the object that is passed along with the update
     */
    @Override
    public void update(Observable observable, Object o) {

    }
}
