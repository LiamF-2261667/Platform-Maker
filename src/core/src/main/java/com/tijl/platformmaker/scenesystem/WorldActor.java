package com.tijl.platformmaker.scenesystem;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.designpatterns.View;

import java.util.ArrayList;

/**
 * Abstract class for actors specifically used in the WorldView
 * Despite the name, this class does not extend Actor. It represents the objects in the world.
 * @param <M> The model class to use | set null if no model is used
 * @param <C> The controller class to use | set null if no view is used
 */
public abstract class WorldActor<M extends Model, C extends Controller<?, ?>> implements View<M, C> {

    // Attributes
    protected M _model = null;
    protected C _controller = null;

    // Constructors

    // Methods
    public void setModel(M model) {
        if (_model != null) {
            _model.deleteObserver(this);
        }

        _model = model;
        _model.addObserver(this);
    }
    public void setController(C controller) {
        _controller = controller;
    }

    /**
     * Draws this object
     * @param batch contains the texture of this object
     */
    public abstract void draw(SpriteBatch batch);
}
