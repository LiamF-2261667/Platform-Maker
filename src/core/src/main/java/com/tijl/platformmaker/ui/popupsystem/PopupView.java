package com.tijl.platformmaker.ui.popupsystem;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.ui.UIActor;

/**
 * The view for a popup that is displayed on top of the screen.
 */
public abstract class PopupView<M extends Model, C extends Controller<?, ?>> extends UIActor<M, C> {

    // Attributes
    /**
     * The table that contains everything to be displayed in the popup.
     */
    protected Table _table;

    // Constructors

    // Methods
    public Table getTable() {
        return _table;
    }

    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _table = new Table();
        _table.setFillParent(true);
        _table.bottom().left();

        fillTable();
    }

    protected abstract void fillTable();
}
