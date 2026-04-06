package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.tijl.platformmaker.designpatterns.NullController;
import com.tijl.platformmaker.scenes.shared.material.behaviour.BehaviourDatabase;
import com.tijl.platformmaker.scenesystem.WorldActor;
import com.tijl.platformmaker.scenes.shared.tile.TileGroup;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupEditedEvent;
import com.tijl.platformmaker.scenes.shared.tile.TileGroupView;
import com.tijl.platformmaker.scenes.shared.tile.TilesEditType;

import java.util.HashMap;
import java.util.Observable;

public class LevelView extends WorldActor<Level, NullController<Level, LevelView>> {
    // Attributes
    private HashMap<TileGroup, TileGroupView> _tileGroupViews = new HashMap<>();

    // Constructors

    // Methods
    /**
     * Draws this object
     *
     * @param batch contains the texture of this object
     */
    @Override
    public void draw(SpriteBatch batch) {
        for (java.util.Map.Entry<TileGroup, TileGroupView> entry : _tileGroupViews.entrySet())
            if (!BehaviourDatabase.getBehaviour(entry.getKey().getMaterial()).isForeground())
                entry.getValue().draw(batch);
    }

    /**
     * Draws the front of the level
     * @param batch the batch to draw on
     */
    public void drawFront(SpriteBatch batch) {
        for (java.util.Map.Entry<TileGroup, TileGroupView> entry : _tileGroupViews.entrySet())
            if (BehaviourDatabase.getBehaviour(entry.getKey().getMaterial()).isForeground())
                entry.getValue().draw(batch);
    }

    @Override
    public void setup() {
        _tileGroupViews.clear();
        for(TileGroup tilegroup : _model.getLevelData().getTileGroupManager().getTileGroups()){
            addTileGroupView(tilegroup);
        }
    }

    @Override
    public void update(Observable observable, Object o) {
        if (o instanceof TileGroupEditedEvent) {
            TileGroupEditedEvent event = (TileGroupEditedEvent) o;

            if (event.getEditType() == TilesEditType.PLACED)
                addTileGroupView(event.getTileGroup());
            else if (event.getEditType() == TilesEditType.REMOVED)
                _tileGroupViews.remove(event.getTileGroup());
//            else if (event.getEditType() == TilesEditType.CHANGED)
//                _tileGroupViews.get(event.getTileGroup()).tileGroupChanged();
        }
    }

    private void addTileGroupView(TileGroup tileGroup){
        TileGroupView tileGroupView = new TileGroupView();
        tileGroupView.setModel(tileGroup);
        tileGroupView.setup();
        _tileGroupViews.put(tileGroup, tileGroupView);
    }
}
