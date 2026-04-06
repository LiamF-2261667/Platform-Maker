package com.tijl.platformmaker.ui.widgets;

import com.badlogic.gdx.graphics.Pixmap;

/**
 * A factory to create complex pixmaps
 */
public class PixmapFactory {

    // Attributes

    // Constructors

    // Methods
    /**
     * Create a pixmap with a rounded rectangle
     * @param width The width of the pixmap
     * @param height The height of the pixmap
     * @param radius The radius of the corners
     * @param r The red value of the pixmap
     * @param g The green value of the pixmap
     * @param b The blue value of the pixmap
     * @param a The alpha value of the pixmap
     * @return The created pixmap
     */
    public static Pixmap createRoundedRectangle(int width, int height, int radius, float r, float g, float b, float a) {
        Pixmap pixmap = new Pixmap(width, height, Pixmap.Format.RGBA8888);

        pixmap.setColor(r, g, b, a);
        pixmap.fillRectangle(0, radius, width, height - 2 * radius);
        pixmap.fillRectangle(radius, 0, width - 2 * radius, height);
        pixmap.fillCircle(radius, radius, radius);
        pixmap.fillCircle(width - radius, radius, radius);
        pixmap.fillCircle(radius, height - radius, radius);
        pixmap.fillCircle(width - radius, height - radius, radius);

        return pixmap;
    }

}
