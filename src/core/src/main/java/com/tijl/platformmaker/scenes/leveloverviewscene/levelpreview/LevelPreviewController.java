package com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview;

import com.tijl.platformmaker.designpatterns.Controller;
import com.tijl.platformmaker.inputs.ControlAction;
import com.tijl.platformmaker.inputs.Controls;
import com.tijl.platformmaker.scenes.leveloverviewscene.confirmdeletion.ConfirmDeletionPopup;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelLoadException;
import com.tijl.platformmaker.scenes.shared.material.MaterialIDGenerator;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.ui.popupsystem.ErrorPopup.ErrorPopup;
import com.tijl.platformmaker.ui.popupsystem.WarningPopup.WarningPopup;

/**
 * Class Description
 */
public class LevelPreviewController extends Controller<LevelPreview, LevelPreviewView> {

    // Attributes

    // Constructors

    // Methods
    public void play() {
        try {
            Level level = _model.loadLevel();
            if (!level.getLevelData().hasGoal()) {
                new WarningPopup(
                    "Waarschuwing",
                    "Dit level bevat geen doel. Het kan niet uitgespeeld worden!",
                    "icons/noFinish.png",
                    () -> playLevel(level)
                ).open();
            }
            else {
                playLevel(level);
            }
        }
        catch (LevelLoadException lle) {
            new ErrorPopup("Kan level niet openen", "Er liep iets mis bij het openen van het gekozen level.", "icons/cannotOpenLevel.png").open();
        }
    }

    private void playLevel(Level level) {
        new LevelSelectedEvent(level).fire();
        Controls.setCancelled(ControlAction.TOUCH_WORLD, true);
        SceneNavigator.loadScene(Scenes.GAME);
    }

    public void edit() {
        try {
            Level level = _model.loadLevel();
            new LevelSelectedEvent(level).fire();

            Controls.setCancelled(ControlAction.TOUCH_WORLD, true);

            SceneNavigator.loadScene(Scenes.EDITOR);
        }
        catch (LevelLoadException lle) {
            new ErrorPopup("Kan level niet openen", "Er liep iets mis bij het openen van het gekozen level.", "icons/cannotOpenLevel.png").open();
        }
    }

    public void delete() {
        new ConfirmDeletionPopup(_model).open();
    }


    public void export() {
        try {
            Level level = _model.loadLevel();
            level.export();
        }
        catch (LevelLoadException e) {
            new ErrorPopup("Kan level niet exporteren", "Er liep iets mis bij het exporteren van het gekozen level.", "icons/cannotExportLevel.png").open();
        }
    }

    public void share() {
        try {
            Level level = _model.loadLevel();
            level.share();
        }
        catch (LevelLoadException e) {
            new ErrorPopup("Kan level niet delen", "Er liep iets mis bij het delen van het gekozen level.", "icons/cannotShareLevel.png").open();
        }
    }
}
