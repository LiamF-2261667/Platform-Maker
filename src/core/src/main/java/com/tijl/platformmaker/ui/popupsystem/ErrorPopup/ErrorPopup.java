package com.tijl.platformmaker.ui.popupsystem.ErrorPopup;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.ui.popupsystem.Popup;

/**
 * Class Description
 */
public class ErrorPopup extends Popup<ErrorModel, ErrorView, ErrorController> {

    // Attributes
    private String _title;
    private String _message;
    private String _iconPath = null;

    // Constructors
    /**
     * Creates a new ErrorPopup.
     * @param title The title of the popup
     * @param message The message of the popup
     */
    public ErrorPopup(String title, String message) {
        super(false);
        _title = title;
        _message = message;
        setup();
    }

    /**
     * Creates a new ErrorPopup.
     * @param title The title of the popup
     * @param message The message of the popup
     * @param iconPath The path to the icon of the popup
     */
    public ErrorPopup(String title, String message, String iconPath) {
        super(false);
        _title = title;
        _message = message;
        _iconPath = iconPath;
        setup();
    }

    // Methods
    /**
     * Sets up the popup.
     */
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(
            new ErrorModel(this, _title, _message, _iconPath),
            ErrorView.class,
            ErrorController.class
        );
    }
}
