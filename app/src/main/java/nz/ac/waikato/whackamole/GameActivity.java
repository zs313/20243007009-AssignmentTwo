package nz.ac.waikato.whackamole;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public final class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        ScreenInsets.apply(this);

        int[] holeIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>(holeIds.length);
        for (int id : holeIds) {
            moleViews.add(findViewById(id));
        }
        gameLogic = new GameLogic(this, moleViews,
                findViewById(R.id.tv_score_text), findViewById(R.id.tv_timer_text));
        if (savedInstanceState != null) {
            gameLogic.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        gameLogic.startGame();
    }

    @Override
    protected void onStop() {
        gameLogic.pauseGame();
        super.onStop();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        gameLogic.saveState(outState);
    }
}
