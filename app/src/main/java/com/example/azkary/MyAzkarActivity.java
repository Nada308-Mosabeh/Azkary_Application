package com.example.azkary;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAzkarActivity extends BaseActivity {

    private RecyclerView recyclerView;
    private Button btnAdd;
    private EditText etSearch;
    private TextView tvEmpty;

    private DatabaseHelper databaseHelper;

    private final ArrayList<CustomZikr> allAzkarList = new ArrayList<>();
    private final ArrayList<CustomZikr> displayedAzkarList = new ArrayList<>();

    private CustomZikrAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_azkar);

        applyTheme();

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (view, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    view.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);
        etSearch = findViewById(R.id.etSearch);
        tvEmpty = findViewById(R.id.tvEmpty);

        databaseHelper = new DatabaseHelper(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CustomZikrAdapter(this, displayedAzkarList);
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MyAzkarActivity.this,
                    AddZikrActivity.class
            );

            startActivity(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence text,
                    int start,
                    int count,
                    int after
            ) {
            }

            @Override
            public void onTextChanged(
                    CharSequence text,
                    int start,
                    int before,
                    int count
            ) {
                filterAzkar(text.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
    }

    private void loadData() {

        allAzkarList.clear();

        Cursor cursor = databaseHelper.getAllAzkar();

        int idIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_ID);
        int titleIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_TITLE);
        int contentIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_CONTENT);
        int repeatIndex = cursor.getColumnIndex(
                DatabaseHelper.COLUMN_REPEAT_COUNT
        );

        while (cursor.moveToNext()) {

            int id = cursor.getInt(idIndex);
            String title = cursor.getString(titleIndex);
            String content = cursor.getString(contentIndex);
            int repeat = cursor.getInt(repeatIndex);

            allAzkarList.add(
                    new CustomZikr(
                            id,
                            title,
                            content,
                            repeat
                    )
            );
        }

        cursor.close();

        filterAzkar(etSearch.getText().toString());
    }

    private void filterAzkar(String searchText) {

        displayedAzkarList.clear();

        String query = searchText.trim().toLowerCase();

        if (query.isEmpty()) {
            displayedAzkarList.addAll(allAzkarList);
        } else {

            for (CustomZikr zikr : allAzkarList) {

                String title = zikr.getTitle().toLowerCase();
                String content = zikr.getContent().toLowerCase();
                String repeat = String.valueOf(zikr.getRepeatCount());

                if (title.contains(query)
                        || content.contains(query)
                        || repeat.contains(query)) {

                    displayedAzkarList.add(zikr);
                }
            }
        }

        adapter.notifyDataSetChanged();
        updateEmptyMessage(query);
    }

    private void updateEmptyMessage(String query) {

        if (displayedAzkarList.isEmpty()) {

            recyclerView.setVisibility(View.GONE);
            tvEmpty.setVisibility(View.VISIBLE);

            if (allAzkarList.isEmpty()) {
                tvEmpty.setText("There are no specific supplications yet.");
            } else if (!query.isEmpty()) {
                tvEmpty.setText("No results matched the search.");
            }

        } else {

            recyclerView.setVisibility(View.VISIBLE);
            tvEmpty.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        applyTheme();
        loadData();
    }
}