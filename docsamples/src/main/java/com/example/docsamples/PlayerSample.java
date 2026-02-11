package com.example.docsamples;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.ExoPlayer;

/**
 * Documentation sample demonstrating ExoPlayer usage.
 * This module uses simplified dependencies as per the fix.
 */
public class PlayerSample {
    
    /**
     * Creates and prepares an ExoPlayer instance.
     */
    @NonNull
    public static ExoPlayer createPlayer() {
        ExoPlayer player = ExoPlayer.create();
        player.prepare();
        return player;
    }
}
