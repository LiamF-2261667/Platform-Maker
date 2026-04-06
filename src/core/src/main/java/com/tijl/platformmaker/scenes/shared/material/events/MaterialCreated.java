package com.tijl.platformmaker.scenes.shared.material.events;

import com.tijl.platformmaker.eventsystem.Event;
import com.tijl.platformmaker.scenes.shared.material.Material;

public class MaterialCreated extends Event {
    // Attributes
    private final Material _material;

    // Constructors
    public MaterialCreated(Material material) {
        _material = material;
    }

    // Methods
    public Material getMaterial() {
        return _material;
    }
}
