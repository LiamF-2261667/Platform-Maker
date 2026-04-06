package com.tijl.platformmaker.scenes.editorscene.editor;

import com.tijl.platformmaker.designpatterns.Model;

/**
 * The canvas holding an editor grid
 */
public class CanvasModel extends Model {

    // Attributes
    private Editor _editor;
    private boolean _visible;
    // Constructors
    public CanvasModel(Editor editor){
        _editor = editor;
        _visible = true;
    }

    // Methods
    public void setVisible(boolean visible){ _visible = visible; }
    public boolean isVisible(){ return _visible; }
}
