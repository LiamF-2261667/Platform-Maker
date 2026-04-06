package com.tijl.platformmaker.ui.popupsystem.ErrorPopup;

import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

/**
 * Class Description
 */
public class ErrorModel extends PopupModel {

    // Attributes
    private String _title;
    private String _message;
    private String _iconPath;

    // Constructors
    /**
     * Creates a new popup model.
     *
     * @param popup The popup that this model belongs to.
     * @param title The title of the popup.
     * @param message The message of the popup.
     * @param iconPath The path to the icon of the popup.
     */
    public ErrorModel(Popup<?, ?, ?> popup, String title, String message, String iconPath) {
        super(popup);

        _title = title;
        _message = message;
        _iconPath = iconPath;
    }

    // Methods
    /**
     * Closes the popup.
     */
    public void ok() {
        closePopup();
    }

    public String getTitle() { return _title; }
    public String getMessage() { return _message; }
    public String getIconPath() { return _iconPath; }
}
