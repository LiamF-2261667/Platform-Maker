package com.tijl.platformmaker.dataobjects;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.tijl.platformmaker.scenes.shared.material.Material;

public class Position {

    public int x;
    public int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public Position(Position position) {
        this.x = position.x;
        this.y = position.y;
    }
    public Position(FloatPosition position) {
        this.x = (int) position.x;
        this.y = (int) position.y;
    }
    public Position() {
        this(0, 0);
    }

    public boolean equals(Position position) {
        return this.x == position.x && this.y == position.y;
    }

    public void set(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + " " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Position) {
            Position position = (Position) obj;
            return this.x == position.x && this.y == position.y;
        }
        return false;
    }

    /**
     * Adds two positions together
     * @param p1 the first position
     * @param p2 the second position, to be added to the first
     * @return the sum of the two positions
     */
    public static Position add(Position p1, Position p2) {
        return new Position(p1.x + p2.x, p1.y + p2.y);
    }

    /**
     * Subtracts two positions from each other
     * @param p1 the first position
     * @param p2 the second position, to be subtracted from the first
     * @return the difference of the two positions
     */
    public static Position minus(Position p1, Position p2) {
        return Position.add(p1, new Position(-p2.x, -p2.y));
    }

    public static class PositionSerializer implements Json.Serializer<Position>{
        @Override
        public void write(Json json, Position object, Class knownType) {
            json.writeObjectStart();

            json.writeValue("x", object.x);
            json.writeValue("y", object.y);

            json.writeObjectEnd();
        }

        @Override
        public Position read(Json json, JsonValue jsonData, Class type) {
            int x = 0;
            int y = 0;

            try { x = jsonData.getInt("x"); } catch (IllegalArgumentException ignored) { }
            try { y = jsonData.getInt("y"); } catch (IllegalArgumentException ignored) { }

            return new Position(x, y);
        }
    }
}
