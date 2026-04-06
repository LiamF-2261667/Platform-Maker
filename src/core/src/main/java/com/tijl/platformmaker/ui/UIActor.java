package com.tijl.platformmaker.ui;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.designpatterns.View;

/**
 * Abstract class for actors specifically used in the UserInterface
 * Can be used as a group of several actors
 * @param <M> The model class to use | set null if no model is used
 * @param <C> The controller class to use | set null if no view is used
 */
public abstract class UIActor<M extends Model, C extends Controller<?, ?>> extends Group implements View<M, C> {

    // Attributes
    protected M _model;
    protected C _controller;

    // Constructors

    // Methods
    public void setModel(M model) {
        if (_model != null)
            _model.deleteObserver(this);

        _model = model;
        _model.addObserver(this);
    }
    public void setController(C controller) { _controller = controller; }
}
