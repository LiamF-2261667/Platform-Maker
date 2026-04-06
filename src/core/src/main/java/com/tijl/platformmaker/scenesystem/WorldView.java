package com.tijl.platformmaker.scenesystem;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.ArrayList;

/**
 * The world view for a scene. Contains the data required to draw the objects in the world.
 * Objects in the world do not receive user input.
 * This view is thus static unless the world changes.
 */
public class WorldView {

    // Attributes
    private Viewport _viewport;
    private SpriteBatch _batch = new SpriteBatch();
    private ArrayList<WorldActor<?, ?>> _actors = new ArrayList<WorldActor<?, ?>>();

    // Constructors
    public WorldView(Viewport viewport) {
        _viewport = viewport;
    }

    // Methods
    public Viewport getViewport() { return _viewport; }

    /**
     * Add an object to the world view
     * @param actor the object
     */
    public void addActor(WorldActor<?, ?> actor) {
        _actors.add(actor);
    }

    /**
     * Remove an object from the world view
     * @param actor the object
     */
    public void removeActor(WorldActor<?, ?> actor) {
        _actors.remove(actor);
    }

    /**
     * Gets called every frame
     * Draws every object in the world
     */
    public void render() {
        openBatch();

        for (WorldActor<?, ?> actor : _actors) {
            actor.draw(_batch);
        }

        closeBatch();
    }

    /**
     * Opens a batch for rendering
     * @return the batch
     */
    public SpriteBatch openBatch() {
        _viewport.apply();

        _batch.setProjectionMatrix(_viewport.getCamera().combined);
        _batch.begin();

        return _batch;
    }

    /**
     * Closes the batch
     */
    public void closeBatch() {
        _batch.end();
    }
}
