package com.tijl.platformmaker.scenes.leveloverviewscene.confirmdeletion;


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
public class ConfirmDeletionView extends DefaultPopupView<ConfirmDeletion, ConfirmDeletionController> {

    // Attributes
    private Image _previewImage;
    private Label _levelNameLabel;
    private Label _questionLabel;
    private SimpleImageButton _yesButton;
    private SimpleImageButton _noButton;

    // Constructors
    public ConfirmDeletionView() {
        super(800, 600, true);
    }

    // Methods
    /**
     * Fills the table with the necessary elements.
     */
    @Override
    public void fillContainer() {
        _popupContainer.setBackground(new Image(new Texture("popup/deletionBackground.png")).getDrawable());

        // Question
        _questionLabel = new Label("Wil je het level verwijderen?", UserInterface.SKIN);
        _questionLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 1.25f : 0.75f);
        _popupContainer.add(_questionLabel).expand().center().pad(20);
        _popupContainer.row();

        // Preview
        try {
            _previewImage = new Image(new Texture(Gdx.files.local(_model.getLevelPreview().getThumbnailFilePath())));
        }
        catch (Exception e) {
            _previewImage = new Image(new Texture("levelOverview/defaultThumbnail.png"));
        }
        _popupContainer.add(_previewImage).expand().center().size(getWidth() / 1.5f, getWidth() / 3).space(10);
        _popupContainer.row();

        // Level name
        _levelNameLabel = new Label(_model.getLevelPreview().getLevelName(), UserInterface.SKIN);
        _levelNameLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 0.75f : 0.5f);
        _popupContainer.add(_levelNameLabel).expand().center().space(10);
        _popupContainer.row();

        // Buttons
        _yesButton = new SimpleImageButton("popup/yesButton.png");
        _yesButton.addClickListener(() -> {
            _controller.delete();
        });

        _noButton = new SimpleImageButton("popup/noButton.png");
        _noButton.addClickListener(() -> {
            _controller.cancel();
        });

        Table buttonContainer = new Table();
        buttonContainer.add(_yesButton).expand().center().size(getWidth() / 3 * 1.25f, getWidth() / 12 * 1.25f).padRight(20);
        buttonContainer.add(_noButton).expand().center().size(getWidth() / 3 * 1.25f, getWidth() / 12 * 1.25f);

        _popupContainer.add(buttonContainer).expandX().center().pad(10);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
