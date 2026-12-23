package com.mivpn.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(8, 10, 17);
    private final int CYAN = Color.rgb(32, 225, 225);
    private final int WHITE = Color.rgb(240, 245, 250);
    private final int GRAY = Color.rgb(150, 160, 175);

    private TextView status;
    private Button connectButton;
    private boolean connected = false;

    private GradientDrawable shape(int color, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(35);
        d.setStroke(2, stroke);
        return d;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        return t;
    }

    private LinearLayout.LayoutParams params(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    private TextView card(String title, String subtitle) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(16, 16, 16, 16);
        box.setBackground(shape(Color.rgb(20, 23, 33),
                Color.rgb(48, 65, 77)));

        TextView a = text(title, 17, WHITE);
        TextView b = text(subtitle, 13, GRAY);

        box.addView(a, params(-1, -2));
        LinearLayout.LayoutParams bp = params(-1, -2);
        bp.topMargin = 8;
        box.addView(b, bp);

        TextView result = text("", 1, WHITE);
        result.setVisibility(View.GONE);
        return a;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(22, 24, 22, 18);
        root.setBackgroundColor(BG);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView logo = text("◈", 34, CYAN);
        header.addView(logo, params(55, 55));

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setGravity(Gravity.CENTER_VERTICAL);

        TextView name = text("MiVPN", 28, WHITE);
        name.setGravity(Gravity.CENTER_VERTICAL | Gravity.LEFT);

        TextView caption = text("SECURE CONNECTION", 10, CYAN);
        caption.setGravity(Gravity.CENTER_VERTICAL | Gravity.LEFT);

        titles.addView(name);
        titles.addView(caption);

        header.addView(titles,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView settings = text("⚙", 27, WHITE);
        header.addView(settings, params(45, 50));

        root.addView(header, params(-1, 65
