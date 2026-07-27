package com.example.azkary;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

public class HomeActivity extends BaseActivity {

    Button btnMorning, btnEvening, btnSleep,
            btnSebha, btnFav,
            btnMyAzkar,
            btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        applyTheme();

        btnMorning = findViewById(R.id.btnMorning);
        btnEvening = findViewById(R.id.btnEvening);
        btnSleep = findViewById(R.id.btnSleep);
        btnSebha = findViewById(R.id.btnSebha);
        btnFav = findViewById(R.id.btnFav);
        btnMyAzkar = findViewById(R.id.btnMyAzkar);
        btnSettings = findViewById(R.id.btnSettings);
        btnMorning.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, CategoryActivity.class);
                intent.putExtra("category", "morning");
                startActivity(intent);
            }
        });

        btnEvening.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, CategoryActivity.class);
                intent.putExtra("category", "evening");
                startActivity(intent);
            }
        });
        btnSleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, CategoryActivity.class);
                intent.putExtra("category", "sleep");
                startActivity(intent);
            }
        });
        btnSebha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this,SebhaActivity.class);
                startActivity(intent);
            }
        });
        btnFav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this,FavoritesActivity.class);
                startActivity(intent);
            }
        });
        btnMyAzkar.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            MyAzkarActivity.class
                    );

            startActivity(intent);

        });
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}