package com.tijl.platformmaker.scenes.editorscene.exitbutton;

import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;

public class ExitButton extends Model {

    // Attributes

    // Constructors

    // Methods
    /**
     * Exits the editor
     */
    public void exit() {
        SceneNavigator.loadScene(Scenes.LEVEL_OVERVIEW);
    }
}
