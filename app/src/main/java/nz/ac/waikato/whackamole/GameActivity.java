package nz.ac.waikato.whackamole;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public final class GameActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        ScreenInsets.apply(this);
    }
}
