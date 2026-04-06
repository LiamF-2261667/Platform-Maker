package com.tijl.platformmaker.inputs;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.input.GestureDetector;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenesystem.WorldView;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * The application controls management class which maps the libGDX keys to application controls.
 * Supports multiple key pressed for one control
 */
public class Controls {

    // Attributes
    private static final ControlsInputProcessor _inputProcessor = new ControlsInputProcessor();
    private static final ControlsGestureProcessor _gestureProcessor = new ControlsGestureProcessor();

    private static final HashMap<ControlAction, ArrayList<Integer>> _controls =
        new HashMap<ControlAction, ArrayList<Integer>>() {{
            put(ControlAction.LEFT, new ArrayList<Integer>() {{ add(Input.Keys.LEFT); add(Input.Keys.A); }});
            put(ControlAction.RIGHT, new ArrayList<Integer>() {{ add(Input.Keys.RIGHT); add(Input.Keys.D); }});
            put(ControlAction.JUMP, new ArrayList<Integer>() {{ add(Input.Keys.SPACE); add(Input.Keys.UP); }});
        }};

    private static final HashMap<ControlAction, ArrayList<Integer>> _ctrl_controls =
        new HashMap<ControlAction, ArrayList<Integer>>() {{
            put(ControlAction.UNDO, new ArrayList<Integer>() {{ add(Input.Keys.Z); }});
            put(ControlAction.ERASE, new ArrayList<Integer>() {{ add(Input.Keys.E); }});
        }};

    private static final ArrayList<ControlAction> _cancelledActions = new ArrayList<ControlAction>();
    private static final ArrayList<ControlAction> _heldActions = new ArrayList<ControlAction>();
    private static final ArrayList<ControlAction> _pressedActions = new ArrayList<ControlAction>();
    private static ArrayList<ControlAction> _prevHeldActions = new ArrayList<ControlAction>();
    private static ArrayList<ControlAction> _prevPressedActions = new ArrayList<ControlAction>();

    private static final ArrayList<Position> _dragPositions = new ArrayList<Position>();
    private static ControlAction _previousCancelledAction = ControlAction.TOUCH_WORLD;
    private static Position _currentDragPosition = null;
    private static Position _initialTouchPosition = null;
    private static WorldView _worldView;

    private static Vector2 _panning = new Vector2(0, 0);

    // Constructors

    // Methods
    /**
     * Set the world view
     * @param wvViewport the world view viewport
     */
    public void setWorldView(Viewport wvViewport) {
        _worldView = new WorldView(wvViewport);
    }

    /**
     * Update the control actions
     * @post all cancelled actions are now available again
     * @post initial touch position is cleared if touch is released
     * @post initial touch position is set if touch is pressed
     * @post drag positions are updated if touch is dragged
     */
    public static void update() {
        // Reset held and pressed actions
        _prevPressedActions = new ArrayList<>(_pressedActions);
        _prevHeldActions = new ArrayList<>(_heldActions);
        _heldActions.clear();
        _pressedActions.clear();

        // reset current drag position & the panning
        _currentDragPosition = null;
        _panning = new Vector2(0, 0);

        updatePanning();
        updateOnTouch();

        // clear all cancelled actions
        _cancelledActions.clear();
        _inputProcessor.resetScrollAmount();
        _gestureProcessor.resetZoom();
    }

