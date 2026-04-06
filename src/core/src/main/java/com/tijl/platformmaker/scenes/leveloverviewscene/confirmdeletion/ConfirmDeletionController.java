package com.tijl.platformmaker.scenes.leveloverviewscene.confirmdeletion;

import com.tijl.platformmaker.designpatterns.Controller;

/**
 * Class Description
 */
public class ConfirmDeletionController extends Controller<ConfirmDeletion, ConfirmDeletionView> {

    // Attributes

    // Constructors

    // Methods
    public void delete() {
        _model.delete();
    }

    public void cancel() {
        _model.cancel();
    }
}
