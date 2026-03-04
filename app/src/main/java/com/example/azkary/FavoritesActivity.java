package com.example.azkary;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FavoritesActivity extends BaseActivity {

    RecyclerView recyclerFav;
    Button btnBackFav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);
        applyTheme();


        recyclerFav = findViewById(R.id.recyclerFav);
        btnBackFav = findViewById(R.id.btnBackFav);

        recyclerFav.setLayoutManager(new LinearLayoutManager(this));

        loadFavorites();

        btnBackFav.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }
    private void loadFavorites() {
        SharedPreferences prefs = getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);
        Set<String> favs = prefs.getStringSet("favorites", new HashSet<>());
        List<Zikr> list = new ArrayList<>();
        for (String item : favs) {
            String[] parts = item.split("\\|\\|\\|");
            if (parts.length == 2) {
                String text = parts[0];
                int repeat = 1;
                try {
                    repeat = Integer.parseInt(parts[1]);
                } catch (Exception e) {
                    repeat = 1;
                }
                list.add(new Zikr(text, repeat));
            }
        }
        if (list.isEmpty()) {
            Toast.makeText(this, "لا يوجد مفضلة حالياً", Toast.LENGTH_SHORT).show();
        }
        ZikrAdapter adapter = new ZikrAdapter(this, list);
        recyclerFav.setAdapter(adapter);
    }
}