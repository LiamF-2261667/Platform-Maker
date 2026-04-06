package com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.scenes.shared.level.FileManager;
import com.tijl.platformmaker.scenes.shared.level.Level;
import com.tijl.platformmaker.scenes.shared.level.LevelLoadException;
import com.tijl.platformmaker.scenes.shared.level.UnknownFileException;
import com.tijl.platformmaker.scenes.shared.material.TextureUploader;

/**
 * Represents a preview of a level, where some information is gathered, but the level is not loaded
 */
public class LevelPreview extends Model {

    // Attributes
    private String _levelFolderName;
    private String _levelName;

    private static final String THUMBNAIL_FILE_NAME = "thumbnail.png";
    private static final String LEVEL_DATA_FILE_NAME = "levelData.json";
    private static final String LEVELS_FOLDER = "levels";
    private static final String DEFAULT_THUMBNAIL_PATH = "levelOverview/defaultThumbnail.png";

    // Constructors
    /**
     * Constructor for the LevelPreview
     * @param levelFolderName The name of the folder that contains all info of the level
     */
    public LevelPreview(String levelFolderName) {
        _levelFolderName = levelFolderName;

        // Level name is the same as level folder name, but without any trailing (x) where x is a number
        _levelName = levelFolderName.replaceAll("\\(\\d+\\)$", "");
    }

    // Methods
    /**
     * Loads the level this preview represents
     * @return The loaded level
     * @throws LevelLoadException If the level could not be loaded
     */
    public Level loadLevel() throws LevelLoadException {
        FileManager fileManager = new FileManager();

        try {
            return fileManager.importFile(getLocalLevelFolderPath());
        }
        catch (Exception e){
            throw new LevelLoadException("Could not load level", e);
        }
    }

    /**
     * Deletes the level this preview represents
     */
    public void deleteLevel() {
        FileHandle file = Gdx.files.local(getLocalLevelFolderPath());
        file.deleteDirectory();

        new LevelDeletedEvent(this).fire();
    }

    /**
     * Get the internal path to the folder that contains all info of the level
     * @return The absolute path ending on "/"
     */
    private String getLocalLevelFolderPath() {
        return LEVELS_FOLDER + "/" + _levelFolderName + "/";
    }

    /**
     * Get the name of the level
     * @return The name of the level
     */
    public String getLevelName() {
        return _levelName;
    }

    /**
     * Get the absolute path to the thumbnail file
     * @return The path to the thumbnail file, or a default thumbnail if the thumbnail file does not exist
     */
    public String getThumbnailFilePath() {
        if (Gdx.files.local(getLocalLevelFolderPath() + THUMBNAIL_FILE_NAME).exists()) {
            return getLocalLevelFolderPath() + THUMBNAIL_FILE_NAME;
        }
        return DEFAULT_THUMBNAIL_PATH;
    }
}
