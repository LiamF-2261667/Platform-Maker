package com.tijl.platformmaker.scenes.editorscene.editor;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.dataobjects.Position;
import com.tijl.platformmaker.scenesystem.WorldActor;
import com.tijl.platformmaker.scenes.shared.tile.Tile;

import java.util.Observable;

/**
 * The view to show an editor grid
 */
public class CanvasView extends WorldActor<CanvasModel, CanvasController> {

    // Attributes
    Viewport _viewport;
    Texture _gridTileTexture;

    // Constructors
    public CanvasView(Viewport viewport){
        _viewport = viewport;
    }

    // Methods
    /**
     * Draw the grid
     * @param batch The sprite batch to add the grid to
     */
    private void drawGrid(SpriteBatch batch){
        // draw all gridTiles currently visible (even partly) in the viewport

        // get world coordinates of lower left screen point
        Vector2 lowerLeft = new Vector2(0, _viewport.getScreenHeight());    // in screen coordinates (or Gdx.graphics.getHeight())
        _viewport.unproject(lowerLeft);     // in world coordinates
        // get world coordinates of upper right screen point
        Vector2 upperRight = new Vector2(_viewport.getScreenWidth(), 0);    // in screen coordinates (or Gdx.graphics.getWidth())
        _viewport.unproject(upperRight);     // in world coordinates

        // get world coordinates of lower left visible tile
        Position lowerLeftTile = new Position(
            (int) Math.floor(lowerLeft.x / Tile.SIZE), (int) Math.floor(lowerLeft.y / Tile.SIZE));
        // get world coordinates of upper right visible tile
        Position upperRightTile = new Position(
            (int) Math.floor(upperRight.x / Tile.SIZE), (int) Math.floor(upperRight.y / Tile.SIZE));

        // draw grid tile for every visible tile square within the limits.
        for (int x = lowerLeftTile.x; x <= upperRightTile.x; x++){
            for (int y = Math.max(lowerLeftTile.y, 0); y <= upperRightTile.y; y++){
                Sprite gridTileSprite = new Sprite(_gridTileTexture);
                gridTileSprite.setPosition(x * Tile.SIZE, y * Tile.SIZE);
                gridTileSprite.setAlpha(0.5f);
                gridTileSprite.draw(batch);
            }
        }
    }

    /**
     * Draws this object
     *
     * @param batch contains the texture of this object
     */
    @Override
    public void draw(SpriteBatch batch) {
        if (_model.isVisible()){
            drawGrid(batch);
        }
    }

    @Override
    public void setup() {
        // light background -> "GridTileBlack.png"
        //  dark background -> "GridTileWhite.png"
        _gridTileTexture = new Texture("GridTileBlack.png");
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
