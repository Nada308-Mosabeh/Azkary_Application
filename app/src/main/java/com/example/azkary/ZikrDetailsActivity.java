package com.example.azkary;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.util.HashSet;
import java.util.Set;

public class ZikrDetailsActivity extends BaseActivity {

    TextView tvZikrFull, tvCounter;
    Button btnPlus, btnReset, btnShare, btnFav, btnBackToList;

    int repeatCount = 1;
    int currentCount = 0;
    String zikrText = "";

    String prefKey = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zikr_details);

        tvZikrFull = findViewById(R.id.tvZikrFull);
        tvCounter = findViewById(R.id.tvCounter);
        btnPlus = findViewById(R.id.btnPlus);
        btnReset = findViewById(R.id.btnReset);
        btnShare = findViewById(R.id.btnShare);
        btnFav = findViewById(R.id.btnFav);
        btnBackToList = findViewById(R.id.btnBackToList);


        Intent intent = getIntent();
        zikrText = intent.getStringExtra("zikrText");
        repeatCount = intent.getIntExtra("repeatCount", 1);
        if (zikrText == null) zikrText = "";
        tvZikrFull.setText(zikrText);
        prefKey = "count_" + zikrText.hashCode();
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        currentCount = prefs.getInt(prefKey, 0);
        updateCounterText(false);

        updateFavButtonText();

        btnPlus.setOnClickListener(v -> {
            if (currentCount < repeatCount) {
                currentCount++;
                updateCounterText(true);

                if (currentCount == repeatCount) {
                    Toast.makeText(this, " تم الذكر", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnReset.setOnClickListener(v -> {
            currentCount = 0;
            updateCounterText(true);
        });

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, zikrText);
            startActivity(Intent.createChooser(shareIntent, "مشاركة الذكر عبر"));
        });

        btnFav.setOnClickListener(v -> {
            toggleFavorite();
            updateFavButtonText();
        });

        btnBackToList.setOnClickListener(v -> finish());
    }
    private void updateCounterText(boolean save) {
        tvCounter.setText(currentCount + " / " + repeatCount);
        if (save) saveCounter();
    }

    private void saveCounter() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        prefs.edit().putInt(prefKey, currentCount).apply();
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveCounter();
    }
    private String favItem() {
        return zikrText + "|||"+ repeatCount;
    }
    private void toggleFavorite() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);

        Set<String> favs = prefs.getStringSet("favorites", new HashSet<>());
        Set<String> newFavs = new HashSet<>(favs);
        if (newFavs.contains(favItem())) {
            newFavs.remove(favItem());
            Toast.makeText(this, "تمت الإزالة من المفضلة", Toast.LENGTH_SHORT).show();
        } else {
            newFavs.add(favItem());
            Toast.makeText(this, "تمت الإضافة للمفضلة ", Toast.LENGTH_SHORT).show();
        }
        prefs.edit().putStringSet("favorites", newFavs).apply();
    }
    private boolean isFavorite() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        Set<String> favs = prefs.getStringSet("favorites", new HashSet<>());
        return favs.contains(favItem());
    }
    private void updateFavButtonText() {
        if (isFavorite()) {
            btnFav.setText("إزالة من المفضلة ");
        } else {
            btnFav.setText("إضافة للمفضلة ");
        }
    }
}