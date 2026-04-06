package com.tijl.platformmaker.scenes.shared.tile;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.material.Material;
import java.util.ArrayList;
import java.util.List;

/**
* A list of tiles made out of the same material.
*/
public class TileGroup extends Model {
    // Attributes
    private List<Tile> _tiles;
    private Material _material;
    private boolean _isSelected = false;
    private Tile _selectedTile = null;

    // Constructors
    /**
     * Constructor for TileGroup.
     * @param tile the first tile of this tile group.
     * @param material the material of all tiles in the tile group.
     */
    public TileGroup(Tile tile, Material material) {
        _tiles = new ArrayList<>(); // tiles are unique, so maybe something other than array list
        _tiles.add(tile);
        _material = material;
    }

    /**
     * Constructor for TileGroup.
     * @param tiles the tiles for said group.
     * @param material the material of all tiles in the tile group.
     */
    public TileGroup(List<Tile> tiles, Material material) {
        _tiles = tiles;
        _material = material;
    }

    public void update() { changed(); }

    // Methods
    public List<Tile> getTiles(){ return new ArrayList<>(_tiles); }
    public Material getMaterial() { return _material; }

    /**
     * Checks if tile is a part of this tile group
     *
     * @param tile A tile
     */
    public boolean hasTile(Tile tile) {
        return _tiles.contains(tile);
    }

    /**
     * Add a tile to this group
     *
     * @param tile A tile
     */
    public void addTile(Tile tile) {
        _tiles.add(tile);
        changed();
    }

    /**
     * Remove a tile from this group
     *
     * @param tile A tile
     */
    public void removeTile(Tile tile) {
        _tiles.remove(tile);
        changed();
    }

    /**
     * Finds all tiles that are accessible from a starting point.
     * @param current The current tile
     * @param passed A list of tiles that we've passed
     * @return A list of tiles featuring all Tiles it has been able to get to
     */
    public List<Tile> findPath(Tile current, List<Tile> passed) {
        passed.add(current);
        for (Tile neighborTile : _tiles) {
            if (neighborTile.isNextTo(current.getPosition()) && !passed.contains(neighborTile)) {
                passed = findPath(neighborTile, passed);
            }
        }
        return passed;
    }

    /**
     * Checks if this tile group is currently selected
     * @return True if this tile group is selected
     */
    public boolean isSelected(){
        return _isSelected;
    }

    /**
     * Select this tile group
     * @post This tile group is selected
     */
    public void select(){
        _isSelected = true;
        changed();
    }
    /**
     * Deselect this tile group
     * @post This tile group is not selected
     */
    public void deselect(){
        _isSelected = false;
        changed();
    }

    /**
     * Checks if tile is currently selected
     * @param tile A tile
     * @return True if the tile is selected
     */
    public boolean isTileSelected(Tile tile){
        return _selectedTile == tile;
    }

    /**
     * Checks if a tile is currently selected
     * @return True if a tile is selected
     */
    public boolean isTileSelected(){
        return !(_selectedTile == null);
    }

    /**
     * Select this tile
     * @param tile A tile
     * @post This tile is selected
     */
    public void select(Tile tile){
        _selectedTile = tile;
        changed();
    }
    /**
     * Deselect the selected tile
     * @param tile A tile
     * @post This tile is no longer selected
     */
    public void deselect(Tile tile){
        _selectedTile = null;
        changed();
    }

    public static class TileGroupSerializer implements Json.Serializer<TileGroup>{
        @Override
        public void write(Json json, TileGroup object, Class knownType) {
            json.writeObjectStart();

            json.setSerializer(Tile.class, new Tile.TileSerializer());
            json.writeValue("_tiles", object._tiles, ArrayList.class);

            json.setSerializer(Material.class, new Material.MaterialSerializer());
            json.writeValue("_material", object._material);

            json.writeObjectEnd();
        }

        @Override
        public TileGroup read(Json json, JsonValue jsonData, Class type) {
            json.setSerializer(Tile.class, new Tile.TileSerializer());
            ArrayList<Tile> tiles = json.readValue(ArrayList.class, Tile.class, jsonData.get("_tiles"));

            json.setSerializer(Material.class, new Material.MaterialSerializer());
            Material material = json.readValue(Material.class, jsonData.get("_material"));

            return new TileGroup(tiles, material);
        }
    }
}

