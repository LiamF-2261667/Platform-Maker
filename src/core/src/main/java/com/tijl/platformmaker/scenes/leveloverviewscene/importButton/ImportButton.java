package com.tijl.platformmaker.scenes.leveloverviewscene.importButton;

import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.level.LevelImporter;

/**
 * Class Description
 */
public class ImportButton extends Model {

    // Attributes

    // Constructors

    // Methods
    /**
     * Import a level
     */
    public void importAny() {
        try {
            LevelImporter importer = (LevelImporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.lwjgl3.LevelImporterImplementation"));
            importer.importAny();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
