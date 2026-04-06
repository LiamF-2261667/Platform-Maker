package com.tijl.platformmaker.scenes.editorscene.undosystem;

import com.tijl.platformmaker.designpatterns.Controller;

public class UndoController extends Controller<UndoManager, UndoView> {

    // Attributes

    // Constructors

    // Methods
    public void undo() {
        _model.undo();
    }
}
