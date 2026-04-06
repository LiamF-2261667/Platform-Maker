package com.tijl.platformmaker.scenes.shared.material;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;

/**
 * The kind of material a tile can be made of
 */
public class Material {

    // Attributes
    private final int _id;
    private boolean _isCustom = false;

    // Constructors
    /**
     * The constructor for Material
     * @param materialType the type of material defined by the Materials enum
     */
    public Material(Materials materialType) {
        _id = materialType.ordinal();
    }

    /**
     * The constructor for Material
     * @param id the material id.
     */
    public Material(int id){
        _id = id;
    }

    // Methods
    public int getId() { return _id; }
    public boolean isCustom() { return _isCustom; }
    public boolean setCustom(boolean custom) { return _isCustom = custom; }

    /**
     * Check if this material is the same as another material
     * @param material the material to compare with
     * @return true if the materials are the same, false otherwise
     */
    public boolean equals(Material material){
        return _id == material.getId();
    }

    /**
     * Check if this material is the same as another material
     * @param material the material to compare with
     * @return true if the materials are the same, false otherwise
     */
    public boolean equals(Materials material){
        return _id == material.ordinal();
    }

    public static class MaterialSerializer implements Json.Serializer<Material> {
        @Override
        public void write(Json json, Material object, Class knownType) {
            json.writeObjectStart();

            json.writeValue("_id", object._id);
            json.writeValue("_isCustom", object._isCustom);

            json.writeObjectEnd();
        }

        @Override
        public Material read(Json json, JsonValue jsonData, Class type) {
            Material mat = new Material(jsonData.get("_id").asInt());
            mat.setCustom(jsonData.get("_isCustom").asBoolean());
            return mat;
        }
    }
}
