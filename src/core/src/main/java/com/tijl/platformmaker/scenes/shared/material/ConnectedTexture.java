package com.tijl.platformmaker.scenes.shared.material;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.tijl.platformmaker.scenes.shared.tile.Direction;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConnectedTexture {
    // Attributes
    private final HashMap<Set<Direction>, Texture> _connectedTextures;
    private Texture _defaultTexture;
    private final String _texturePath = "tex";
    private final String _customTexturePath;

    // Constructors
    public ConnectedTexture(Material material) {
        _connectedTextures = new HashMap<>();
        _customTexturePath = TextureUploader.getCurrentWorkingDirectory();
        loadMaterial(material);
    }

    // Methods

    /**
     * Load the material textures
     * @param material Material to load textures for
     */
    private void loadMaterial(Material material) {
        if (material.isCustom())
            loadCustomMaterial(material);
        else
            loadDefaultMaterial(material);
    }

    /**
     * Load the custom material textures
     * @param material Material to load textures for
     */
    private void loadCustomMaterial(Material material) {
        FileHandle file = Gdx.files.local(_customTexturePath + "texture_" + material.getId() + ".png");
        _defaultTexture = new Texture(file);
    }

    /**
     * Load the default material textures
     * @param material Material to load textures for
     */
    private void loadDefaultMaterial(Material material) {
        _defaultTexture = new Texture(_texturePath + "/material_" + material.getId() + ".png");
        List<FileHandle> files = findFiles(material);
        for (FileHandle file : files) {
            Set<Direction> directions = new HashSet<>();
            String type = file.name().split("_")[2];
            if (type.contains("t")) directions.add(Direction.UP);
            if (type.contains("r")) directions.add(Direction.RIGHT);
            if (type.contains("b")) directions.add(Direction.DOWN);
            if (type.contains("l")) directions.add(Direction.LEFT);
            _connectedTextures.put(directions, new Texture(file.path()));
        }
    }

    /**
     * Find all files for a material
     * @param material Material to find files for
     * @return List of files
     */
    private List<FileHandle> findFiles(Material material) {
        FileHandle names = Gdx.files.internal(_texturePath + "/filenames.txt");
        List<FileHandle> files = new ArrayList<>();

        for(String line : names.readString().replace("\r", "").split("\n")) {
            if (line.startsWith("material_" + material.getId() + "_")) {
                files.add(Gdx.files.internal(_texturePath + "/" + line));
            }
        }
        return files;
    }

    public Texture getTexture() { return _defaultTexture; }

    /**
     * Get the texture for a set of directions
     * @param directions Set of directions
     * @return Texture for the given directions | the default texture if there are no matching
     *  connected textures for the given directions
     */
    public Texture getTexture(Set<Direction> directions) {
        if (directions.isEmpty())
            return _defaultTexture;

        Texture texture = _connectedTextures.get(directions);
        if (texture == null)
            return choosePossibleTexture(directions);
        return texture;
    }

    /**
     * If there are no textures for certain directions, this method will try to find a texture
     * matching a subset of the given directions
     * @param directions Set of directions
     * @return Texture for the given directions | the default texture if there are no matching
     */
    private Texture choosePossibleTexture(Set<Direction> directions) {
        Set<Direction> directionCombinations = new HashSet<>();

        // Check if there is a texture for the given cardinal directions
        for (Direction direction : Direction.values()) {
            if (!directions.contains(direction))
                continue;

            directionCombinations.add(direction);
            Texture texture = _connectedTextures.get(directionCombinations);
            if (texture != null)
                return texture;
            directionCombinations.remove(direction);
        }
        return _defaultTexture;
    }
}

