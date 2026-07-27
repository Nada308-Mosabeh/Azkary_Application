package com.example.azkary;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class SettingsActivity extends BaseActivity {

    private Switch switchDarkMode;
    private Button btnBackHome;
    private Button btnProfile;
    private Button btnAbout;
    private Button btnLogout;
    private TextView tvSettingsTitle;
    private TextView tvMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        btnBackHome = findViewById(R.id.btnBackHome);
        btnProfile = findViewById(R.id.btnProfile);
        btnAbout = findViewById(R.id.btnAbout);
        btnLogout = findViewById(R.id.btnLogout);
        tvSettingsTitle = findViewById(R.id.tvSettingsTitle);
        tvMode = findViewById(R.id.tvMode);

        SharedPreferences prefs =
                getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);

        boolean isDark = prefs.getBoolean("darkMode", false);

        switchDarkMode.setChecked(isDark);
        applyThemeToSettings(isDark);
        applyTextColors(isDark);

        switchDarkMode.setOnCheckedChangeListener((buttonView, checked) -> {

            prefs.edit()
                    .putBoolean("darkMode", checked)
                    .apply();

            applyThemeToSettings(checked);
            applyTextColors(checked);

            Toast.makeText(
                    SettingsActivity.this,
                    "تم تغيير الوضع",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SettingsActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
        });

        btnAbout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SettingsActivity.this,
                    AboutActivity.class
            );

            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {

            FirebaseAuth.getInstance().signOut();

            Intent intent = new Intent(
                    SettingsActivity.this,
                    LoginActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });

        btnBackHome.setOnClickListener(v -> finish());
    }

    private void applyThemeToSettings(boolean isDark) {

        View root = findViewById(R.id.settingsRoot);

        if (root != null) {
            root.setBackgroundResource(
                    isDark
                            ? R.drawable.bg_screen_dark
                            : R.drawable.bg_screen
            );
        }
    }

    private void applyTextColors(boolean isDark) {

        int textColor =
                isDark ? 0xFFFFFFFF : 0xFF000000;

        tvSettingsTitle.setTextColor(textColor);
        tvMode.setTextColor(textColor);
        switchDarkMode.setTextColor(textColor);
    }
}