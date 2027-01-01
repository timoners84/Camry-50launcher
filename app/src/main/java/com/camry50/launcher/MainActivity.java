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

    int silver = Color.rgb(190,195,202);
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

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        d.setStroke(1, silver);
        return d;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setPadding(24,20,24,20);
        root.setBackgroundColor(Color.rgb(15,17,20));

        LinearLayout left = new LinearLayout(this);
        left.setOrientation(LinearLayout.VERTICAL);
        left.setGravity(Gravity.CENTER);
        left.setBackground(bg(Color.rgb(27,30,35),20));
        left.setPadding(15,15,15,15);

        clock = new TextView(this);
        clock.setTextColor(white);
        clock.setTextSize(48);
        clock.setTypeface(null,Typeface.BOLD);
        clock.setGravity(Gravity.CENTER);

        date = new TextView(this);
        date.setTextColor(silver);
        date.setTextSize(14);
        date.setGravity(Gravity.CENTER);

        TextView brand = new TextView(this);
        brand.setText("TOYOTA");
        brand.setTextColor(silver);
        brand.setTextSize(24);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0,35,0,5);

        TextView model = new TextView(this);
        model.setText("CAMRY 50");
        model.setTextColor(white);
        model.setTextSize(25);
        model.setTypeface(null,Typeface.BOLD);
        model.setGravity(Gravity.CENTER);

        left.addView(clock);
        left.addView(date);
        left.addView(brand);
        left.addView(model);

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(0,-1,1);

        root.addView(left,lp);

        LinearLayout right = new LinearLayout(this);
        right.setOrientation(LinearLayout.VERTICAL);
        right.setPadding(20,0,0,0);

        TextView title = new TextView(this);
        title.setText("LUXURY EDITION");
        title.setTextColor(silver);
        title.setTextSize(22);
        title.setTypeface(null,Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        right.addView(title);

        addButton(right,"NAVIGATION","nav");
        addButton(right,"MUSIC","music");
        addButton(right,"SETTINGS","settings");

        TextView footer = new TextView(this);
        footer.setText("CAMRY XV50  |  LE");
        footer.setTextColor(silver);
        footer.setTextSize(13);
        footer.setGravity(Gravity.CENTER);
        right.addView(footer);

        root.addView(right,
            new LinearLayout.LayoutParams(0,-1,1.2f));

        setContentView(root);
        timer.run();
    }

    void addButton(LinearLayout layout,
                   String name, String action) {

        Button button = new Button(this);
        button.setText(name);
        button.setTextColor(white);
        button.setTextSize(19);
        button.setBackground(bg(
            Color.rgb(42,46,53),18));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,0,1);

        p.setMargins(0,12,0,12);
        layout.addView(button,p);

        button.setOnClickListener(v -> {
            try {
                Intent i;

                if(action.equals("settings")) {
                    i = new Intent(
                        android.provider.Settings.ACTION_SETTINGS);
                } else if(action.equals("music")) {
                    i = new Intent(
                        Intent.makeMainSelectorActivity(
                        Intent.ACTION_MAIN,
                        Intent.CATEGORY_APP_MUSIC));
                } else {
                    i = new Intent(Intent.ACTION_VIEW,
                        android.net.Uri.parse(
                        "geo:0,0?q="));
                }

                startActivity(i);

            } catch(Exception e) {
                Toast.makeText(this,
                    "Application unavailable",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(timer);
        super.onDestroy();
    }
}
