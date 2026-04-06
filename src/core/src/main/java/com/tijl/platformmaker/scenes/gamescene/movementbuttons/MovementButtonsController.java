package com.tijl.platformmaker.scenes.gamescene.movementbuttons;

import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.scenes.shared.tile.Direction;

public class MovementButtonsController extends Controller<MovementButtons, MovementButtonsView> {
    //Attributes

    //Constructor

    //Methods
    public void pressLeft() {
        _model.press(Direction.LEFT);
    }

    public void pressUp() {
        _model.press(Direction.UP);
    }

    public void pressRight() {
        _model.press(Direction.RIGHT);
    }
}
