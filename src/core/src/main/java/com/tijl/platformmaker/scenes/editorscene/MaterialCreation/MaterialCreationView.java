package com.tijl.platformmaker.scenes.editorscene.MaterialCreation;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;
import com.tijl.platformmaker.ui.UserInterface;
import com.tijl.platformmaker.ui.popupsystem.DefaultPopupView;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.List;
import java.util.Observable;

public class MaterialCreationView extends DefaultPopupView<MaterialCreation, MaterialCreationController> {
    // Attributes
    private Label _titleLabel;
    private SimpleImageButton _materialUploadButton;
    private SimpleImageButton _confirmButton;
    private SimpleImageButton _cancelButton;
    private Image _materialPreview;

    private Table behavioursTable = new Table();

    // Constructors
    public MaterialCreationView() {
        super(1000, 700, true);

        _titleLabel = new Label("Nieuwe tegel aanmaken", UserInterface.SKIN);
        _titleLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 1.25f : 0.75f);
        _titleLabel.setAlignment(1);

        _materialUploadButton = new SimpleImageButton("popup/uploadButton.png");
        _materialUploadButton.addClickListener(() -> {
            _controller.onUpload();
        });

        _materialPreview = new Image(new Texture("popup/uploadSquare.png"));
        _materialPreview.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                _controller.onUpload();
            }
        });

        _cancelButton = new SimpleImageButton("popup/noButton.png");
        _cancelButton.addClickListener(() -> {
            _controller.onCancel();
        });

        _confirmButton = new SimpleImageButton("popup/confirmButton.png");
        _confirmButton.addClickListener(() -> {
            if (_model.canConfirm())
                _controller.onConfirm();
        });
        _confirmButton.setEnabled(false);
    }

    // Methods
    @Override
    public void update(Observable o, Object arg) {
        if (arg != null && arg.equals("texture")) {
            _materialPreview.setDrawable(new TextureRegionDrawable(new Texture(Gdx.files.local(_model.getTexturePath()))));
            _confirmButton.setEnabled(_model.canConfirm());
            return;
        }
        else if (arg != null && arg.equals("default")) {
            _materialPreview.setDrawable(new TextureRegionDrawable(_model.getNewTexture()));
            _confirmButton.setEnabled(_model.canConfirm());
            return;
        }
        fillContainer();
    }

    /**
     * Fills the container with the necessary elements.
     */
    @Override
    protected void fillContainer() {
        _popupContainer.clear();
        _popupContainer.pad(0);

        _popupContainer.setBackground(new Image(new Texture("popup/creationBackground.png")).getDrawable());

        _popupContainer.add(_titleLabel).width(getWidth()).height(getHeight() / 5).expandX().center().row();

        Table table = new Table();
        Table row1 = new Table();

        Table defaultsSection = new Table();
        fillDefaultsSection(defaultsSection);
        row1.add(defaultsSection).width(80).height(380).padBottom(10);

        Table uploadSection = new Table();
        fillUploadSection(uploadSection);
        row1.add(uploadSection).width(400).height(380).padBottom(10);

        Table restSection = new Table();
        fillRestSection(restSection);
        row1.add(restSection).width(400).height(380).padBottom(10);

        table.add(row1).row();

        Table row2 = new Table();
        row2.add(_cancelButton).expandX().size(280, 70).padRight(20);
        row2.add(_confirmButton).expandX().size(280, 70);
        table.add(row2).expandX().center().padTop(20);

        _popupContainer.add(table).expand().width(getWidth());
    }

    private void fillUploadSection(Table table) {
        table.add(_materialUploadButton).size(280, 70).padBottom(20);
        table.row();
        table.add(_materialPreview).size(290, 290);
    }

    private void fillDefaultsSection(Table defaultsSection) {
        defaultsSection.setBackground(new Image(new Texture("popup/creationDefaultTexturesBackground.png")).getDrawable());

        Table innertable = new Table();
        innertable.setFillParent(true);
        innertable.center().bottom();

        ScrollPane scrollPane = new ScrollPane(innertable);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setActor(innertable);

        defaultsSection.add(scrollPane).width(60).height(360);

        //Fill up the table with the default textures
        FileHandle texFolder = Gdx.files.internal("tex/filenames.txt");
        for (String line : texFolder.readString().replace("\r", "").split("\n")) {
            if (line.matches("deftex_[0-9]+.png")) {
                innertable.row().height(50).space(10);
                Texture tex = new Texture(Gdx.files.internal("tex/" + line));
                Image deftex = new Image(tex);

                //Add event for clicking on default
                deftex.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        _controller.onDefaultSelect(tex);
                    }
                });

                innertable.add(deftex).top().space(10).size(50);
            }
        }
    }

    private void fillRestSection(Table table) {
        fillBehaviourSection(behavioursTable);
        table.setBackground(new Image(new Texture("popup/creationBehaviourBackground.png")).getDrawable());
        table.add(behavioursTable).size(290);
    }

    private void fillBehaviourSection(Table table) {
        table.clear();

        int behavioursPerDirection = behavioursPerDirection();

        //Fill up the table with the default behaviours
        for (int i = 0; i < _model.getPossibleBehaviours().size(); i++) {
            if (i % behavioursPerDirection == 0 && i != 0)
                table.row();

            Behaviour behaviour = _model.getPossibleBehaviours().get(i);

            Image behaviourTexture = new Image(new Texture(behaviour.getName() + ".png"));
            behaviourTexture.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    _controller.onBehaviourChange(behaviour);
                }
            });

            if (_model.getCurrentBehaviour().getName().equals(behaviour.getName())) {
                behaviourTexture.setColor(1, 1, 1, 1);
                table.add(behaviourTexture).size((float) 290 / behavioursPerDirection + 40).pad(10);
            }
            else {
                behaviourTexture.setColor(0.6f, 0.6f, 0.6f, 1);
                table.add(behaviourTexture).size((float) 290 / behavioursPerDirection).pad(10);
            }
        }
    }

    private int behavioursPerDirection() {
        return (int) Math.ceil(Math.sqrt(_model.getPossibleBehaviours().size()));
    }
}
