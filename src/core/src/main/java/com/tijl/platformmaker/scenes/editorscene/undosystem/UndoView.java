package com.tijl.platformmaker.scenes.editorscene.undosystem;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

public class UndoView extends UIActor<UndoManager, UndoController> {

    // Attributes
    Image _undoButton;
    Image _undoButtonTouched;
    Container<Image> _container;
    // Constructors

    // Methods
    @Override
    public void setup() {
        _undoButton = new Image(new Texture("Undo.png"));
        _undoButtonTouched = new Image(new Texture("UndoTouched.png"));
        _container = new Container<Image>();
        _container.setActor(_undoButton);
        _container.width(100);
        _container.height(100);

        _container.addListener(new InputListener() {
            //Does the Undo
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _container.setActor(_undoButtonTouched);
                _controller.undo();
                return true;
            }
            //Changes the icon as long as it's being touched.
            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                _container.setActor(_undoButton);
            }
        });

        // Add the container to the view
        _container.setFillParent(true);
        _container.right();
        this.addActor(_container);
        this.setWidth(100);
        this.setHeight(100);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
