package com.example.azkary;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class SebhaActivity extends BaseActivity {
    TextView tvSebhaText, tvSebhaCount;
    Button btnPlusSebha, btnChangeZikr, btnResetSebha, btnBackHomeSebha;
    int count = 0;
    int zikrIndex = 0;
    String[] azkar = {"سبحان الله", "الحمد لله", "الله أكبر", "لا إله إلا الله"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sebha);
        applyTheme();
        tvSebhaText = findViewById(R.id.tvSebhaText);
        tvSebhaCount = findViewById(R.id.tvSebhaCount);
        btnPlusSebha = findViewById(R.id.btnPlusSebha);
        btnChangeZikr = findViewById(R.id.btnChangeZikr);
        btnResetSebha = findViewById(R.id.btnResetSebha);
        btnBackHomeSebha = findViewById(R.id.btnBackHomeSebha);
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        count = prefs.getInt("sebhaCount", 0);
        zikrIndex = prefs.getInt("sebhaZikrIndex", 0);
        tvSebhaText.setText(azkar[zikrIndex]);
        tvSebhaCount.setText(String.valueOf(count));

        btnPlusSebha.setOnClickListener(v -> {
            count++;
            tvSebhaCount.setText(String.valueOf(count));
            saveSebha();
        });

        btnChangeZikr.setOnClickListener(v -> {
            zikrIndex++;
            if (zikrIndex >= azkar.length) zikrIndex = 0;

            tvSebhaText.setText(azkar[zikrIndex]);
            saveSebha();
        });

        btnResetSebha.setOnClickListener(v -> {
            count = 0;
            tvSebhaCount.setText(String.valueOf(count));
            saveSebha();
        });
        btnBackHomeSebha.setOnClickListener(v -> finish());
    }
    private void saveSebha() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        prefs.edit()
                .putInt("sebhaCount", count)
                .putInt("sebhaZikrIndex", zikrIndex)
                .apply();
    }
    @Override
    protected void onPause() {
        super.onPause();
        saveSebha();
    }
}