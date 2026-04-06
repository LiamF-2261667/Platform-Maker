package com.tijl.platformmaker.designpatterns;

import java.util.Observable;

/**
 * Abstract class for a model in the MVC pattern
 */
public abstract class Model extends Observable {

    // Attributes

    // Constructors

    // Methods
    /**
     * Mark that this model has changed
     * @post The views connected to this model are notified
     */
    protected void changed() {
        setChanged();
        notifyObservers();
    }

    /**
     * Mark that this model has changed
     * @param arg What has changed
     * @post The views connected to this model are notified
     */
    protected void changed(Object arg) {
        setChanged();
        notifyObservers(arg);
    }
}
