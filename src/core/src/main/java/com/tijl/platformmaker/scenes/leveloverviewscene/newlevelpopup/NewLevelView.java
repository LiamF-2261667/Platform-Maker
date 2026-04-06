package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelpopup;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.ui.UserInterface;
import com.tijl.platformmaker.ui.popupsystem.DefaultPopupView;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.tijl.platformmaker.ui.widgets.SimpleImageButton;

import java.util.Observable;

public class NewLevelView extends DefaultPopupView<NewLevelModel, NewLevelController> {

    // Attributes
    private TextField _input;
    private Label _levelNameLabel;
    private SimpleImageButton _cancel;
    private SimpleImageButton _confirm;

    // Constructors
    /**
     * Creates a new DefaultPopupView.
     *
     * @param width    The width of the popup
     * @param height   The height of the popup
     * @param blocking Whether the popup should block the rest of the screen
     */
    public NewLevelView(int width, int height, boolean blocking) {
        super(width, height, blocking);
        _input = new TextField("", UserInterface.SKIN);
        _input.getStyle().font.getData().setScale(1.0f);
        //Add input event
        _input.setTextFieldListener(new TextField.TextFieldListener() {
            @Override
            public void keyTyped(TextField textField, char c) {
                _controller.onInput(textField.getText());
            }
        });
        //Makes sure no illegal input gets through.
        _input.setTextFieldFilter(new TextField.TextFieldFilter() {
            @Override
            public boolean acceptChar(TextField textField, char c) {
                if (-1 == "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 ".indexOf(c)) {
                    return false;
                }
                return true;
            }
        });

        _levelNameLabel = new Label("Naam: ", UserInterface.SKIN);
        _levelNameLabel.setFontScale(Gdx.app.getType() == Application.ApplicationType.Desktop ? 1.25f : 0.75f);

        _cancel = new SimpleImageButton("popup/noButton.png");
        _cancel.addClickListener(() -> {
            _controller.cancel();
        });

        _confirm = new SimpleImageButton("popup/confirmButton.png");
        _confirm.setColor(0.6f, 0.6f, 0.6f, 1);
        _confirm.addClickListener(() -> {
            _controller.confirm(_input.getText());
        });
    }

    // Methods
    @Override
    protected void fillContainer() {
        _popupContainer.clear();
        _popupContainer.row().height(100);
        Table table = new Table();
        table.add(_levelNameLabel).expandY().space(25).top();
        table.add(_input);
        _input.setFillParent(true);
        _popupContainer.add(table).expand().fill().center();
        _popupContainer.row().height(100);
        _popupContainer.add(_cancel).space(15).width(400);
        _popupContainer.add(_confirm).space(15).width(400);
    }

    @Override
    public void update(Observable observable, Object o) {
        if (_model.getInputNotEmpty()) { _confirm.setColor(1, 1, 1, 1); }
        else { _confirm.setColor(0.6f, 0.6f, 0.6f, 1); }
    }
}
