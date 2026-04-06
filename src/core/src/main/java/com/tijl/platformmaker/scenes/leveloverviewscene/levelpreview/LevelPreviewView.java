package com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.ui.UIActor;
import com.tijl.platformmaker.ui.UserInterface;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

/**
 * Class Description
 */
public class LevelPreviewView extends UIActor<LevelPreview, LevelPreviewController> {

    // Attributes
    private Table _table;
    private Image _thumbnail;
    private Label _levelNameLabel;
    private SimpleImageButton _playButton;
    private SimpleImageButton _editButton;
    private SimpleImageButton _deleteButton;
    private SimpleImageButton _exportButton;
    private SimpleImageButton _shareButton;

    /**
     * The width of the level preview
     */
    public static final int WIDTH = 400;

    /**
     * The height of the level preview
     */
    public static final int HEIGHT = (int)(WIDTH / 2) + 80 + 80 + 40;

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _table = new Table();
        _table.setFillParent(true);
        _table.setBackground(new Image(new Texture("levelOverview/levelPreviewBackground.png")).getDrawable());

        try {
            _thumbnail = new Image(new Texture(Gdx.files.local(_model.getThumbnailFilePath())));
        }
        catch (Exception e) {
            _thumbnail = new Image(new Texture("levelOverview/defaultThumbnail.png"));
        }
        _levelNameLabel = new Label(_model.getLevelName(), UserInterface.SKIN);
        _levelNameLabel.setWrap(true);
        _levelNameLabel.setAlignment(1); // center
        _levelNameLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 0.75f : 0.5f);

        _playButton = new SimpleImageButton("levelOverview/playButton.png");
        _editButton = new SimpleImageButton("levelOverview/editButton.png");
        _deleteButton = new SimpleImageButton("levelOverview/deleteButton.png");
        _exportButton = new SimpleImageButton("levelOverview/exportButton.png");
        _shareButton = new SimpleImageButton("levelOverview/shareButton.png");

        _playButton.addClickListener(() -> _controller.play());
        _editButton.addClickListener(() -> _controller.edit());
        _deleteButton.addClickListener(() -> _controller.delete());
        _exportButton.addClickListener(() -> _controller.export());
        _shareButton.addClickListener(() -> _controller.share());

        _table.add(_thumbnail).size(WIDTH - 40, (int)(WIDTH / 2));
        _table.row();
        _table.add(_levelNameLabel).size(WIDTH - 40, 80);
        _table.row();

        Table buttonTable = new Table();
        int buttonPadding = (int)((WIDTH - 80 * 4)/8);
        buttonTable.add(_playButton).size(80, 80).padLeft(buttonPadding).padRight(buttonPadding);
        buttonTable.add(_editButton).size(80, 80).padLeft(buttonPadding).padRight(buttonPadding);

        if (Gdx.app.getType() == Application.ApplicationType.Desktop)
            buttonTable.add(_exportButton).size(80, 80).padLeft(buttonPadding).padRight(buttonPadding);
        else
            buttonTable.add(_shareButton).size(80, 80).padLeft(buttonPadding).padRight(buttonPadding);

        buttonTable.add(_deleteButton).size(80, 80).padLeft(buttonPadding).padRight(buttonPadding);
        _table.add(buttonTable).size(WIDTH, 80);

        addActor(_table);
        setSize(WIDTH, HEIGHT);
    }

    @Override
    public void update(Observable observable, Object o) {

    }
}
