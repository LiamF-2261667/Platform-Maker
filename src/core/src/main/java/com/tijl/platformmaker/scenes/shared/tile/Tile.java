package com.tijl.platformmaker.scenes.shared.tile;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.dataobjects.Position;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
* A tile that can be placed in a level.
*/
public class Tile {
    // Attributes
    public static final int SIZE = 64;  // size of 1 square tile
    private Position _position;
    private Material _material;
    private final Set<Direction> _directions = new HashSet<>();

    // Constructors

    /**
     * The tile constructor.
     * @param position the position of the tile.
     * @param material the material of the tile.
     */
    public Tile(Position position, Material material) {
        _position = position;
        _material = material;
    }

    // Methods
    public Position getPosition() { return _position; }

    public void setPosition(Position position) { _position = position; }

    public Material getMaterial() { return _material; }

    public void setMaterial(Material material) { _material = material; }

    /**
     * Get the hitbox of the tile.
     * Given in pixel-space
     * @return the hitbox of the tile
     */
    public Rectangle getHitBox() {
        return new Rectangle(
            _position.x * Tile.SIZE,
            _position.y * Tile.SIZE,
            Tile.SIZE,
            Tile.SIZE
        );
    }

    /**
     * Checks if the tile is a neighbor of a given position.
     * @param position the position of which the tile should be a neighbor.
     * @return true is this tile is a neighbor of a given position.
     */
    public boolean isNextTo(Position position) {
        return (((_position.x == position.x + 1 || _position.x == position.x - 1) && _position.y == position.y)
            || (_position.x == position.x && (_position.y == position.y + 1 || _position.y == position.y - 1)));
    }

    public static class TileSerializer implements Json.Serializer<Tile>{
        @Override
        public void write(Json json, Tile object, Class knownType) {
            json.writeObjectStart();

            json.writeValue("_position", object._position);

            json.setSerializer(Material.class, new Material.MaterialSerializer());
            json.writeValue("_material", object._material);

            json.writeObjectEnd();
        }

        @Override
        public Tile read(Json json, JsonValue jsonData, Class type) {
            json.setSerializer(Position.class, new Position.PositionSerializer());
            Position position = json.readValue(Position.class, jsonData.get("_position"));

            json.setSerializer(Material.class, new Material.MaterialSerializer());
            Material material = json.readValue(Material.class, jsonData.get("_material"));

            return new Tile(position, material);
        }
    }

    public Set<Direction> getConnections() { return _directions; }
    public void setConnections(Direction direction) { _directions.add(direction); }
    public void removeConnections(Direction direction) { _directions.remove(direction); }
}
