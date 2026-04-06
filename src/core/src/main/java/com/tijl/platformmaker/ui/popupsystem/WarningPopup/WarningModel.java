package com.tijl.platformmaker.ui.popupsystem.WarningPopup;

import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

/**
 * Class Description
 */
public class WarningModel extends PopupModel {

    // Attributes
    private String _title;
    private String _message;
    private String _iconPath;
    private WarningPopup.WarningPopupListener _listener;

    // Constructors
    /**
     * Creates a new popup model.
     *
     * @param popup The popup that this model belongs to.
     * @param title The title of the popup.
     * @param message The message of the popup.
     * @param iconPath The path to the icon of the popup.
     * @param listener The listener for the popup.
     */
    public WarningModel(Popup<?, ?, ?> popup, String title, String message, String iconPath, WarningPopup.WarningPopupListener listener) {
        super(popup);

        _title = title;
        _message = message;
        _iconPath = iconPath;
        _listener = listener;
    }

    // Methods
    /**
     * Closes the popup.
     */
    public void ok() {
        closePopup();
        if (_listener != null)
            _listener.onOk();
    }

    public String getTitle() { return _title; }
    public String getMessage() { return _message; }
    public String getIconPath() { return _iconPath; }
}
