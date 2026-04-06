package com.tijl.platformmaker.scenes.leveloverviewscene.leveloverview;

import static com.tijl.platformmaker.scenes.shared.level.FileManager.LEVELS_FOLDER;
import static com.tijl.platformmaker.scenes.shared.level.FileManager.LEVEL_DATA_FILE_NAME;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.designpatterns.MVC;
import com.tijl.platformmaker.designpatterns.MVCFactory;
import com.tijl.platformmaker.designpatterns.Model;
import com.tijl.platformmaker.eventsystem.EventHandler;
import com.tijl.platformmaker.eventsystem.EventManager;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelDeletedEvent;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreview;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreviewController;
import com.tijl.platformmaker.scenes.leveloverviewscene.levelpreview.LevelPreviewView;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/**
 * Represents an overview of all levels
 */
public class LevelOverview extends Model implements EventHandler {

    // Attributes
    private ArrayList<MVC<LevelPreview, LevelPreviewView, LevelPreviewController>> _levelPreviews
        = new ArrayList<MVC<LevelPreview, LevelPreviewView, LevelPreviewController>>();

    // Constructors
    /**
     * Constructor for the LevelOverview
     * @post All level previews are loaded
     */
    public LevelOverview() {
        loadLevelPreviews();

        EventManager.getInstance().registerEvent(this, LevelDeletedEvent.class);
        EventManager.getInstance().registerEvent(this, LevelImportedEvent.class);
    }

    // Methods
    /**
     * Loads all level previews
     */
    private void loadLevelPreviews() {
        // Get all folders in the levels folder
        // For each folder, create a new LevelPreview and add it to the list
        ArrayList<String> levelFolderNames = getLevelFolderNames();
        levelFolderNames = sortLevelFolderNames(levelFolderNames);

        for (String levelFolderName : levelFolderNames) {
            _levelPreviews.add(MVCFactory.createMVC(
                new LevelPreview(levelFolderName),
                LevelPreviewView.class,
                LevelPreviewController.class
            ));
        }
    }

    /**
     * Sort the level folder names by date modified
     * @param levelFolderNames The level folder names to sort
     * @return The sorted level folder names
     */
    private ArrayList<String> sortLevelFolderNames(ArrayList<String> levelFolderNames) {
        ArrayList<HashMap<Long, String>> sortedLevelFolderNames = new ArrayList<HashMap<Long, String>>();

        // Get the last modified date of each folder
        for (String levelFolderName : levelFolderNames) {
            sortedLevelFolderNames.add(new HashMap<Long, String>());

            FileHandle levelFolder = Gdx.files.local(LEVELS_FOLDER + "/" + levelFolderName + "/" + LEVEL_DATA_FILE_NAME);
            long lastModified = levelFolder.lastModified();

            sortedLevelFolderNames.get(sortedLevelFolderNames.size() - 1).put(lastModified, levelFolderName);
        }

        // Sort the folders by last modified date
        sortedLevelFolderNames.sort(Comparator.comparing(a -> a.keySet().iterator().next()));

        // Get the folder names in the correct order
        ArrayList<String> sortedLevelFolderNamesStrings = new ArrayList<String>();
        for (int i = sortedLevelFolderNames.size() - 1; i >= 0; i--)
            sortedLevelFolderNamesStrings.add(sortedLevelFolderNames.get(i).values().iterator().next());

        return sortedLevelFolderNamesStrings;
    }

    /**
     * Get all level previews as MVCs
     * @return A list of level previews as MVCs
     */
    public List<MVC<LevelPreview, LevelPreviewView, LevelPreviewController>> getLevelPreviewsMVC() {
        return _levelPreviews;
    }

    /**
     * Get all folder names in the levels folder
     * @return A list of folder names
     */
    private ArrayList<String> getLevelFolderNames() {
        FileHandle levelsFolder = Gdx.files.local(LEVELS_FOLDER);

        if (!levelsFolder.exists()) {
            levelsFolder.mkdirs();
        }

        ArrayList<String> levelFolderNames = new ArrayList<String>();
        for (FileHandle levelFolder : levelsFolder.list()) {
            levelFolderNames.add(levelFolder.name());
        }

        return levelFolderNames;
    }

    /**
     * Handle an event
     * @param event the event to handle
     */
    @Override
    public void handle(Object event) {
        if (event instanceof LevelDeletedEvent) {
            LevelDeletedEvent levelDeletedEvent = (LevelDeletedEvent) event;

            // Remove the level preview from the list
            for (int i = 0; i < _levelPreviews.size(); i++) {
                if (_levelPreviews.get(i).getModel().equals(levelDeletedEvent.getLevelPreview())) {
                    _levelPreviews.remove(i);
                    break;
                }
            }

            changed();
            return;
        }

        if (event instanceof LevelImportedEvent) {
            LevelImportedEvent levelImportedEvent = (LevelImportedEvent) event;

            // Add the level preview to the list
            _levelPreviews.add(0, MVCFactory.createMVC(
                new LevelPreview(levelImportedEvent.getLevelFolder().name()),
                LevelPreviewView.class,
                LevelPreviewController.class
            ));

            changed();
        }
    }
}
