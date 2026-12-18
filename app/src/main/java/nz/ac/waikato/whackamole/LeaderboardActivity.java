package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public final class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        ScreenInsets.apply(this);
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.load(this);
        LinearLayout entries = findViewById(R.id.leaderboard_entries);
        for (Player player : leaderboard.getLeaderboard()) {
            View row = getLayoutInflater().inflate(R.layout.leaderboard_row, entries, false);
            ImageView avatar = row.findViewById(R.id.iv_leaderboard_avatar);
            TextView name = row.findViewById(R.id.tv_leaderboard_name);
            TextView score = row.findViewById(R.id.tv_leaderboard_score);
            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.leaderboard_name, player.getPlayerName()));
            score.setText(getString(R.string.leaderboard_points, player.getPlayerScore()));
            entries.addView(row);
        }
    }
}
