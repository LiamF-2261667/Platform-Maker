package com.tijl.platformmaker.scenes.gamescene.winScreen;

import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

/**
 * Class Description
 */
public class WinModel extends PopupModel {

    // Attributes
    private Level _level;

    // Constructors
    /**
     * Creates a new WinModel.
     * @param popup The popup that this model belongs to.
     * @param level The level that was won.
     */
    public WinModel(Popup<?, ?, ?> popup, Level level) {
        super(popup);

        _level = level;
    }

    // Methods
    public void returnToOverview() {
        _level.quit(true);
        closePopup();
    }

    public void playAgain() {
        _level.restart();
        closePopup();
    }
}
