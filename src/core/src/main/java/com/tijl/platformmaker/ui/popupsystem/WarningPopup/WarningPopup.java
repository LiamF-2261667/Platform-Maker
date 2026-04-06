package com.tijl.platformmaker.ui.popupsystem.WarningPopup;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.ui.popupsystem.Popup;

/**
 * Class Description
 */
public class WarningPopup extends Popup<WarningModel, WarningView, WarningController> {

    // Attributes
    private String _title;
    private String _message;
    private String _iconPath = null;
    private WarningPopupListener _listener = null;

    // Constructors
    /**
     * Creates a new ErrorPopup.
     * @param title The title of the popup
     * @param message The message of the popup
     * @param iconPath The path to the icon of the popup
     */
    public WarningPopup(String title, String message, String iconPath) {
        super(false);
        _title = title;
        _message = message;
        _iconPath = iconPath;
        setup();
    }
    /**
     * Creates a new ErrorPopup.
     * @param title The title of the popup
     * @param message The message of the popup
     * @param iconPath The path to the icon of the popup
     * @param listener The listener for the popup
     */
    public WarningPopup(String title, String message, String iconPath, WarningPopupListener listener) {
        super(false);
        _title = title;
        _message = message;
        _iconPath = iconPath;
        _listener = listener;
        setup();
    }

    // Interfaces
    /**
     * Interface for the listener of the popup.
     */
    public interface WarningPopupListener {
        /**
         * React to the okay button being pressed
         */
        void onOk();
    }

    // Methods
    /**
     * Sets up the popup.
     */
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(
            new WarningModel(this, _title, _message, _iconPath, _listener),
            WarningView.class,
            WarningController.class
        );
    }
}
