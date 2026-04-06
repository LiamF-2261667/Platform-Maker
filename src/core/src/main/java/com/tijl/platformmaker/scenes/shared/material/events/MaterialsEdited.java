package com.tijl.platformmaker.scenes.shared.material.events;

import com.tijl.platformmaker.eventsystem.Event;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.MaterialsEditType;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;


public class MaterialsEdited extends Event {
    // Attributes
    private final Material _material;
    private final MaterialsEditType _materialEditedType;

    // Constructors
    public MaterialsEdited(Material material, MaterialsEditType materialEditedType) {
        super();
        _material = material;
        _materialEditedType = materialEditedType;
    }

    // Methods
    public Material getMaterial() { return _material; }
    public MaterialsEditType getMaterialEditedType() { return _materialEditedType; }
}
