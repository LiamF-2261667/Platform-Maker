package com.tijl.platformmaker.scenes.shared.material.behaviour.behaviours;

import com.tijl.platformmaker.scenes.shared.material.behaviour.Behaviour;
import com.tijl.platformmaker.scenes.gamescene.player.Player;

public class NeutralBehaviour implements Behaviour {
    // Attributes
    private String _name = "neutralbehaviour";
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
    public boolean isSolid() { return true; }

    /**
     * Is the behaviour foreground or not
     * @return true if the behaviour is foreground, false if it is background
     */
    @Override
    public boolean isForeground() {  return true; }

    /**
     * Is the behaviour jumpable or not
     */
    @Override
    public boolean isJumpable() { return true; }

    @Override
    public String getName() {
        return _name;
    }
}
