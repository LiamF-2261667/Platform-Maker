package com.tijl.platformmaker.scenes.shared.material.behaviour;

import com.tijl.platformmaker.scenes.gamescene.player.Player;

/**
 * The behaviour a certain
 */
public interface Behaviour {
    // Attributes
    String _name = "behaviour";
    // Constructors

    // Methods
    /**
     * Is the behaviour safe or not
     * @return true if the behaviour is safe, false otherwise
     */
    public boolean isSafe();

    /**
     * Handle collision with a player
     */
    public void onCollision(Player player);

    /**
     * Is the behaviour solid or not
     */
    public boolean isSolid();

    /**
     * Is the behaviour jumpable or not
     */
    public boolean isJumpable();

    /**
     * Is the behaviour foreground or not
     * @return true if the behaviour is foreground, false if it is background
     */
    public boolean isForeground();

    public String getName();
}
