package com.tijl.platformmaker.scenes.gamescene.movementbuttons;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;

/**
 * Represents the jump button in the game view
 */
public class JumpButtonView extends Image {

    // Attributes
    private boolean _isPressed = false;

    // Constructors
    /**
     * Creates a new jump button
     */
    public JumpButtonView() {
        super(new Texture("MoveButtonJump.png"));
        setColor(1, 1, 1, 0.75f);
        setTouchable(Touchable.enabled);

        super.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _isPressed = true;
                setColor(0.5f, 0.5f, 0.5f, 0.75f);

                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                _isPressed = false;
                setColor(1, 1, 1, 0.75f);
            }
        });
    }

    // Interfaces

    // Methods
    public boolean isPressed() {
        return _isPressed;
    }
}
