
package com.camry50.launcher;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView clock, date;
    Handler handler = new Handler();

    int silver = Color.rgb(190, 198, 210);
    int blue = Color.rgb(40, 145, 255);
    int white = Color.WHITE;

    Runnable timer = new Runnable() {
        public void run() {
            clock.setText(new SimpleDateFormat(
                "HH:mm", Locale.getDefault()).format(new Date()));

            date.setText(new SimpleDateFormat(
                "EEEE, dd MMMM yyyy",
                Locale.getDefault()).format(new Date()));

            handler.postDelayed(this, 1000);
        }
    };

    int dp(float value) {
        return (int)(value * getResources()
            .getDisplayMetrics().density + 0.5f);
    }

    GradientDrawable panel(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), silver);
        return d;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setPadding(dp(18), dp(16), dp(18), dp(16));
        root.setBackgroundColor(Color.rgb(12, 15, 20));

        // LEFT PANEL

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.setGravity(Gravity.CENTER);
        left.setPadding(dp(12), dp(12), dp(12), dp(12));
        left.setBackground(panel(Color.rgb(25, 30, 38), 22));

        clock = new TextView(this);
        clock.setTextColor(white);
        clock.setTextSize(62);
        clock.setTypeface(null, Typeface.BOLD);
        clock.setGravity(Gravity.CENTER);

        date = new TextView(this);
        date.setTextColor(silver);
        date.setTextSize(15);
        date.setGravity(Gravity.CENTER);

        TextView brand = new TextView(this);
        brand.setText("TOYOTA");
        brand.setTextColor(silver);
        brand.setTextSize(23);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0, dp(20), 0, dp(4));

        TextView car = new TextView(this);
        car.setText("🚘");
        car.setTextSize(65);
        car.setGravity(Gravity.CENTER);

        TextView model = new TextView(this);
        model.setText("CAMRY XV50");
        model.setTextColor(white);
        model.setTextSize(27);
        model.setTypeface(null, Typeface.BOLD);
        model.setGravity(Gravity.CENTER);

        TextView edition = new TextView(this);
        edition.setText("PREMIUM  |  LE");
        edition.setTextColor(blue);
        edition.setTextSize(14);
        edition.setGravity(Gravity.CENTER);

        left.addView(clock);
        left.addView(date);
        left.addView(brand);
        left.addView(car);
        left.addView(model);
        left.addView(edition);

        root.addView(left,
            new LinearLayout.LayoutParams(0, -1, 0.9f));

        // RIGHT PANEL

        LinearLayout right = new LinearLayout(this);
        right.setOrientation(LinearLayout.VERTICAL);
        right.setPadding(dp(18), 0, 0, 0);

        TextView title = new TextView(this);
        title.setText("CAMRY 50 PREMIUM");
        title.setTextColor(white);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        right.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("MULTIMEDIA SYSTEM");
        subtitle.setTextColor(blue);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);
        right.addView(subtitle);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        grid.setRowCount(3);

        String[] names = {
            "NAVIGATION", "MUSIC",
            "BLUETOOTH", "VIDEO",
            "PHONE", "SETTINGS"
        };

        String[] icons = {
            "📍", "♫", "ᛒ", "▶", "☎", "⚙"
        };

        String[] actions = {
            "nav", "music", "bluetooth",
            "video", "phone", "settings"
        };

        for (int i = 0; i < names.length; i++) {
            addTile(grid, names[i], icons[i], actions[i]);
        }

        LinearLayout.LayoutParams gridParams =
            new LinearLayout.LayoutParams(-1, 0, 1);

        gridParams.topMargin = dp(12);
        gridParams.bottomMargin = dp(8);

        right.addView(grid, gridParams);

        TextView footer = new TextView(this);
        footer.setText("TOYOTA CAMRY XV50  |  2012");
        footer.setTextColor(silver);
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        right.addView(footer);

        root.addView(right,
            new LinearLayout.LayoutParams(0, -1, 1.1f));

        setContentView(root);
        timer.run();
    }

    void addTile(GridLayout grid, String name,
                 String icon, String action) {

        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setBackground(panel(Color.rgb(35, 43, 54), 16));
        tile.setClickable(true);
        tile.setFocusable(true);

        TextView symbol = new TextView(this);
        symbol.setText(icon);
        symbol.setTextSize(29);
        symbol.setTextColor(blue);
        symbol.setGravity(Gravity.CENTER);

        TextView label = new TextView(this);
        label.setText(name);
        label.setTextColor(white);
        label.setTextSize(15);
        label.setTypeface(null, Typeface.BOLD);
        label.setGravity(Gravity.CENTER);

        tile.addView(symbol);
        tile.addView(label);

        GridLayout.LayoutParams p =
            new GridLayout.LayoutParams();

        p.width = 0;
        p.height = 0;
        p.columnSpec = GridLayout.spec(
            GridLayout.UNDEFINED, 1f);
        p.rowSpec = GridLayout.spec(
            GridLayout.UNDEFINED, 1f);

        p.setMargins(dp(5), dp(5), dp(5), dp(5));

        grid.addView(tile, p);

        tile.setOnClickListener(v -> openApp(action));
    }

    void openApp(String action) {
        try {
            Intent i;

            switch(action) {
                case "nav":
                    i = new Intent(Intent.ACTION_VIEW,
                        android.net.Uri.parse("geo:0,0?q=Navigation"));
                    break;

                case "music":
                    i = Intent.makeMainSelectorActivity(
                        Intent.ACTION_MAIN,
                        Intent.CATEGORY_APP_MUSIC);
                    break;

                case "video":
                    i = Intent.makeMainSelectorActivity(
                        Intent.ACTION_MAIN,
                        Intent.CATEGORY_APP_VIDEO);
                    break;

                case "bluetooth":
                    i = new Intent(
                        android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
                    break;

                case "phone":
                    i = new Intent(Intent.ACTION_DIAL);
                    break;

                default:
                    i = new Intent(
                        android.provider.Settings.ACTION_SETTINGS);
                    break;
            }

            startActivity(i);

        } catch(Exception e) {
            Toast.makeText(this,
                "Application unavailable",
                Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(timer);
        super.onDestroy();
    }
}
