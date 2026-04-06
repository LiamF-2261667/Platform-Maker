package com.tijl.platformmaker.eventsystem;

public abstract class Event {

    // Attributes

    // Constructors

    // Methods
    public void fire() {
        EventManager.getInstance().fireEvent(this);
    }
}
