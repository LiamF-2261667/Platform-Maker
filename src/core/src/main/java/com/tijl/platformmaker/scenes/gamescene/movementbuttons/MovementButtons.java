package com.tijl.platformmaker.scenes.gamescene.movementbuttons;


import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.shared.tile.Direction;

/**
 * Represents the play button in the editor
 */
public class MovementButtons extends Model {

    // Attributes

    // Constructors
    /**
     * Creates a new play button
     */
    public MovementButtons() {}

    // Methods
    public void update() {
        changed();
    }

    public void press(Direction direction) {
        if (direction == Direction.LEFT)
            Controls.setActionPressed(ControlAction.LEFT, true);

        if (direction == Direction.RIGHT)
            Controls.setActionPressed(ControlAction.RIGHT, true);

        if (direction == Direction.UP)
            Controls.setActionPressed(ControlAction.JUMP, true);
    }
}
