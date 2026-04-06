package com.tijl.platformmaker.ui.popupsystem.WarningPopup;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.ui.UserInterface;
import com.tijl.platformmaker.ui.popupsystem.DefaultPopupView;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

/**
 * Class Description
 */
public class WarningView extends DefaultPopupView<WarningModel, WarningController> {

    // Attributes
    private Label _titleLabel;
    private Label _messageLabel;
    private Image _messageIcon = null;
    private SimpleImageButton _okButton;

    // Constructors
    /**
     * Creates a new DefaultPopupView.
     */
    public WarningView() {
        super(1200, 300, true);
    }

    // Methods
    /**
     * Fills the container with the necessary elements.
     */
    @Override
    protected void fillContainer() {
        _popupContainer.setBackground(new Image(new Texture("popup/warningBackground.png")).getDrawable());

        _titleLabel = new Label(_model.getTitle(), UserInterface.SKIN);
        _titleLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 1.5f : 1.25f);
        _titleLabel.setAlignment(1);

        _messageLabel = new Label(_model.getMessage(), UserInterface.SKIN);
        _messageLabel.setWrap(true);
        _messageLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 0.75f : 0.5f);
        _messageLabel.setAlignment(1);

        if (_model.getIconPath() != null) {
            _messageIcon = new Image(new Texture(_model.getIconPath()));
        }

        _okButton = new SimpleImageButton("popup/okButton.png");
        _okButton.addClickListener(() -> {
            _controller.onOk();
        });

        _popupContainer.add(_titleLabel).width(getWidth()).height(getHeight() / 5 * 1.1f).expandX().center().row();

        if (_messageIcon != null) {
            Table body = new Table();
            body.center();

            body.add(_messageIcon).width(getHeight() / 5).height(getHeight() / 5).expand().right();
            body.add(_messageLabel).width(getWidth() / 5 * 3f).expand().left();

            _popupContainer.add(body).expand().width(getWidth()).center().row();
        }
        else {
            _popupContainer.add(_messageLabel).width(getWidth()).expand().center().row();
        }

        _popupContainer.add(_okButton).size(1366 / (512 / (getHeight() / 5)), getHeight() / 5).pad(10);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
