package es.examrush.android;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private static final long SPLASH_DURATION_MS = 600L;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout page = Ui.page(this);
        page.setGravity(Gravity.CENTER);
        page.addView(Ui.text(this, "Exam Rush"));
        page.addView(Ui.text(this, "Preparando tu partida…"));
        page.addView(new ProgressBar(this));
        setContentView(page);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (isFinishing() || isDestroyed()) return;
            Class<?> destination = SessionStore.hasSavedPlayer(this)
                    ? StoreActivity.class
                    : MainActivity.class;
            startActivity(new Intent(this, destination));
            finish();
        }, SPLASH_DURATION_MS);
    }
}
