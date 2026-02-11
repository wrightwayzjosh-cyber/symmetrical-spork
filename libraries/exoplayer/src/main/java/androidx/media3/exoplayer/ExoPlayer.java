package androidx.media3.exoplayer;

import androidx.annotation.NonNull;

/**
 * Simple ExoPlayer core class for demonstration purposes.
 */
public class ExoPlayer {
    
    /**
     * Returns a new ExoPlayer instance.
     */
    @NonNull
    public static ExoPlayer create() {
        return new ExoPlayer();
    }
    
    /**
     * Prepares the player.
     */
    public void prepare() {
        // Implementation would go here
    }
}
