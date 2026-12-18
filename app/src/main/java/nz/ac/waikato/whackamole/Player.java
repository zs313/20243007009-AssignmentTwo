package nz.ac.waikato.whackamole;

import android.graphics.drawable.Drawable;

public final class Player {
    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;
    private final AvatarColour avatarColour;

    Player(String name, Drawable avatar, int score, AvatarColour avatarColour) {
        playerName = name;
        playerAvatar = avatar;
        playerScore = score;
        this.avatarColour = avatarColour;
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
}
