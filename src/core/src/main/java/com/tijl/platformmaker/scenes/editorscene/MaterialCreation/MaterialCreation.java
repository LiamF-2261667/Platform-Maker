package com.tijl.platformmaker.scenes.editorscene.MaterialCreation;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Timer;
import com.tijl.platformmaker.eventsystem.Event;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.MaterialsEditType;
import com.tijl.platformmaker.scenes.shared.material.OnTextureUpload;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.BackgroundBehaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.GhostBehaviour;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialDeleted;
import com.tijl.platformmaker.scenes.shared.material.MaterialIDGenerator;
import com.tijl.platformmaker.scenes.shared.material.Materials;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialCreated;
import com.tijl.platformmaker.scenes.shared.material.TextureDatabase;
import com.tijl.platformmaker.scenes.shared.material.TextureUploader;
import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.DeadlyBehaviour;
import com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours.NeutralBehaviour;
import com.tijl.platformmaker.scenes.shared.material.events.MaterialsEdited;
import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaterialCreation extends PopupModel {
    // Attributes
    private Material _newMaterial = null;
    private Texture _newTexture = null;
    private boolean _textureChanged = false;
    private String _temporaryTexturePath = "";
    private Behaviour _newBehaviour = new NeutralBehaviour();
    private final List<Behaviour> _possibleBehaviours = new ArrayList<>(Arrays.asList(
        new NeutralBehaviour(),
        new DeadlyBehaviour(),
        new BackgroundBehaviour(),
        new GhostBehaviour()
    ));

    private final OnTextureUpload _textureUploadCallback = new OnTextureUpload() {
        private FileHandle uploadTemporaryTexture(Texture texture) {
            FileHandle file = Gdx.files.local( "temporary/texture_" + _newMaterial.getId() + ".png");
            if (!texture.getTextureData().isPrepared())
                texture.getTextureData().prepare();
            PixmapIO.writePNG(file, texture.getTextureData().consumePixmap());

            return file;
        }

        @Override
        public boolean success(Texture texture) {
            FileHandle file = uploadTemporaryTexture(texture);
            _temporaryTexturePath = file.path();
            _newTexture = new Texture(Gdx.files.local(file.path()));

            Timer.schedule(new Timer.Task(){
                @Override
                public void run() {
                    changed("texture");
                }
            }, 0.1f);

            return true;
        }
    };

    // Constructors
    public MaterialCreation(Popup<?, ?, ?> popup) {
        super(popup);
        createEmptyMaterial();
    }

    public MaterialCreation(Popup<?, ?, ?> popup, Material material) {
        super(popup);
        createMaterial(material);
    }

    // Methods
    private void createEmptyMaterial() {
        _newMaterial = new Material(MaterialIDGenerator.generateID());
        _newMaterial.setCustom(true);
    }

    private void createMaterial(Material material) {
        _newMaterial = material;
        _newMaterial.setCustom(true);
        _newBehaviour = BehaviourDatabase.getBehaviour(material);
        _newTexture = TextureDatabase.getTexture(material);
    }

    public boolean canDelete() { return _newMaterial.getId() >= Materials.values().length; }
    public boolean canConfirm() { return _newTexture != null && _newBehaviour != null; }

    public void selectDefaultTexture(Texture texture) {
        _newTexture = texture;
        changed("default");
    }

    public void startTextureUpload() {
        TextureUploader textureUploader = new TextureUploader();
        textureUploader.onTextureUpload(_textureUploadCallback);
    }

    /**
     * Get the new material
     * @param behaviour the behaviour to toggle
     */
    public void toggleBehaviour(Behaviour behaviour) {
        _newBehaviour = behaviour;
        changed();
    }

    public List<Behaviour> getPossibleBehaviours() { return _possibleBehaviours; }
    public Texture getNewTexture() { return _newTexture; }
    public String getTexturePath() { return _temporaryTexturePath; }

    public Behaviour getCurrentBehaviour() { return _newBehaviour; }

    /**
     * Start the creation of a new material
     * Close the popup if it is already open
     */
    public void cancelCreation() {
        _newMaterial = null;
        _newTexture = null;
        _possibleBehaviours.clear();
        cleanTemporaryTexture();
        closePopup();
    }

    /**
     * Finish the deletion of the material
     * Close the popup
     */
    public void finishDeletion() {
        Event event = new MaterialDeleted(_newMaterial);
        event.fire();

        TextureDatabase.removeTexture(_newMaterial);
        BehaviourDatabase.removeBehaviour(_newMaterial);
        MaterialIDGenerator.freeID(_newMaterial.getId());

        FileHandle file = Gdx.files.local(TextureUploader.getCurrentWorkingDirectory() + "texture_" + _newMaterial.getId() + ".png");
        file.delete();

        closePopup();
    }

    /**
     * Finish the modification of the material
     * Close the popup
     */
    public void finishModification() {
        if (_textureChanged) {
            FileHandle file = Gdx.files.local(TextureUploader.getCurrentWorkingDirectory() + "texture_" + _newMaterial.getId() + ".png");
            if (!_newTexture.getTextureData().isPrepared())
                _newTexture.getTextureData().prepare();
            PixmapIO.writePNG(file, _newTexture.getTextureData().consumePixmap());

            TextureDatabase.loadTexture(_newMaterial);
        }

        BehaviourDatabase.setBehaviour(_newMaterial, _newBehaviour);

        Event event = new MaterialsEdited(_newMaterial, MaterialsEditType.CHANGED);
        event.fire();

        cleanTemporaryTexture();
        closePopup();
    }

    /**
     * Finish the creation of the material
     * Close the popup
     */
    public void finishCreation() {
        // Copy texture to working directory
        FileHandle file = Gdx.files.local(TextureUploader.getCurrentWorkingDirectory() + "texture_" + _newMaterial.getId() + ".png");
        if (!_newTexture.getTextureData().isPrepared())
            _newTexture.getTextureData().prepare();
        PixmapIO.writePNG(file, _newTexture.getTextureData().consumePixmap());

        TextureDatabase.loadTexture(_newMaterial);

        BehaviourDatabase.setBehaviour(_newMaterial, _newBehaviour);

        Event event = new MaterialCreated(_newMaterial);
        event.fire();

        cleanTemporaryTexture();
        closePopup();
    }

    private void cleanTemporaryTexture() {
        if (_temporaryTexturePath != null) {
            FileHandle file = Gdx.files.local(_temporaryTexturePath);
            if (file.exists())
                file.delete();
        }
    }
}
