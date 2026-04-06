package com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview;

import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreviewView;
import com.tijl.platformmaker.ui.UIActor;

import java.util.Observable;

/**
 * Class Description
 */
public class LevelOverviewView extends UIActor<LevelOverview, LevelOverviewController> {

    // Attributes
    private ScrollPane _scrollPane;
    private Table _table;
    private int _previewsPerRow;

    private static final float MARGIN = 0.02f; // 2% of screen width

    // Constructors

    // Methods
    /**
     * Sets up the view
     */
    @Override
    public void setup() {
        _previewsPerRow = calculatePreviewsPerRow();

        _table = new Table();
        _table.setFillParent(true);
        _table.bottom();

        populateTable();

        _scrollPane = new ScrollPane(_table);
        _scrollPane.setFillParent(true);
        _scrollPane.setScrollingDisabled(true, false);
        _scrollPane.setFadeScrollBars(false);

        addActor(_scrollPane);
    }

    private void populateTable() {
        _table.top();
        for (int i = 0; i < _model.getLevelPreviewsMVC().size(); i++) {
            if (i % _previewsPerRow == 0 && i != 0) {
                _table.row();
                _table.bottom();
            }

            _table.add(_model.getLevelPreviewsMVC().get(i).getView()).pad(10).padBottom(20);
        }
    }

    @Override
    public void update(Observable observable, Object o) {
        // clear the table and re-add the previews
        _table.clear();
        populateTable();
    }

    /**
     * Calculates the number of previews per row, keeping in mind the screen width, margins and preview width
     * @return The number of previews per row
     */
    private int calculatePreviewsPerRow() {
        float screenWidth = getStage().getViewport().getWorldWidth();
        float availableWidth = screenWidth - 2 * MARGIN * screenWidth;
        float percentPerPreview = (LevelPreviewView.WIDTH + 20) / availableWidth;

        return (int) (1 / percentPerPreview);
    }
}
