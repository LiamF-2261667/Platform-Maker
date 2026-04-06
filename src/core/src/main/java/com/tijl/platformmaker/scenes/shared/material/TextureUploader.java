package com.tijl.platformmaker.scenes.shared.material;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.reflect.ClassReflection;

public class TextureUploader {
    // Attributes
    private static String _currentWorkingDirectory = "";

    // Constructors

    // Methods
    public static void setCurrentWorkingDirectory(String directory) {
        _currentWorkingDirectory = directory;
    }

    public static String getCurrentWorkingDirectory() { return _currentWorkingDirectory; }

    public void onTextureUpload(OnTextureUpload callback) {
        try {
            TextureImporter importer = null;
            if (Gdx.app.getType() == Application.ApplicationType.Desktop) {
                importer = (TextureImporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.lwjgl3.TextureImporterImplementation"));
            }
            else if (Gdx.app.getType() == com.badlogic.gdx.Application.ApplicationType.Android) {
                importer = (TextureImporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.android.MobileTextureImporter"));
            }
            else if (Gdx.app.getType() == com.badlogic.gdx.Application.ApplicationType.iOS) {
                //importer = (TextureImporter) ClassReflection.newInstance(ClassReflection.forName("com.tijl.platformmaker.ios.TextureImporterImplementation"));
            }
            if (importer == null) {
                throw new RuntimeException("Unsupported platform");
            }
            importer.importAny(callback);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
