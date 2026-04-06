package com.tijl.platformmaker.ui.widgets;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.tijl.platformmaker.dataobjects.FloatPosition;

import java.util.ArrayList;

/**
 * A simple wrapper for an image button, based on Image
 */
public class SimpleImageButton extends Image {

    // Attributes
    private boolean _isToggle;
    private boolean _isToggled;
    private boolean _isEnabled;
    private ArrayList<ClickListener> _clickListeners = new ArrayList<>();
    private ArrayList<ToggleListener> _toggleListeners = new ArrayList<>();

    private FloatPosition _touchDownPosition;

    // Constructors
    /**
     * Constructor for the SimpleImageButton
     * @param imagePath The path to the image to be displayed
     */
    public SimpleImageButton(String imagePath) {
        this(imagePath, false);
    }
    /**
     * Constructor for the SimpleImageButton
     * @param imagePath The path to the image to be displayed
     * @param isToggle Whether the button is a toggle button
     */
    public SimpleImageButton(String imagePath, boolean isToggle) {
        super(new Texture(imagePath));
        _isToggle = isToggle;
        _isToggled = false;
        _isEnabled = true;
    }

    // Interfaces
    /**
     * Interface for a click listener
     */
    public interface ClickListener {
        /**
         * Gets called when the button is clicked
         */
        void onClick();
    }

    /**
     * Interface for a toggle listener
     */
    public interface ToggleListener {
        /**
         * Gets called when the button is toggled
         * @param isToggled Whether the button is toggled
         */
        void onToggle(boolean isToggled);
    }

    // Methods
    /**
     * Adds a click listener to the button
     * @param listener The listener to add
     */
    public void addClickListener(ClickListener listener) {
        _clickListeners.add(listener);

        this.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (_isEnabled) {
                    setColor(0.2f, 0.2f, 0.2f, 1);
                    _touchDownPosition = new FloatPosition(x, y);
                    return true;
                }
                return false;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                setColor(1, 1, 1, 1);

                if (_touchDownPosition == null || _touchDownPosition.distance(new FloatPosition(x, y)) >= 20)
                    return;

                for (ClickListener clickListener : _clickListeners) {
                    clickListener.onClick();
                }
            }
        });
    }

    /**
     * Adds a toggle listener to the button
     * @param listener The listener to add
     */
    public void addToggleListener(ToggleListener listener) {
        _toggleListeners.add(listener);

        this.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (_isEnabled) {
                    if (_isToggle) {
                        _isToggled = !_isToggled;
                        if (_isToggled)
                            setColor(0.2f, 0.2f, 0.2f, 1);
                        else
                            setColor(1, 1, 1, 1);

                        for (ToggleListener toggleListener : _toggleListeners) {
                            toggleListener.onToggle(_isToggled);
                        }
                    }
                }
                return true;
            }
        });
    }

    /**
     * Sets the button to be enabled or disabled
     * @param isEnabled Whether the button is enabled
     */
    public void setEnabled(boolean isEnabled) {
        _isEnabled = isEnabled;

        if (_isEnabled)
            setColor(1, 1, 1, 1);
        else
            setColor(0.6f, 0.6f, 0.6f, 1);
    }
}
