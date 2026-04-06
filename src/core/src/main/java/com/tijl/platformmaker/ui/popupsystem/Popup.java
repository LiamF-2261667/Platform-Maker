package com.tijl.platformmaker.ui.popupsystem;

import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.designpatterns.MVC;
import com.tijl.platformmaker.ui.UserInterface;

/**
 * A popup that is displayed on top of the screen.
 */
public abstract class Popup<M extends PopupModel, V extends PopupView<M, ?>, C extends Controller<M, V>> {

    // Attributes
    /**
     * The MVC that this popup should display.
     */
    protected MVC<M, V, C> _mvc = null;

    private UserInterface _uiHolder;

    // Constructors
    /**
     * Creates a new popup.
     */
    public Popup() {
        setup();
    }
    /**
     * Creates a new popup.
     * @param autoSetup Whether the popup should be set up automatically.
     */
    public Popup(boolean autoSetup) {
        if (autoSetup)
            setup();
    }

    // Methods
    /**
     * Opens the popup.
     * @pre The _mvc is filled
     */
    public void open() {
        assert _mvc != null : "The _mvc is not filled";

        _uiHolder = UserInterface.getActiveInterface();
        _uiHolder.addPopup(_mvc.getView().getTable());
    }

    /**
     * Closes the popup.
     */
    public void close() {
        if (_uiHolder != null)
            _uiHolder.removePopup(_mvc.getView().getTable());
    }

    /**
     * Sets up the popup.
     */
    protected abstract void setup();

    /**
     * Called when the popup is opened.
     */
    protected void onOpen() { }

    /**
     * Called when the popup is closed.
     */
    protected void onClose() { }
}
