package com.tijl.platformmaker.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.HorizontalGroup;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.input.GestureDetector;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Stack;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tijl.platformmaker.inputs.Controls;

/**
 * The user interface for a scene. Receives possible inputs from the user interacting with
 * the interface and handles these inputs accordingly
 */
public class UserInterface {

    // Attributes
    /**
     * The skin for the user interface
     */
    public static final Skin SKIN = new Skin(Gdx.files.internal("UISkin/uiskin.json"));

    private static UserInterface _activeInterface;

    private final Stage _stage;
    private final Table _table;
    private final Stack _stack;

    // Constructors
    public UserInterface(Viewport viewport) {
        //causes text to look sharper.
        new Label("setup", UserInterface.SKIN).getStyle().font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);;

        _stage = new Stage(viewport);

        _table = new Table();
        _table.setFillParent(true);
        _table.bottom().left();
        _table.setClip(true);

        _stack = new Stack();
        _stack.setFillParent(true);
        _stack.add(_table);

        _stage.addActor(_stack);
    }

    // Methods
    /**
     * Get the active interface
     * @return The active interface
     */
    public static UserInterface getActiveInterface() {
        return _activeInterface;
    }

    /**
     * Load the interface and accept possible inputs
     */
    public void load() {
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(Controls.getInputProcessor());
        inputMultiplexer.addProcessor(new GestureDetector(Controls.getGestureProcessor()));
        inputMultiplexer.addProcessor(_stage);
        Gdx.input.setInputProcessor(inputMultiplexer);

        _activeInterface = this;
    }

    /**
     * Gets called every frame
     * Renders all elements of the interface
     */
    public void render() {
        _stage.getViewport().apply();

        _stage.act(Gdx.graphics.getDeltaTime());
        _stage.draw();
    }

    /**
     * Adds an element to the interface
     * @param actor the UIActor to add
     */
    public Cell<Actor> addActor(Actor actor) {
        if (_table.hasChildren())
            _table.row();

        return _table.add(actor);
    }

    /**
     * Clears the Interface.
     */
    public void clear() {
        _table.clear();
    }

    /**
     * Adds the given actor as a popup on top of everything.
     * @param actor The actor to add as a popup
     */
    public void addPopup(Actor actor) {
        _stack.add(actor);
    }

    /**
     * Removes the given actor from the popup stack.
     * @param actor The actor to remove from the popup stack
     */
    public void removePopup(Actor actor) {
        _stack.removeActor(actor);
    }
}
