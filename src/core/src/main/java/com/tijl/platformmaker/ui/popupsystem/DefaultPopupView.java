package com.tijl.platformmaker.ui.popupsystem;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;

import java.util.Observable;

/**
 * A default view for popups
 */
public abstract class DefaultPopupView<M extends PopupModel, C extends Controller<?, ?>> extends PopupView<M, C> {

    // Attributes
    protected Table _popupContainer;
    private int _width;
    private int _height;
    private boolean _blocking;

    // Constructors
    /**
     * Creates a new DefaultPopupView.
     * @param width The width of the popup
     * @param height The height of the popup
     * @param blocking Whether the popup should block the rest of the screen
     */
    public DefaultPopupView(int width, int height, boolean blocking) {
        _width = width;
        _height = height;
        _blocking = blocking;

        setSize(width, height);
    }

    // Methods
    /**
     * Fills the table with the necessary elements.
     */
    @Override
    public void fillTable() {
        _popupContainer = new Table();
        _popupContainer.bottom().left();
        _popupContainer.setSize(_width, _height);
        _popupContainer.setBackground(new Image(new Texture("popup/defaultBackground.png")).getDrawable());
        _popupContainer.setClip(true);
        _popupContainer.pad(20);
        _popupContainer.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                return true;
            }
        });
        _popupContainer.setTouchable(Touchable.enabled);
        _table.add(_popupContainer).expand().center().width(_width).height(_height);

        if (_blocking) {
            _table.setBackground(new Image(new Texture("popup/defaultBacking.png")).getDrawable());
            _table.addListener(new InputListener() {
                @Override
                public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                    Controls.setCancelled(ControlAction.TOUCH_WORLD, true);
                    return true;
                }
            });
            _table.setTouchable(Touchable.enabled);
        }

        fillContainer();
    }

    /**
     * Fills the container with the necessary elements.
     */
    protected abstract void fillContainer();
}
