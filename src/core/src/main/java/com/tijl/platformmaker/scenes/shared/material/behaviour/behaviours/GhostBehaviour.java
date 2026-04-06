package com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours;

import com.tijl.platformmaker.scenes.gamescene.player.Player;
import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;

/**
 * Behaviour for a ghost tile | Safe, not solid, but in the foreground
 */
public class GhostBehaviour implements Behaviour {
    // Attributes
    private String _name = "ghostbehaviour";
    // Constructors

    // Methods
    /**
     * Is the behaviour safe or not
     * @return true if the behaviour is safe, false otherwise
     */
    @Override
    public boolean isSafe() { return true; }

    /**
     * Handle collision with a player
     */
    public void onCollision(Player player) {

    }

    /**
     * Is the behaviour solid or not
     */
    @Override
    public boolean isSolid() { return false; }

    /**
     * Is the behaviour jumpable or not
     */
    @Override
    public boolean isJumpable() { return false; }

    /**
     * Is the behaviour foreground or not
     * @return true if the behaviour is foreground, false if it is background
     */
    @Override
    public boolean isForeground() {  return true; }

    @Override
    public String getName() {
        return _name;
    }
}
