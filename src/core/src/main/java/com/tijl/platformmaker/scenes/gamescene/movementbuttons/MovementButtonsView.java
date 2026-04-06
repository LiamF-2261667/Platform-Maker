package com.tijl.platformmaker.scenes.gamescene.movementbuttons;

import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.scenes.shared.tile.Direction;
import com.tijl.platformmaker.ui.UIActor;

import java.util.HashMap;
import java.util.Observable;

public class MovementButtonsView extends UIActor<MovementButtons, MovementButtonsController> {

    //Attributes
    private static final int BUTTON_SIZE = 300;
    private Table _table;
    private JumpButtonView _jumpButton;
    private HorizontalButtonsView _horizontalButtons;

    //Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        // Load the images
        _table = new Table();
        _table.setFillParent(true);
        _table.left().bottom();
        addActor(_table);

        // Create the buttons
        _jumpButton = new JumpButtonView();
        _horizontalButtons = new HorizontalButtonsView();

        // Add the buttons to the table
        _table.add(_horizontalButtons).left();
        _table.add().expandX();
        _table.add(_jumpButton).right().size(BUTTON_SIZE, BUTTON_SIZE);
        _table.pad(10);
    }

    public Table getTable() { return _table; }

    /**
     * Updates the view according to the state of the model
     * @param observable the model
     * @param o the object that is passed along with the update
     */
    @Override
    public void update(Observable observable, Object o) {
        // Update the buttons
        if (_jumpButton.isPressed())
            _controller.pressUp();

        if (_horizontalButtons.isLeftPressed())
            _controller.pressLeft();

        if (_horizontalButtons.isRightPressed())
            _controller.pressRight();
    }
}
