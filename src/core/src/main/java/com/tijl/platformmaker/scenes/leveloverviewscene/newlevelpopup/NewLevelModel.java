package com.tijl.platformmaker.scenes.leveloverviewscene.newlevelpopup;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelSelectedEvent;
import com.tijl.platformmaker.scenes.shared.level.FileManager;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelData;
import com.tijl.platformmaker.scenesystem.SceneNavigator;
import com.tijl.platformmaker.scenesystem.Scenes;
import com.tijl.platformmaker.ui.popupsystem.Popup;
import com.tijl.platformmaker.ui.popupsystem.PopupModel;

public class NewLevelModel extends PopupModel {

    // Attributes
    private boolean _inputnotempty;

    // Constructors
    /**
     * Creates a new popup model.
     *
     * @param popup The popup that this model belongs to.
     */
    public NewLevelModel(Popup<?, ?, ?> popup) {
        super(popup);
        _inputnotempty = false;
    }

    // Methods
    public void cancel(){
        closePopup();
    }

    /**
     * Checks if the input is empty or not
     *
     * @param input the text in the text field.
     */
    public void checkInput(String input) {
        _inputnotempty = !input.trim().isEmpty();
        changed();
    }

    public boolean getInputNotEmpty() { return _inputnotempty; }

    public void confirm(String name) {
        if (_inputnotempty) {
            name = name.trim();
            LevelData newLevelData = new LevelData(name);
            newLevelData.loadDefaultLevelData();

            Level newLevel = new Level(newLevelData, generateLevelFolderName(name));
            new LevelSelectedEvent(newLevel).fire();

            closePopup();
            SceneNavigator.loadScene(Scenes.EDITOR);
        }
        else {changed();}
    }

    private String generateLevelFolderName(String name) {
        // find all folders with the given name in the levels folder
        FileHandle levelsFolder = Gdx.files.local(FileManager.LEVELS_FOLDER);
        FileHandle[] folders = levelsFolder.list();

        // Check if the name occurs in the folder
        boolean nameIsFree = true;
        if (folders != null)
            for (FileHandle folder : folders)
                if (folder.name().equals(name))
                    nameIsFree = false;

        // If the name is free, return the name
        if (nameIsFree) return name;

        // Otherwise, keep cycling the number at the end untill the name is free
        // name -> name (1) -> name (2) -> ...
        int i = 1;
        while (true) {
            String newName = name + " (" + i + ")";
            nameIsFree = true;
            for (FileHandle folder : folders)
                if (folder.name().equals(newName))
                    nameIsFree = false;

            // If the name is free, return the name
            if (nameIsFree) return newName;
            i++;
        }
    }
}
