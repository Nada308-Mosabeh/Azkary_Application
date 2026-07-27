package com.example.azkary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddZikrActivity extends BaseActivity {

    private EditText etTitle;
    private EditText etContent;
    private EditText etRepeat;
    private Button btnSave;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_zikr);

        applyTheme();

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        etRepeat = findViewById(R.id.etRepeat);
        btnSave = findViewById(R.id.btnSave);

        databaseHelper = new DatabaseHelper(this);

        btnSave.setOnClickListener(v -> {

            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();
            String repeatText = etRepeat.getText().toString().trim();

            if (title.isEmpty() || content.isEmpty() || repeatText.isEmpty()) {

                Toast.makeText(
                        this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int repeat = Integer.parseInt(repeatText);

            databaseHelper.addZikr(
                    title,
                    content,
                    repeat
            );

            Toast.makeText(
                    this,
                    "Zikr Added Successfully",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        });
    }
}