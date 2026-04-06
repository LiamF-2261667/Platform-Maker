package com.tijl.platformmaker.scenes.editorscene.zoombutton;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

public class ZoomButtonsView extends UIActor<ZoomButtons, ZoomButtonsController> {
    // Attributes
    private Table _table;
    private Image _zoomInIcon;
    private Image _zoomOutIcon;

    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _zoomInIcon = new Image(new Texture("zoomIn.png"));
        _zoomOutIcon = new Image(new Texture("zoomOut.png"));

        setupTable(_zoomInIcon, _zoomOutIcon);
        setupButtons();
    }

    /**
     * Sets up event listeners for the buttons
     */
    private void setupButtons() {
        _zoomInIcon.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (_model.isMinimum())
                    return false;
                _zoomInIcon.setColor(0.2f, 0.2f, 0.2f, 1);
                _model.zoomIn();
                return true;
            }
            //Changes the icon as long as it's being touched.
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                updateButtons();
                _model.setReleased();
            }
        });
        _zoomOutIcon.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (_model.isMaximum())
                    return false;
                _zoomOutIcon.setColor(0.2f, 0.2f, 0.2f, 1);
                _model.zoomOut();
                return true;
            }
            //Changes the icon as long as it's being touched.
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                updateButtons();
                _model.setReleased();
            }
        });
    }

    /**
     * Updates the images of the container based on states
     */
    private void updateButtons() {
        if (_model.isMinimum())
            _zoomInIcon.setColor(0.6f, 0.6f, 0.6f, 1);
        else
            _zoomInIcon.setColor(1, 1, 1, 1);
        if (_model.isMaximum())
            _zoomOutIcon.setColor(0.6f, 0.6f, 0.6f, 1);
        else
            _zoomOutIcon.setColor(1, 1, 1, 1);
    }

    /**
     * Sets up the images of the container
     * @param iconTop the image at the top of the container
     * @param iconBottom the image at the bottom of the container
     */
    private void setupTable(Image iconTop, Image iconBottom) {
        _table = new Table();
        _table.add(iconTop);
        _table.row();
        _table.add(iconBottom);
        _table.setFillParent(true);

        this.addActor(_table);
        this.setWidth(50);
        this.setHeight(100);
    }

    /**
     * Updates the view according to the state of the model
     * @param observable the model
     * @param o the object that is passed along with the update
     */
    @Override
    public void update(Observable observable, Object o) { updateButtons(); }
}
