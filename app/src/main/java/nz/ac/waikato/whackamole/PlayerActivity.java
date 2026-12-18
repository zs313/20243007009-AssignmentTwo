package nz.ac.waikato.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public final class PlayerActivity extends AppCompatActivity {
    static final String EXTRA_SCORE = "nz.ac.waikato.whackamole.SCORE";
    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        ScreenInsets.apply(this);
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
        leaderboardInstance = Leaderboard.getInstance();
        leaderboardInstance.load(this);
    }

    public void onClickSubmit(View view) {
        String name = et_playername.getText().toString().trim();
        if (name.isEmpty()) {
            et_playername.setError(getString(R.string.name_required));
            et_playername.requestFocus();
            return;
        }

        AvatarColour avatar = AvatarColour.fromOption(rg_avatar.getCheckedRadioButtonId());
        if (avatar == null) {
            Toast.makeText(this, R.string.avatar_required, Toast.LENGTH_SHORT).show();
            rg_avatar.getChildAt(0).requestFocus();
            return;
        }

        view.setEnabled(false);
        leaderboardInstance.updateLeaderboard(avatar.createPlayer(getApplicationContext(),
                name, finalScore));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