    /**
     * Update the panning
     * @post panning is updated
     */
    private static void updatePanning() {
        if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
            if (Gdx.input.isTouched() && Gdx.input.isButtonPressed(Input.Buttons.RIGHT))
                _panning = new Vector2(-Gdx.input.getDeltaX(), Gdx.input.getDeltaY());
        }
        else if (Gdx.app.getType() == Application.ApplicationType.Android) {
            if (Gdx.input.isTouched() && _gestureProcessor.getZoomAmount() == 0 && Gdx.input.isButtonPressed(Input.Buttons.RIGHT))
                _panning = new Vector2(-Gdx.input.getDeltaX(), Gdx.input.getDeltaY());
        }
    }

    private static void updateOnTouch() {
        if (Gdx.app.getType() == Application.ApplicationType.Android
            && !isTouching() && _gestureProcessor.tapped()) {
            if (_previousCancelledAction == ControlAction.TOUCH_WORLD) {
                _previousCancelledAction = null;
                _gestureProcessor.resetTap();
                return;
            }
            _dragPositions.clear();
            _initialTouchPosition = getCurrentTapPosition();

            _dragPositions.add(_initialTouchPosition);
            _currentDragPosition = _initialTouchPosition;
            _gestureProcessor.resetTap();
        }

        else if (isTouching() && !_cancelledActions.contains(ControlAction.TOUCH_WORLD)) {
            if (_initialTouchPosition == null) {
                _dragPositions.clear();
                _initialTouchPosition = getTouchPosition();

                if (Gdx.app.getType() == Application.ApplicationType.Android && !_gestureProcessor.tapped())
                    return;

                _dragPositions.add(_initialTouchPosition);
                _currentDragPosition = _initialTouchPosition;
                _gestureProcessor.resetTap();
            }
        }

        // clear initial touch position if touch is released
        else if (releasedTouch()) {
            _initialTouchPosition = null;
            _dragPositions.clear();
            _gestureProcessor.resetHold();
            _gestureProcessor.resetTap();
        }

        // Otherwise, if there still is a touch input
        else if (holdingTouch()) {
            // add drag positions
            Position touchPos = getTouchPosition();
            if (touchPos != null && (_dragPositions.isEmpty() || !_dragPositions.get(_dragPositions.size() - 1).equals(touchPos))) {
                _dragPositions.add(touchPos);
                _currentDragPosition = touchPos;
            }
        }

        if (_cancelledActions.contains(ControlAction.TOUCH_WORLD)) {
            _previousCancelledAction = ControlAction.TOUCH_WORLD;
        }
    }

    private static boolean holdingTouch() {
        if (Gdx.app.getType() == Application.ApplicationType.Android)
            return _gestureProcessor.holding(100)
                && _initialTouchPosition != null
                && Gdx.input.isButtonPressed(Input.Buttons.LEFT);
        else {
            return Gdx.input.isTouched()
                && _initialTouchPosition != null
                && Gdx.input.isButtonPressed(Input.Buttons.LEFT);
        }
    }

    private static boolean releasedTouch() {
        return !(Gdx.input.isTouched() && Gdx.input.isButtonPressed(Input.Buttons.LEFT))
            && _initialTouchPosition != null;
    }

    private static boolean isTouching() {
        return Gdx.input.justTouched()
            && Gdx.input.isButtonPressed(Input.Buttons.LEFT);
    }

    /**
     * Set an action as pressed this update
     * @param action the control action
     * @param pressed true if pressed | false if not pressed
     */
    public static void setActionPressed(ControlAction action, boolean pressed) {
        if (pressed)  {
            if (!_prevPressedActions.contains(action) || !_prevHeldActions.contains(action)) {
                _pressedActions.add(action);
                _heldActions.add(action);
            }
            else {
                _heldActions.add(action);
            }
        }

        else {
            _pressedActions.remove(action);
            _heldActions.remove(action);
        }
    }

    /**
     * Get the panning, eg. the delta of the mouse movement while holding right mouse button
     * @return the panning
     */
    public static Vector2 getPanning() {
        return _panning;
    }

    /**
     * Get any panning, eg. the delta of the mouse movement while holding any mouse button
     * @return the panning
     */
    public static Vector2 getAnyPanning() {
        if (Gdx.input.isTouched() && !_gestureProcessor.zoomed()) {
            return new Vector2(-Gdx.input.getDeltaX(), Gdx.input.getDeltaY());
        }
        return new Vector2(0, 0);
    }

    /**
     * Cancel a control action
     * @param controlAction the control action to cancel
     * @param cancelled true if cancelled | false if not cancelled
     */
    public static void setCancelled(ControlAction controlAction, boolean cancelled) {
        if (cancelled) {
            if (!_cancelledActions.contains(controlAction))
                _cancelledActions.add(controlAction);
        }
        else _cancelledActions.remove(controlAction);
    }

    /**
     * Checks whether a control is cancelled
     * @param controlAction the control action to check
     * @return true if cancelled | false if not cancelled
     */
    public static boolean isCancelled(ControlAction controlAction) {
        return _cancelledActions.contains(controlAction);
    }

    /**
     * Checks whether a control is pressed and released
     * @param controlAction the application control
     * @return true if pressed | false if not pressed
     */
    public static boolean isPressed(ControlAction controlAction) {
        return isPressed(controlAction, false);
    }
    /**
     * Checks whether a control is pressed and released
     * @param controlAction the application control
     * @param requiresCtrl true if control requires ctrl | false if not
     * @return true if pressed | false if not pressed
     */
    public static boolean isPressed(ControlAction controlAction, boolean requiresCtrl) {
        return isKey(controlAction, requiresCtrl, true);
    }

    /**
     * Checks whether a control is being held
     * @param controlAction the application control
     * @return true if held | false if not held
     */
    public static boolean isHeld(ControlAction controlAction) {
        return isHeld(controlAction, false);
    }
    /**
     * Checks whether a control is being held
     * @param controlAction the application control
     * @param requiresCtrl true if control requires ctrl | false if not
     * @return true if held | false if not held
     */
    public static boolean isHeld(ControlAction controlAction, boolean requiresCtrl) {
        return isKey(controlAction, requiresCtrl, false);
    }

    /**
     * Checks whether a control is being pressed/held
     * @param controlAction the application control
     * @param requiresCtrl true if control requires ctrl | false if not
     * @param pressed true if control should be pressed | false if control should be held
     * @return true if control is pressed/held | false if control is not pressed/held
     */
    private static boolean isKey(ControlAction controlAction, boolean requiresCtrl, boolean pressed) {
        // If control requires ctrl but ctrl is not pressed
        if (requiresCtrl && !Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) && !Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT))
            return false;

        // Get the controls to use
        HashMap<ControlAction, ArrayList<Integer>> controlsToUse = requiresCtrl ? _ctrl_controls : _controls;

        // If control is not available or is cancelled
        if (!controlsToUse.containsKey(controlAction) || isCancelled(controlAction))
            return false;

        // Check if any of the keys are pressed
        for (int key : controlsToUse.get(controlAction)) {
            if (pressed && (Gdx.input.isKeyJustPressed(key) || _pressedActions.contains(controlAction)))
                return true;
            else if (!pressed && (Gdx.input.isKeyPressed(key) || _heldActions.contains(controlAction)))
                return true;
        }

        // Return false if no keys are pressed
        return false;
    }

    /**
     * Get the current touch position in world coordinates
     * @return the current touch position
     */
    private static Position getCurrentTouchPosition() {
        Vector2 touchPos = new Vector2();
        touchPos.set(Gdx.input.getX(), Gdx.input.getY());   // click coordinates in viewport
        _worldView.getViewport().unproject(touchPos);    // convert viewport coordinates to world

        int x = (int) Math.floor(touchPos.x / Tile.SIZE);
        int y = (int) Math.floor(touchPos.y / Tile.SIZE);

        return new Position(x, y);
    }

    private static Position getCurrentTapPosition() {
        Vector2 touchPos = new Vector2();
        touchPos.set(_gestureProcessor.getTapPosition().x, _gestureProcessor.getTapPosition().y);   // click coordinates in viewport
        _worldView.getViewport().unproject(touchPos);    // convert viewport coordinates to world

        int x = (int) Math.floor(touchPos.x / Tile.SIZE);
        int y = (int) Math.floor(touchPos.y / Tile.SIZE);

        return new Position(x, y);
    }

    /**
     * Get the touch down position
     * Given in world coordinates
     * @return the touch down position | null if no touch down
     */
    public static Position getTouchDownPosition() {
        if (Gdx.input.justTouched() && !_cancelledActions.contains(ControlAction.TOUCH_WORLD)) {
            return getCurrentTouchPosition();
        }

        return null;
    }

    /**
     * Get the touch up position
     * Given in world coordinates
     * @return the touch up position | null if no touch up
     */
    public static Position getTouchUpPosition() {
        if (!Gdx.input.isTouched() && _initialTouchPosition != null && !_cancelledActions.contains(ControlAction.DRAG_WORLD)) {
            return getCurrentTouchPosition();
        }

        return null;
    }

    /**
     * Get the touch position
     * Given in world coordinates
     * @return the touch position | null if no touch
     */
    public static Position getTouchPosition() {
        if (Gdx.input.isTouched() && !_cancelledActions.contains(ControlAction.TOUCH_WORLD)) {
            return getCurrentTouchPosition();
        }

        return null;
    }

    /**
     * Get the drag positions
     * Given in world coordinates
     * @return the drag positions | null if no drag
     */
    public static List<Position> getDragPositions() {
        // If touch is released and no actions are cancelled
        if (!Gdx.input.isTouched() && !_cancelledActions.contains(ControlAction.DRAG_WORLD)) {
            // Return drag positions if there are more than one
            if (_dragPositions.size() > 1) return _dragPositions;
        }

        // Otherwise, return null
        return null;
    }

    /**
     * Get the current drag position
     * Given in world coordinates
     * @return the current drag position | null if no drag
     */
    public static Position getCurrentDragPosition() {
        return _currentDragPosition;
    }

    /**
     * Check if the user is dragging
     * @return true if dragging | false if not dragging
     */
    public static boolean isDragging() {
        return _dragPositions.size() > 1;
    }

    /**
     * Get the initial drag position
     * Given in world coordinates
     * @return the initial drag position | null if no drag
     */
    public static Position getInitialDragPosition() {
        if (_dragPositions.size() > 1) {
            return _dragPositions.get(0);
        }

        return null;
    }

    /**
     * Get the drag positions
     * Given in world coordinates
     * @return the drag positions | null if no drag
     */
    public static List<Position> getCurrentDragPositions() {
        return _dragPositions;
    }

    /**
     * Get the scroll amount
     * @return the scroll amount
     */
    public static float getScrollAmount() { return Math.abs(getZoomAmount()); }

    private static float getZoomAmount() {
        if (Gdx.app.getType() == Application.ApplicationType.Desktop)
            return _inputProcessor.getScrollAmount();
        else if (Gdx.app.getType() == Application.ApplicationType.Android)
            return -_gestureProcessor.getZoomAmount();
        return 0.0f;
    }

    public static boolean isScrollingUp() { return getZoomAmount() > 0; }
    public static boolean isScrollingDown() { return getZoomAmount() < 0; }

    /**
     * Get the input processor
     * @return the input processor
     */
    public static InputProcessor getInputProcessor() { return _inputProcessor; }
    public static GestureDetector.GestureAdapter getGestureProcessor() { return _gestureProcessor; }

    /**
     * Get the mouse position
     * @return the mouse position
     */
    public static Position getMousePosition() { return getPosition(); }

    private static Position getPosition() {
        if (Gdx.app.getType() == Application.ApplicationType.Desktop)
            return _inputProcessor.getMousePosition();
        else if (Gdx.app.getType() == Application.ApplicationType.Android)
            return _gestureProcessor.getZoomPosition();
        return new Position(0, 0);
    }
}
