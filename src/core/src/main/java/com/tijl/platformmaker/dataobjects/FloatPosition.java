package com.tijl.platformmaker.dataobjects;

/**
 * Class Description
 */
public class FloatPosition {

    // Attributes
    public float x;
    public float y;

    // Constructors
    public FloatPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public FloatPosition(Position position) {
        this.x = position.x;
        this.y = position.y;
    }

    public FloatPosition() {
        this(0, 0);
    }

    // Methods
    public float distance(FloatPosition position) {
        return (float) Math.sqrt(Math.pow(this.x - position.x, 2) + Math.pow(this.y - position.y, 2));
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
}
