
package com.camry50.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.GridLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    private LinearLayout root;
    private TextView clock, date;
    private Handler handler = new Handler();

    private int blue = Color.rgb(40, 155, 230);
    private int white = Color.WHITE;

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
        root.setPadding(28, 16, 28, 18);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(28, 32, 38), Color.BLACK}
        );
        root.setBackground(bg);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView brand = text("TOYOTA", 19, blue, true);
        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));

        TextView model = text("CAMRY 50  |  LE", 17, white, true);
        model.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        header.addView(model);

        root.addView(header);

        clock = text("--:--", 58, white, true);
        clock.setGravity(Gravity.CENTER);
        root.addView(clock);

        date = text("", 17, Color.LTGRAY, false);
        date.setGravity(Gravity.CENTER);
        root.addView(date);

        TextView car = text("CAMRY", 37, Color.rgb(185, 195, 205), true);
        car.setGravity(Gravity.CENTER);
        car.setLetterSpacing(0.18f);

        LinearLayout.LayoutParams carParams =
            new LinearLayout.LayoutParams(-1, 0, 1);
        carParams.topMargin = 5;
        root.addView(car, carParams);

        TextView line = text("━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 13, blue, false);
        line.setGravity(Gravity.CENTER);
        root.addView(line);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        grid.setRowCount(2);
        grid.setUseDefaultMargins(true);

        addTile(grid, "🧭", "НАВИГАЦИЯ", "nav");
        addTile(grid, "♫", "МУЗЫКА", "music");
        addTile(grid, "ᛒ", "BLUETOOTH", "bluetooth");
        addTile(grid, "▶", "ВИДЕО", "video");
        addTile(grid, "☎", "ТЕЛЕФОН", "phone");
        addTile(grid, "⚙", "НАСТРОЙКИ", "settings");

        LinearLayout.LayoutParams gridParams =
            new LinearLayout.LayoutParams(-1, 0, 2);
        root.addView(grid, gridParams);

        TextView footer = text("TOYOTA CAMRY 50  •  DRIVE IN STYLE",
                               11, Color.GRAY, true);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);

        setContentView(root);
        updateClock();
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void addTile(GridLayout grid, String symbol,
                         String title, String action) {

        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(8, 8, 8, 8);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(Color.rgb(35, 40, 47));
        shape.setCornerRadius(16);
        shape.setStroke(2, Color.rgb(55, 105, 140));
        tile.setBackground(shape);

        TextView icon = text(symbol, 29, blue, true);
        icon.setGravity(Gravity.CENTER);
        tile.addView(icon);

        TextView label = text(title, 12, white, true);
        label.setGravity(Gravity.CENTER);
        tile.addView(label);

        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = 0;
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.setMargins(7, 5, 7, 5);
        grid.addView(tile, params);

        tile.setOnClickListener(v -> openApp(action));
    }

    private void openApp(String action) {
        Intent intent = null;

        try {
            switch (action) {
                case "nav":
                    intent = new Intent(Intent.ACTION_VIEW,
                        android.net.Uri.parse("google.navigation:q="));
                    break;

                case "music":
                    intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory(Intent.CATEGORY_APP_MUSIC);
                    break;

                case "bluetooth":
                    intent = new Intent(
                        android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
                    break;

                case "video":
                    intent = new Intent(Intent.ACTION_GET_CONTENT);
                    intent.setType("video/*");
                    break;

                case "phone":
                    intent = new Intent(Intent.ACTION_DIAL);
                    break;

                case "settings":
                    intent = new Intent(
                        android.provider.Settings.ACTION_SETTINGS);
                    break;
            }

            if (intent != null) {
                startActivity(intent);
            }
        } catch (Exception e) {
            try {
                startActivity(new Intent(
                    android.provider.Settings.ACTION_SETTINGS));
            } catch (Exception ignored) {}
        }
    }

    private void updateClock() {
        String time = new SimpleDateFormat(
            "HH:mm", Locale.getDefault()).format(new Date());

        String today = new SimpleDateFormat(
            "EEEE, dd MMMM yyyy", Locale.getDefault()).format(new Date());

        clock.setText(time);
        date.setText(today);

        handler.postDelayed(this::updateClock, 1000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
