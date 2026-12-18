package nz.ac.waikato.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public final class PlayerActivity extends AppCompatActivity {
    static final String EXTRA_SCORE = "nz.ac.waikato.whackamole.SCORE";
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        ScreenInsets.apply(this);
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        TextView playerScore = findViewById(R.id.tv_playerscore);
        playerScore.setText(getString(R.string.score_format, finalScore));
    }

    public void onClickSubmit(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
