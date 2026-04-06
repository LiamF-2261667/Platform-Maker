package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Json;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.Deflater;

public class FileManager {

    // Attributes
    public static final String LEVELS_FOLDER = "levels";
    public static final String LEVEL_DATA_FILE_NAME = "levelData.json";

    // Constructors

    // Methods
    /**
     * Import a level from file
     * @param levelFolderPath The internal path to the folder containing the level
     * @return The level contained inside of the file
     * @throws UnknownFileException when the file is not known
     */
    public Level importFile(String levelFolderPath){
        FileHandle levelDataFile = Gdx.files.local(levelFolderPath + LEVEL_DATA_FILE_NAME);
        if (!checkFile(levelDataFile)){
            throw new UnknownFileException("File not found");
        }

        Json json = new Json();
        json.setSerializer(LevelData.class, new LevelData.LevelDataSerializer());
        LevelData levelData = json.fromJson(LevelData.class, levelDataFile);

        String [] folderParts = levelFolderPath.split("/");
        String levelFolder = folderParts[folderParts.length - 1];
        return new Level(levelData, levelFolder);
    }

    /**
     * Check if a file exists
     * @param file A file
     * @return True if the file exists
     */
    private boolean checkFile(FileHandle file){
//        return Gdx.files.external(file.path()).exists();
        return Gdx.files.local(file.path()).exists();
    }

    /**
     * Export a level to a file
     * @param level A level
     * @post Level is saved to disk
     */
    public void exportLevel(Level level){
        // save the thumbnail
        Texture thumbnail = level.getLevelData().getThumbnail();
        if (!thumbnail.getTextureData().isPrepared()) {
            thumbnail.getTextureData().prepare();
        }
        Pixmap pixmap = thumbnail.getTextureData().consumePixmap();
        FileHandle thumbnailFileHandle = Gdx.files.local(LEVELS_FOLDER + "/" + level.getFolderName() + "/thumbnail.png");
        PixmapIO.writePNG(thumbnailFileHandle, pixmap, Deflater.DEFAULT_COMPRESSION, true);
        pixmap.dispose();

        level.getLevelData().setThumbnail(new Texture(thumbnailFileHandle));

        // get levelData
        Json json = new Json();
        json.setSerializer(LevelData.class, new LevelData.LevelDataSerializer());

        LevelData levelData = level.getLevelData();
        String leveljson = json.toJson(levelData);

        FileHandle file = Gdx.files.local(LEVELS_FOLDER + "/" + level.getFolderName() + "/levelData.json");
        try {
            file.writeString(leveljson, false);
        } catch (GdxRuntimeException e){
            System.err.println("Error writing level to " + file);
        }
    }
}
