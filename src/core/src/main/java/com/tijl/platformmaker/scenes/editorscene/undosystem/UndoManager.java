package com.tijl.platformmaker.scenes.editorscene.undosystem;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.editorscene.editor.Editor;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;

/**
 * Manages the undoes
 */
public class UndoManager extends Model {

    // Attributes
    private Editor _editor;

    // Constructors
    public UndoManager(Editor editor) {
        _editor = editor;
    }

    // Methods
    public void undo() {
        _editor.undoLatestAction();
    }

    public void update() {
        if (Controls.isPressed(ControlAction.UNDO, true))
            undo();
    }
}
