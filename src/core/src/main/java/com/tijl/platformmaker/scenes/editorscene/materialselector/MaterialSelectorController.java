package com.tijl.platformmaker.scenes.editorscene.materialselector;

import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.scenes.editorscene.MaterialCreation.MaterialCreationPopup;
import com.tijl.platformmaker.scenes.shared.material.Material;

/**
 * The controller to select materials in the editor
 */
public class MaterialSelectorController extends Controller<MaterialSelector, MaterialSelectorView> {
    // Attributes

    // Constructors

    // Methods
    /**
     * Event that triggers when a material is clicked on
     * @param material A material
     * @pre material exists
     * @post the material click event is handled
     */
    public void onMaterialClick(Material material){
        _model.selectMaterial(material);
    }

    /**
     * Event that triggers when the add button is clicked
     */
    public void onAddClick() {
        MaterialCreationPopup materialCreationPopup = new MaterialCreationPopup();
        materialCreationPopup.open();
    }
}
