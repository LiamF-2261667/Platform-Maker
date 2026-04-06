package com.tijl.platformmaker.designpatterns;

/**
 * Abstract class for a controller in the MVC pattern
 * @param <M> The model class to use | set null if no model is used
 * @param <V> The view class to use | set null if no view is used
 */
public abstract class Controller<M extends Model, V extends View> {

    // Attributes
    /**
     * The model this controller is connected to
     */
    protected M _model;
    /**
     * The view this controller is connected to
     */
    protected V _view;

    // Constructors

    // Methods
    public void setModel(M model) { _model = model; }
    public void setView(V view) { _view = view; }
}
