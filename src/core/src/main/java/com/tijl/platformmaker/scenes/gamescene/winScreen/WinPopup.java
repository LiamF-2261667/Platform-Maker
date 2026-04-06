package com.tijl.platformmaker.scenes.gamescene.winScreen;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.ui.popupsystem.Popup;

/**
 * Class Description
 */
public class WinPopup extends Popup<WinModel, WinView, WinController> {

    // Attributes
    private Level _level;

    // Constructors
    /**
     * Creates a new WinPopup.
     * @param level The level that was won.
     */
    public WinPopup(Level level) {
        super(false);
        _level = level;
        setup();
    }

    // Methods
    /**
     * Sets up the popup.
     */
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(
            new WinModel(this, _level),
            WinView.class,
            WinController.class
        );
    }
}
