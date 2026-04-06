package com.tijl.platformmaker.scenes.editorscene.materialselector;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.MaterialsEditType;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialCreated;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialsEdited;

import java.util.ArrayList;
import java.util.List;

/**
 * Select materials to display in the editor
 */
public class MaterialSelector extends Model implements EventHandler {
    // Attributes
    private Material _material;
    private final List<Material> _recentMaterials;

    // Constructors

    /**
     * Constructor
     * @param materials list of all materials used in the level
     */
    public MaterialSelector(ArrayList<Material> materials){
        _recentMaterials = materials;
        EventManager.getInstance().registerEvent(this, MaterialsEdited.class);

        if (_recentMaterials.isEmpty())
            return;

        _material = _recentMaterials.get(0);
        selectMaterial(_material);
    }

    // Methods
    public Material getSelectedMaterial(){ return _material; }
    public List<Material> getRecentMaterials(){ return _recentMaterials; }

    /**
     * Select a certain material as the current one.
     * @param material A material
     * @pre material exists
     * @post material is the selected material.
     * @post selected material gets put in the back of the recent materials list
     */
    public void selectMaterial(Material material){
        _recentMaterials.remove(material);
        _recentMaterials.add(0, material);
        _material = material;

        changed();
        EventManager.getInstance().fireEvent(new MaterialSelectionEvent(material));
    }

    @Override
    public void handle(Object event) {
        if (event instanceof MaterialsEdited) {
            MaterialsEdited materialsEdited = (MaterialsEdited) event;
            Material material = materialsEdited.getMaterial();
            MaterialsEditType materialsEditType = materialsEdited.getMaterialEditedType();

            if (materialsEditType == MaterialsEditType.DELETED) {
                if (_material == material)
                    _material = _recentMaterials.get(0);
            }
            else
                _material = material;
            EventManager.getInstance().fireEvent(new MaterialSelectionEvent(material));
        }
        changed();
    }
}
