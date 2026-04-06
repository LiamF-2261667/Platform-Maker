package com.tijl.platformmaker.scenes.editorscene.MaterialCreation;

import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;

public class MaterialCreationController extends Controller<MaterialCreation, MaterialCreationView> {
    // Attributes

    // Constructors

    // Methods
    public void onUpload() { _model.startTextureUpload(); }

    public void onDefaultSelect(Texture texture) { _model.selectDefaultTexture(texture);}

    public void onCancel() { _model.cancelCreation(); }

    public void onConfirm() { _model.finishCreation(); }

    public void onBehaviourChange(Behaviour behaviour) {_model.toggleBehaviour(behaviour);}
}
