package com.tijl.platformmaker.scenes.editorscene.materialselector;

import com.tijl.platformmaker.eventsystem.Event;
import com.tijl.platformmaker.scenes.shared.material.Material;

public class MaterialSelectionEvent extends Event {
    // Attributes
    private final Material _material;

    // Constructors
    public MaterialSelectionEvent(Material material) {
        _material = material;
    }

    // Methods
    public Material getMaterial() {
        return _material;
    }
}
