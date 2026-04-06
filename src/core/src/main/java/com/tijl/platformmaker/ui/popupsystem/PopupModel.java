package com.tijl.platformmaker.ui.popupsystem;

import com.tijl.platformmaker.designpatterns.Model;

/**
 * Class Description
 */
public class PopupModel extends Model {

    // Attributes
    private Popup<?, ?, ?> _popup;

    // Constructors
    /**
     * Creates a new popup model.
     * @param popup The popup that this model belongs to.
     */
    public PopupModel(Popup<?, ?, ?> popup) {
        _popup = popup;
    }

    // Methods
    /**
     * Closes the popup.
     */
    protected void closePopup() {
        _popup.close();
    }

}
