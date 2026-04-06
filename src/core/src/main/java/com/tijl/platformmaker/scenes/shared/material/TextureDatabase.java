package com.tijl.platformmaker.scenes.shared.material;

import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.scenes.shared.tile.Direction;

import java.util.HashMap;
import java.util.Set;

/**
 *
 */
public class TextureDatabase {
    // Attributes
    private static final HashMap<Integer, ConnectedTexture> _textures = new HashMap<>();
    private static boolean _loadingTextures = false;

    // Constructors

    // Methods
    /**
     * Resets the texture database.
     */
    public static void reset() { _textures.clear(); }

    /**
     * Loads all the textures of a material
     * @param material the material of which the textures should be loaded.
     * @pre material is unique
     */
    public static void loadTexture(Material material) {
        _loadingTextures = true;
        _textures.put(material.getId(), new ConnectedTexture(material));
        _loadingTextures = false;
    }

    /**
     * Get the default texture of a material.
     * @param material the material of which the texture should be returned.
     * @return the default texture of the material.
     * @pre material exists in database
     */
    public static Texture getTexture(Material material) {
        if (_textures.get(material.getId()) == null)
            while (_loadingTextures) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        return _textures.get(material.getId()).getTexture();
    }

    /**
     * Get the texture of a material with a given connections.
     * @param material the material of which the texture should be returned.
     * @param connections the connections of the tile.
     * @return the texture of the material with the given connections.
     * @pre material exists in database
     */
    public static Texture getTexture(Material material, Set<Direction> connections) {
        return _textures.get(material.getId()).getTexture(connections);
    }

    /**
     * Remove the texture of a material from the database.
     * @param material the material of which the texture should be removed.
     */
    public static void removeTexture(Material material) { _textures.remove(material.getId()); }
}
