package nz.ac.waikato.whackamole;

import android.app.Activity;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/** Keeps the XML content clear of the system bars while matching the reference bar colours. */
final class ScreenInsets {
    private ScreenInsets() {}

    static void apply(Activity activity) {
        WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(
                activity.getWindow(), activity.getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(false);
        controller.setAppearanceLightNavigationBars(false);
        FrameLayout content = activity.findViewById(android.R.id.content);
        View layout = content.getChildAt(0);
        View statusBar = new View(activity);
        statusBar.setBackgroundColor(activity.getColor(R.color.game_purple));
        View navigationBar = new View(activity);
        navigationBar.setBackgroundColor(Color.BLACK);

        content.addView(statusBar, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, 0, Gravity.TOP));
        content.addView(navigationBar, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, 0, Gravity.BOTTOM));

        ViewCompat.setOnApplyWindowInsetsListener(content, (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            Insets safeArea = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            layout.setPadding(safeArea.left, safeArea.top, safeArea.right, safeArea.bottom);
            setHeight(statusBar, bars.top);
            setHeight(navigationBar, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(content);
    }

    private static void setHeight(View view, int height) {
        if (view.getLayoutParams().height != height) {
            view.getLayoutParams().height = height;
            view.requestLayout();
        }
    }
}
