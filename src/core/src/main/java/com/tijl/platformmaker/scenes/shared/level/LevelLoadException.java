package com.tijl.platformmaker.scenes.shared.level;

/**
 * Exception for when a level fails to load
 */
public class LevelLoadException extends Exception {

    // Attributes

    // Constructors
    /**
     * Constructor for the LevelLoadException
     * @param message The message to be displayed
     */
    public LevelLoadException(String message) {
        super(message);
    }

    /**
     * Constructor for the LevelLoadException
     * @param message The message to be displayed
     * @param cause The cause of the exception
     */
    public LevelLoadException(String message, Throwable cause) {
        super(message, cause);
    }

    // Methods

}
