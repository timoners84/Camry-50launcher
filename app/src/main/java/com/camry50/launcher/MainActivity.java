package com.camry50.launcher;

import android.app.*;
import android.content.Intent;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView clock, date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(35, 20, 35, 20);
        root.setBackgroundColor(Color.rgb(20, 23, 28));

        clock = new TextView(this);
        clock.setTextColor(Color.WHITE);
        clock.setTextSize(46);
        clock.setGravity(Gravity.CENTER);

        date = new TextView(this);
        date.setTextColor(Color.LTGRAY);
        date.setTextSize(17);
        date.setGravity(Gravity.CENTER);

        root.addView(clock);
        root.addView(date);

        TextView title = new TextView(this);
        title.setText("TOYOTA CAMRY 50");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 25, 0, 25);
        root.addView(title);

        addButton("НАВИГАЦИЯ", "geo:0,0?q=");
        addButton("МУЗЫКА", "music");
        addButton("НАСТРОЙКИ", "settings");

        setContentView(root);

        updateClock();
    }

    void updateClock() {
        clock.setText(new SimpleDateFormat(
            "HH:mm", Locale.getDefault()).format(new Date()));

        date.setText(new SimpleDateFormat(
            "EEEE, dd MMMM yyyy", Locale.getDefault())
            .format(new Date()));
    }

    void addButton(String name, String action) {
        Button button = new Button(this);
        button.setText(name);
        button.setTextSize(18);

        root.addView(button, new LinearLayout.LayoutParams(
            -1, 75));

        button.setOnClickListener(v -> {
            try {
                if (action.equals("settings")) {
                    startActivity(new Intent(
                        android.provider.Settings.ACTION_SETTINGS));
                } else if (action.equals("music")) {
                    startActivity(new Intent(
                        android.content.Intent.ACTION_MAIN)
                        .addCategory(
                        android.content.Intent.CATEGORY_APP_MUSIC));
                } else {
                    startActivity(new Intent(
                        android.content.Intent.ACTION_VIEW,
                        android.net.Uri.parse(action)));
                }
            } catch (Exception e) {
                Toast.makeText(this,
                    "Приложение не найдено",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }
}
