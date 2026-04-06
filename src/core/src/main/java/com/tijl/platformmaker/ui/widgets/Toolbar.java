package com.tijl.platformmaker.ui.widgets;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.HorizontalGroup;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;

/**
 * A toolbar that can be used to add buttons to
 */
public class Toolbar extends Table {

    // Attributes
    private Container<HorizontalGroup> _horizontalGroupContainer = new Container<>();
    private HorizontalGroup _horizontalGroup = new HorizontalGroup();

    // Constructors
    /**
     * Creates a new toolbar
     */
    public Toolbar() {
        _horizontalGroupContainer.setActor(_horizontalGroup);

        _horizontalGroup.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
            Controls.setCancelled(ControlAction.TOUCH_WORLD, true);
            return false;
            }
        });

        this.add(_horizontalGroupContainer);
        this.setFillParent(true);
        this.top();
    }

    // Methods
    /**
     * Adds an item to the toolbar
     * @param actor The item to add
     */
    public void addItem(Actor actor) { _horizontalGroup.addActor(actor); }

    /**
     * Removes an item from the toolbar
     * @param actor The item to remove
     */
    public void removeItem(Actor actor) { _horizontalGroup.removeActor(actor); }
}
