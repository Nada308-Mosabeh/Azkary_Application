package com.example.azkary;


import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    protected void applyTheme() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);

        ViewGroup content = findViewById(android.R.id.content);

        if (content != null && content.getChildCount() > 0) {
            View rootLayout = content.getChildAt(0);

            rootLayout.setBackgroundResource(
                    isDark ?
                            R.drawable.bg_screen_dark :
                            R.drawable.bg_screen
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        applyTheme();
    }
}