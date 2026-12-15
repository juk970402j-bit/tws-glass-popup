package com.peter.twspopup;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PopupActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            getWindow().setBackgroundBlurRadius(60);
        }

        LinearLayout root = new LinearLayout(this);
        root.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        root.setPadding(48, 0, 48, 110);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER_HORIZONTAL);
        card.setPadding(48, 44, 48, 48);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor("#38FFFFFF"));
        bg.setCornerRadius(76f);
        bg.setStroke(3, Color.parseColor("#66FFFFFF"));
        card.setBackground(bg);

        String bat = getIntent().getStringExtra("bat");
        TextView title = new TextView(this);
        title.setText("vivo TWS 5 Pro  ·  " + (bat != null ? bat + "%" : "已連線"));
        title.setTextColor(Color.WHITE);
        title.setTextSize(16f);
        title.setGravity(Gravity.CENTER);
        card.addView(title);

        ImageView img = new ImageView(this);
        img.setImageResource(R.drawable.tws5pro);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(420, 320);
        lp.topMargin = 24;
        card.addView(img, lp);

        root.addView(card, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(root);

        card.setTranslationY(120f);
        card.setAlpha(0f);
        card.animate().translationY(0f).alpha(1f).setDuration(480)
            .setInterpolator(new OvershootInterpolator(1.2f)).start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            card.animate().translationY(80f).alpha(0f).setDuration(280).withEndAction(() -> {
                finish();
                overridePendingTransition(0, 0);
            }).start();
        }, 3200);
    }
}
