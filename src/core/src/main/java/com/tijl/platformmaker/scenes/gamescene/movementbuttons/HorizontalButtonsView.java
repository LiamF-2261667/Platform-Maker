package com.tijl.platformmaker.scenes.gamescene.movementbuttons;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

/**
 * Class Description
 */
public class HorizontalButtonsView extends Table {

    // Attributes
    private boolean _isLeftPressed = false;
    private boolean _isRightPressed = false;

    private Image _leftButton;
    private Image _rightButton;

    // Constructors
    /**
     * Creates a new set of left and right buttons
     */
    public HorizontalButtonsView() {
        _leftButton = new Image(new Texture("MoveButtonLeft.png"));
        _rightButton = new Image(new Texture("MoveButtonRight.png"));

        _leftButton.setColor(1, 1, 1, 0.75f);
        _rightButton.setColor(1, 1, 1, 0.75f);

        add(_leftButton).left().size(300, 300).padRight((float) 300 / 20);
        add(_rightButton).left().size(300, 300);

        setTouchable(Touchable.enabled);
        left().bottom();
        setSize(2 * 300 + (float) 300 / 20, 300);

        super.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                handleTouchDown(x, y);
                return true;
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                handleTouchDragged(x, y);
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                handleTouchUp(x, y);
            }
        });
    }

    // Interfaces

    // Methods
    public boolean isLeftPressed() {
        return _isLeftPressed;
    }

    public boolean isRightPressed() {
        return _isRightPressed;
    }

    private void handleTouchDown(float x, float y) {
        if (x < getWidth() / 2) {
            _isLeftPressed = true;
            _leftButton.setColor(0.5f, 0.5f, 0.5f, 0.75f);
        } else {
            _isRightPressed = true;
            _rightButton.setColor(0.5f, 0.5f, 0.5f, 0.75f);
        }
    }

    private void handleTouchUp(float x, float y) {
        _isLeftPressed = false;
        _leftButton.setColor(1, 1, 1, 0.75f);

        _isRightPressed = false;
        _rightButton.setColor(1, 1, 1, 0.75f);
    }

    private void handleTouchDragged(float x, float y) {
        if (x < getWidth() / 2) {
            if (_isRightPressed) {
                _isRightPressed = false;
                _rightButton.setColor(1, 1, 1, 0.75f);
            }

            if (!_isLeftPressed) {
                _isLeftPressed = true;
                _leftButton.setColor(0.5f, 0.5f, 0.5f, 0.75f);
            }
        }
        else {
            if (_isLeftPressed) {
                _isLeftPressed = false;
                _leftButton.setColor(1, 1, 1, 0.75f);
            }

            if (!_isRightPressed) {
                _isRightPressed = true;
                _rightButton.setColor(0.5f, 0.5f, 0.5f, 0.75f);
            }
        }
    }
}
