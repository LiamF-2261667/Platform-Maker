package com.tijl.platformmaker.scenes.editorscene.zoombutton;

import com.tijl.platformmaker.designpatterns.Controller;

public class ZoomButtonsController extends Controller<ZoomButtons, ZoomButtonsView> {
    // Attributes

    // Constructors

    // Methods
    public void zoomIn() { _model.zoomIn(); }
    public void zoomOut() { _model.zoomOut(); }
}
