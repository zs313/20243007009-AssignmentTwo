package nz.ac.waikato.whackamole;

import android.content.Context;

import androidx.appcompat.content.res.AppCompatResources;

public enum AvatarColour {
    GREY(R.id.avatar_grey, R.drawable.img_grey_mole),
    BLUE(R.id.avatar_blue, R.drawable.img_blue_mole),
    ORANGE(R.id.avatar_orange, R.drawable.img_orange_mole),
    GREEN(R.id.avatar_green, R.drawable.img_green_mole),
    PURPLE(R.id.avatar_purple, R.drawable.img_purple_mole),
    PINK(R.id.avatar_pink, R.drawable.img_pink_mole);

    private final int optionId;
    private final int imageId;

    AvatarColour(int optionId, int imageId) {
        this.optionId = optionId;
        this.imageId = imageId;
    }

    static AvatarColour fromOption(int optionId) {
        for (AvatarColour colour : values()) {
            if (colour.optionId == optionId) {
                return colour;
            }
        }
        return null;
    }

    Player createPlayer(Context context, String name, int score) {
        Player.Avatar avatar = new Player.Avatar(AppCompatResources.getDrawable(context, imageId),
                this);
        return new Player(name, avatar, score);
    }
}
