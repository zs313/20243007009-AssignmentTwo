package nz.ac.waikato.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public final class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1_000L;
    private static final long GAME_DURATION = 30_000L;
    private static final int NO_MOLE = -1;
    private static final String STATE_SCORE = "game.score";
    private static final String STATE_END_TIME = "game.end_time";
    private static final String STATE_MOLE = "game.mole";
    private static final String STATE_MOLE_TIME = "game.mole_time";

    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private final Runnable moleRunnable = this::runMoleTurn;
    private final Random random = new Random();
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Context context;
    private CountDownTimer gameTimer;
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = NO_MOLE;
    private boolean isGameRunning;
    private long endTime;
    private long nextMoleTime;

    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        scoreTextView = scoreText;
        timerTextView = timerText;
        for (int index = 0; index < moleViews.size(); index++) {
            Mole mole = new Mole(index, moleViews.get(index));
            mole.getImageView().setOnClickListener(view -> whack(mole));
            moles.add(mole);
        }
    }

    public void startGame() {
        if (isGameRunning) {
            return;
        }
        long now = SystemClock.elapsedRealtime();
        if (endTime == 0) {
            endTime = now + GAME_DURATION;
            nextMoleTime = now;
        }
        isGameRunning = true;
        updateScoreText();
        startTimer();
        if (isGameRunning) {
            startMoleLoop();
        }
    }

    public void startTimer() {
        long remaining = endTime - SystemClock.elapsedRealtime();
        if (remaining <= 0) {
            finishGame();
            return;
        }
        updateTimerText(remaining);
        gameTimer = new CountDownTimer(remaining, 1_000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                updateTimerText(millisUntilFinished);
            }

            @Override
            public void onFinish() {
                finishGame();
            }
        }.start();
    }

    void pauseGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    void saveState(Bundle outState) {
        outState.putInt(STATE_SCORE, currentScore);
        outState.putLong(STATE_END_TIME, endTime);
        outState.putInt(STATE_MOLE, currentMoleIndex);
        outState.putLong(STATE_MOLE_TIME, nextMoleTime);
    }

    void restoreState(Bundle savedState) {
        // Absolute times keep the same round and deadline across Activity recreation.
        currentScore = savedState.getInt(STATE_SCORE);
        endTime = savedState.getLong(STATE_END_TIME);
        nextMoleTime = savedState.getLong(STATE_MOLE_TIME);
        int previousMole = savedState.getInt(STATE_MOLE, NO_MOLE);
        if (previousMole != NO_MOLE && nextMoleTime > SystemClock.elapsedRealtime()) {
            showMole(previousMole);
        }
    }

    private void startMoleLoop() {
        long delay = nextMoleTime - SystemClock.elapsedRealtime();
        moleHandler.postDelayed(moleRunnable, Math.max(0L, delay));
    }

    private void runMoleTurn() {
        long now = SystemClock.elapsedRealtime();
        if (!isGameRunning || now >= endTime) {
            return;
        }
        showMole(random.nextInt(moles.size()));
        nextMoleTime = now + MOLE_DISPLAY_TIME;
        moleHandler.postDelayed(moleRunnable, MOLE_DISPLAY_TIME);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    private void showMole(int index) {
        hideMole();
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != NO_MOLE) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = NO_MOLE;
        }
    }

    private void whack(Mole mole) {
        long now = SystemClock.elapsedRealtime();
        if (isGameRunning && now < endTime && now < nextMoleTime && mole.isVisible()) {
            currentScore++;
            // Consume this appearance immediately so repeated taps cannot score again.
            hideMole();
            updateScoreText();
        }
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    private void updateTimerText(long remainingMillis) {
        timeRemaining = (int) ((remainingMillis + 999L) / 1_000L);
        timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
    }

    private void finishGame() {
        pauseGame();
        hideMole();
        updateTimerText(0);
        Intent results = new Intent(context, PlayerActivity.class);
        results.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
        context.startActivity(results);
        // Remove the completed game before Back can target it during the transition.
        if (context instanceof Activity activity) {
            activity.finish();
        }
    }
}
