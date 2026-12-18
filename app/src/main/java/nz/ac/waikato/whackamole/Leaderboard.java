package nz.ac.waikato.whackamole;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Comparator;

public final class Leaderboard {
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final String PREFS_NAME = "whack_a_mole";
    private static final String SCORES_KEY = "scores";
    private static final String NAME = "name";
    private static final String AVATAR = "avatar";
    private static final String SCORE = "score";
    private static final Leaderboard leaderboardInstance = new Leaderboard();

    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences preferences;

    private Leaderboard() {}

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    // Load the saved scores on the first leaderboard or player screen visit in each process.
    synchronized void load(Context context) {
        if (preferences != null) {
            return;
        }

        Context appContext = context.getApplicationContext();
        preferences = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        try {
            JSONArray savedScores = new JSONArray(preferences.getString(SCORES_KEY, "[]"));
            for (int index = 0; index < savedScores.length(); index++) {
                try {
                    JSONObject savedPlayer = savedScores.getJSONObject(index);
                    AvatarColour avatar = AvatarColour.valueOf(savedPlayer.getString(AVATAR));
                    leaderboard.add(avatar.createPlayer(appContext, savedPlayer.getString(NAME),
                            savedPlayer.getInt(SCORE)));
                } catch (JSONException | IllegalArgumentException invalidEntry) {
                    // Skip an unreadable entry so the remaining scores are still available.
                }
            }
        } catch (JSONException invalidLeaderboard) {
            // An unreadable saved list starts empty.
        }
        keepHighestScores();
    }

    public synchronized void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        keepHighestScores();
        // Persist only the ranked top five after each submitted score.
        save();
    }

    public synchronized ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    private void keepHighestScores() {
        leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.subList(MAX_LEADERBOARD_SIZE, leaderboard.size()).clear();
        }
    }

    private void save() {
        JSONArray savedScores = new JSONArray();
        for (Player player : leaderboard) {
            JSONObject entry = new JSONObject();
            try {
                entry.put(NAME, player.getPlayerName());
                // Save the colour name so the avatar survives resource ID changes.
                entry.put(AVATAR, player.getAvatarColour().name());
                entry.put(SCORE, player.getPlayerScore());
            } catch (JSONException unexpected) {
                throw new IllegalStateException("Could not encode the score", unexpected);
            }
            savedScores.put(entry);
        }
        preferences.edit().putString(SCORES_KEY, savedScores.toString()).apply();
    }
}
