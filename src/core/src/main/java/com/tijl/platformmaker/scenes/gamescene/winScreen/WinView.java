package com.tijl.platformmaker.scenes.gamescene.winScreen;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.ui.UserInterface;
import com.tijl.platformmaker.ui.popupsystem.DefaultPopupView;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

/**
 * Class Description
 */
public class WinView extends DefaultPopupView<WinModel, WinController> {

    // Attributes
    private Label _winText;
    private SimpleImageButton _againButton;
    private SimpleImageButton _returnButton;

    // Constructors
    /**
     * Creates a new WinView.
     */
    public WinView() {
        super(900, 400, true);
    }

    // Methods
    /**
     * Fills the container with the necessary elements.
     */
    @Override
    protected void fillContainer() {
        _winText = new Label("Gewonnen!", UserInterface.SKIN);
        _winText.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 2f : 1.5f);
        _popupContainer.add(_winText).pad(20).expand().center().row();

        _returnButton = new SimpleImageButton("popup/returnButton.png");
        _returnButton.addClickListener(() -> {
            _controller.returnButtonClicked();
        });

        _againButton = new SimpleImageButton("popup/againButton.png");
        _againButton.addClickListener(() -> {
            _controller.againButtonClicked();
        });

        Table buttonTable = new Table();
        buttonTable.bottom().left();
        buttonTable.add(_returnButton).padRight(10).padBottom(20).expand().size(400, 100).center();
        buttonTable.add(_againButton).padLeft(10).padBottom(20).expand().size(400, 100).center();
        _popupContainer.add(buttonTable).expandX().center();
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
