package com.example.azkary;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class SettingsActivity extends BaseActivity {
    Switch switchDarkMode;
    Button btnBackHome;
    TextView tvSettingsTitle, tvMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        btnBackHome = findViewById(R.id.btnBackHome);
        tvSettingsTitle = findViewById(R.id.tvSettingsTitle);
        tvMode = findViewById(R.id.tvMode);
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);

        switchDarkMode.setChecked(isDark);
        applyThemeToSettings(isDark);
        applyTextColors(isDark);

        switchDarkMode.setOnCheckedChangeListener((buttonView, checked) -> {
            prefs.edit().putBoolean("darkMode", checked).apply();
            applyThemeToSettings(checked);
            applyTextColors(checked);
            Toast.makeText(this, "تم تغيير الوضع ", Toast.LENGTH_SHORT).show();
        });
        btnBackHome.setOnClickListener(v -> finish());
    }
    private void applyThemeToSettings(boolean isDark) {
        View root = findViewById(R.id.settingsRoot);
        if (root != null) {
            root.setBackgroundResource(isDark ? R.drawable.bg_screen_dark : R.drawable.bg_screen);
        }
    }
    private void applyTextColors(boolean isDark) {
        int textColor = isDark ? 0xFFFFFFFF : 0xFF000000;
        if (tvSettingsTitle != null) tvSettingsTitle.setTextColor(textColor);
        if (tvMode != null) tvMode.setTextColor(textColor);
        if (switchDarkMode != null) switchDarkMode.setTextColor(textColor);
    }
}