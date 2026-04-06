package com.tijl.platformmaker.scenes.leveloverviewscene.confirmdeletion;

import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreview;
import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

/**
 * Represents the model of the confirm deletion popup.
 */
public class ConfirmDeletion extends PopupModel {

    // Attributes
    private LevelPreview _levelPreview;

    // Constructors
    /**
     * Creates a new popup model.
     * @param popup The popup that this model belongs to.
     * @param levelPreview The level preview that this popup is for.
     */
    public ConfirmDeletion(Popup<?, ?, ?> popup, LevelPreview levelPreview) {
        super(popup);
        _levelPreview = levelPreview;
    }

    // Methods
    public LevelPreview getLevelPreview() {
        return _levelPreview;
    }

    /**
     * Deletes the level.
     */
    public void delete() {
        _levelPreview.deleteLevel();
        closePopup();
    }

    /**
     * Cancels the deletion.
     */
    public void cancel() {
        closePopup();
    }
}
