package com.tijl.platformmaker.scenes.editorscene.materialselector;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.tijl.platformmaker.dataobjects.FloatPosition;
import com.tijl.platformmaker.scenes.shared.material.Material;
import com.tijl.platformmaker.scenes.shared.material.TextureDatabase;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

/**
 * The view that shows the materials
 */
public class MaterialSelectorView extends UIActor<MaterialSelector, MaterialSelectorController> {
    // Attributes
    private static final int SELECTOR_WIDTH = 500;

    private final Container<ScrollPane> _container = new Container<>();
    private final Table _table = new Table();
    private final ScrollPane _scrollPane = new ScrollPane(_table);

    private FloatPosition _touchDownPosition;

    // Constructors

    // Methods
    /**
     * Update the view
     * @pre the view exists inside an editor
     * @post the currently selected material is visibly selected
     */
    @Override
    public void update(Observable observable, Object o){
        _table.clear();
        fillTable();
    }

    @Override
    public void setup() {
        _container.fillX();
        _container.padLeft(10);
        _container.setActor(_scrollPane);
        fillTable();

        _container.setFillParent(true);
        _container.right();
        _table.left();
        _table.pad(10);
        this.addActor(_container);
        this.setWidth(SELECTOR_WIDTH);
    }

    /**
     * Fill in the material selector table with all the materials and background
     */
    private void fillTable() {
        TextureRegionDrawable background = new TextureRegionDrawable(new Texture("whitebg.png"));
        _table.setBackground(background);
        for (Material material : _model.getRecentMaterials()) {
            Image materialimage = new Image(TextureDatabase.getTexture(material));

            // Show which tile you're holding by scale and a divider
            if (material == _model.getSelectedMaterial()) {
                materialimage.setScale(1.1f);
                _table.add(materialimage).space(15);

                Image divider = new Image(new Texture("divider.png"));
                _table.add(divider).space(15);
            }
            else {
                materialimage.setScale(0.7f);
                _table.add(materialimage).space(5);
            }

            materialimage.addListener(new InputListener() {
                @Override
                public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                    _touchDownPosition = new FloatPosition(x, y);
                    return true;
                }

                @Override
                public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                    if (_touchDownPosition != null && _touchDownPosition.distance(new FloatPosition(x, y)) < 20) {
                        _controller.onMaterialClick(material);
                    }
                }
            });
        }
        Image divider = new Image(new Texture("divider.png"));
        _table.add(divider).space(15);
        _table.add(createAddMaterialButton()).space(15);
        _container.setActor(_scrollPane);
        _container.height(100);
    }

    /**
     * Create the add material button
     * @return the add material button
     */
    private Image createAddMaterialButton() {
        Image addMaterialButton = new Image(new Texture("addMaterialButton.png"));
        addMaterialButton.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                _controller.onAddClick();
                return true;
            }
        });
//        addMaterialButton.setScale(0.7f);
        return addMaterialButton;
    }
}
