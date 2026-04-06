package com.tijl.platformmaker.scenes.gamescene.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.tijl.platformmaker.eventsystem.Event;

public class PlayerDeathEvent extends Event {

    // Attributes
    private Player player;

    // Constructors
    public PlayerDeathEvent(Player player) {
        this.player = player;
    }

    // Methods
    public Player getPlayer() {
        return player;
    }
}
