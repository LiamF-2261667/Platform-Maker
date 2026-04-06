package com.tijl.platformmaker.dataobjects;

public class Line {

    private FloatPosition _start;
    private FloatPosition _end;

    public Line(FloatPosition start, FloatPosition end) {
        _start = start;
        _end = end;
    }

    public Line(Position start, Position end) {
        _start = new FloatPosition(start.x, start.y);
        _end = new FloatPosition(end.x, end.y);
    }

    public FloatPosition getStart() {
        return _start;
    }

    public FloatPosition getEnd() {
        return _end;
    }

    public float getLength() {
        return (float) Math.sqrt(Math.pow(_end.x - _start.x, 2) + Math.pow(_end.y - _start.y, 2));
    }

    public float getAngle() {
        return (float) Math.atan2(_end.y - _start.y, _end.x - _start.x);
    }

    public FloatPosition getPointAt(float t) {
        return new FloatPosition(
            _start.x + (float) Math.cos(getAngle()) * t,
            _start.y + (float) Math.sin(getAngle()) * t
        );
    }

    public FloatPosition getIntersection(Line other) {
        float x1 = _start.x;
        float y1 = _start.y;
        float x2 = _end.x;
        float y2 = _end.y;
        float x3 = other._start.x;
        float y3 = other._start.y;
        float x4 = other._end.x;
        float y4 = other._end.y;

        float denominator = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        if (denominator == 0)
            return null;

        float t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denominator;
        float u = -((x1 - x2) * (y1 - y3) - (y1 - y2) * (x1 - x3)) / denominator;

        if (t >= 0 && t <= 1 && u >= 0 && u <= 1)
            return new FloatPosition(x1 + t * (x2 - x1), y1 + t * (y2 - y1));

        return null;
    }
}
