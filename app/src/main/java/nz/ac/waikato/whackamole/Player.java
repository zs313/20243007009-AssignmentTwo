package nz.ac.waikato.whackamole;

import android.graphics.drawable.Drawable;

public final class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final AvatarColour avatarColour;

    public Player(String name, Avatar avatar, int score) {
        playerName = name;
        playerAvatar = avatar.image();
        playerScore = score;
        avatarColour = avatar.colour();
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    AvatarColour getAvatarColour() {
        return avatarColour;
    }

    /** Pairs the rendered avatar with the colour used to restore it from a saved score. */
    public record Avatar(Drawable image, AvatarColour colour) {}
}
