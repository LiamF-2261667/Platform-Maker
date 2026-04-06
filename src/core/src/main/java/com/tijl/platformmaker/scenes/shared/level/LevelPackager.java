package com.tijl.platformmaker.scenes.shared.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.tijl.platformmaker.helper.Zipper;
import java.io.IOException;

/**
 * Pack and unpack a level
 */
public class LevelPackager {

    // Attributes
    public static final String PACKAGE_EXTENSION = "lvl";

    // Constructors

    // Methods
    /**
     * Make a sharable file from a level
     * @param levelFolder The folder of a level
     * @param writeLocation The location to write the zipped level
     */
    public void pack(FileHandle levelFolder, String writeLocation) throws IOException {
        if (!writeLocation.endsWith("." + LevelPackager.PACKAGE_EXTENSION))
            writeLocation += "." + LevelPackager.PACKAGE_EXTENSION;

        Zipper zipper = new Zipper();
        zipper.zipDirectory(levelFolder.file(), writeLocation);
    }

    /**
     * Make a level from a sharable file
     * @param levelPackage The file containing a level
     * @return The folder of the level
     */
     public FileHandle unpack(FileHandle levelPackage) throws IOException {
         // unzip the folder to a temporary folder
         FileHandle tempLevelFolder = Gdx.files.local(FileManager.LEVELS_FOLDER + "/temp");

         Zipper zipper = new Zipper();
         zipper.unzip(levelPackage.file().getAbsolutePath(), tempLevelFolder.file().getAbsolutePath());

         try {
             // Read the levelData.json file
             String levelDataJson = Gdx.files.local(tempLevelFolder.path() + "/levelData.json").readString();

             // Parse the json string to find _name:XXXXX, where XXXXX is the name of the level
             String baseName = levelDataJson.split("_name:")[1].split(",")[0];

             // Search for any duplicates of the level name in the folders
             String name = baseName;
             int i = 1;
             while (Gdx.files.local(FileManager.LEVELS_FOLDER + "/" + name).exists()) {
                 name = baseName + " ("+i+")";
                 i++;
             }

             // Rename the folder to the name of the level
             FileHandle newFolder = Gdx.files.local(FileManager.LEVELS_FOLDER + "/" + name);

             // Create the new folder
             newFolder.mkdirs();

             // Move the files inside the temporary folder to the new folder
             for (FileHandle file : tempLevelFolder.list()) {
                 file.moveTo(newFolder);
             }

             // Delete the temporary folder
             tempLevelFolder.delete();

             return newFolder;
         }
        catch (Exception e) {
            tempLevelFolder.delete();
            throw e;
        }
     }
}
