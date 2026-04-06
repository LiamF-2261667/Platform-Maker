package com.tijl.platformmaker.scenes.leveloverviewscene.confirmdeletion;

import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreview;
import com.tijl.platformmaker.ui.popupsystem.Popup;

/**
 * Class Description
 */
public class ConfirmDeletionPopup extends Popup<ConfirmDeletion, ConfirmDeletionView, ConfirmDeletionController> {

    // Attributes
    private LevelPreview _preview;

    // Constructors
    public ConfirmDeletionPopup(LevelPreview preview) {
        super(false);
        _preview = preview;
        setup();
    }

    // Methods
    /**
     * Sets up the popup.
     */
    @Override
    protected void setup() {
        _mvc = MVCFactory.createMVC(
            new ConfirmDeletion(this, _preview),
            ConfirmDeletionView.class,
            ConfirmDeletionController.class
        );
    }
}
