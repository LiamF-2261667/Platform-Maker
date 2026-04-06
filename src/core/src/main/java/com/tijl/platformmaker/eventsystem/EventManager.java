package com.tijl.platformmaker.eventsystem;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EventListener;
import java.util.EventObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EventManager {
    // Attributes
    private static EventManager _instance = null;
    private HashMap<Type, ArrayList<EventHandler>> _listeners = new HashMap<Type, ArrayList<EventHandler>>();
    private boolean _isFiringEvent = false;
    private HashMap<Type, ArrayList<EventHandler>> _listenersToRemove = new HashMap<Type, ArrayList<EventHandler>>();

    // Constructors

    // Methods
    public static EventManager getInstance() {
        if (_instance == null) {
            _instance = new EventManager();
        }
        return _instance;
    }

    public void registerEvent(EventHandler listener, Type eventType) {
        if (!_listeners.containsKey(eventType)) {
            _listeners.put(eventType, new ArrayList<>());
        }
        _listeners.get(eventType).add(listener);
    }

    public void unregisterEvent(EventHandler listener, Type eventType) {
        if (_isFiringEvent) {
            if (!_listenersToRemove.containsKey(eventType)) {
                _listenersToRemove.put(eventType, new ArrayList<>());
            }
            _listenersToRemove.get(eventType).add(listener);
        }

        else {
            if (_listeners.containsKey(eventType)) {
                _listeners.get(eventType).remove(listener);
            }
        }
    }

    public void unregisterAll(EventHandler listener) {
        if (_isFiringEvent) {
            for (Map.Entry<Type, ArrayList<EventHandler>> entry : _listeners.entrySet())
                for (EventHandler eventListener : entry.getValue())
                    if (eventListener == listener)
                        unregisterEvent(eventListener, entry.getKey());
        }

        else {
            for (Map.Entry<Type, ArrayList<EventHandler>> entry : _listeners.entrySet())
                entry.getValue().remove(listener);
        }
    }

    public void fireEvent(Event event) {
        _isFiringEvent = true;

        if (_listeners.containsKey(event.getClass())) {
            for (EventHandler listener : _listeners.get(event.getClass())) {
                listener.handle(event);
            }
        }

        _isFiringEvent = false;

        for (Map.Entry<Type, ArrayList<EventHandler>> entry : _listenersToRemove.entrySet())
            for (EventHandler eventListener : entry.getValue())
                unregisterEvent(eventListener, entry.getKey());
    }
}
