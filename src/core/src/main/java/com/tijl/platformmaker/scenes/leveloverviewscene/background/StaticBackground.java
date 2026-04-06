package com.tijl.platformmaker.scenes.leveloverviewscene.background;

import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.designpatterns.Model;

/**
 * Manages the static background of the given viewport
 */
public class StaticBackground extends Model {

    // Attributes
    private Viewport _viewport;
    private String _backgroundPath;

    // Constructors
    /**
     * Creates a new static background
     * @param viewport The viewport to create the background for
     */
    public StaticBackground(Viewport viewport, String backgroundPath) {
        _viewport = viewport;
        _backgroundPath = backgroundPath;
    }

    // Methods
    public Viewport getViewport() { return _viewport; }
    public String getBackgroundPath() { return _backgroundPath; }

    /**
     * Sets the background
     * @param backgroundPath The path to the background
     */
    public void setBackground(String backgroundPath) {
        _backgroundPath = backgroundPath;
        changed();
    }

    /**
     * Sets the viewport
     * @param viewport The viewport to set
     */
    public void setViewport(Viewport viewport) {
        _viewport = viewport;
        changed();
    }
}
