package com.tijl.platformmaker.designpatterns;

import java.util.Observer;

/**
 * An interface that marks the class as a View in the MVC pattern
 * @param <M> The model class to use | set null if no model is used
 * @param <C> The controller class to use | set null if no controller is used
 */
public interface View<M extends Model, C extends Controller<?, ?>> extends Observer {

    // Methods
    public void setModel(M model);
    public void setController(C controller);

    /**
     * Sets up the view
     */
    public void setup();
}
