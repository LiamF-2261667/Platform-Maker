package com.tijl.platformmaker.designpatterns;

/**
 * A data structure that holds a model, view and controller.
 */
public class MVC<M extends Model, V extends View<?, ?>, C extends Controller<?, ?>> {

    // Attributes
    private M _model;
    private V _view;
    private C _controller;

    // Constructors

    // Methods
    public void setModel(M model) { _model = model; }
    public void setView(V view) { _view = view; }
    public void setController(C controller) { _controller = controller; }

    public M getModel() { return _model; }
    public V getView() { return _view; }
    public C getController() { return _controller; }
}
