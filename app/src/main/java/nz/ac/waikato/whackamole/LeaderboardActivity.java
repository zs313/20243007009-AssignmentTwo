package nz.ac.waikato.whackamole;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public final class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        ScreenInsets.apply(this);
    }
}
