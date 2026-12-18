package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public final class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        ScreenInsets.apply(this);
        Leaderboard leaderboard = Leaderboard.getInstance();
        leaderboard.load(this);
        ListView entries = findViewById(R.id.leaderboard_entries);
        entries.setEmptyView(findViewById(R.id.leaderboard_empty));
        entries.setAdapter(new LeaderboardAdapter(this, leaderboard.getLeaderboard()));
    }
}
