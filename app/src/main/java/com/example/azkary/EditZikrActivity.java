package com.example.azkary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import androidx.appcompat.app.AlertDialog;

public class EditZikrActivity extends BaseActivity {

    private EditText etTitle;
    private EditText etContent;
    private EditText etRepeat;

    private Button btnUpdate;
    private Button btnDelete;

    private DatabaseHelper databaseHelper;

    private int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_zikr);

        applyTheme();

        SharedPreferences prefs =
                getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);

        boolean isDark = prefs.getBoolean("darkMode", false);

        int textColor = isDark ? 0xFFFFFFFF : 0xFF000000;
        int hintColor = isDark ? 0xFFCCCCCC : 0xFF808080;

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        etRepeat = findViewById(R.id.etRepeat);

        etTitle.setTextColor(textColor);
        etContent.setTextColor(textColor);
        etRepeat.setTextColor(textColor);

        etTitle.setHintTextColor(hintColor);
        etContent.setHintTextColor(hintColor);
        etRepeat.setHintTextColor(hintColor);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        databaseHelper = new DatabaseHelper(this);

        id = getIntent().getIntExtra("id", -1);

        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");
        int repeat = getIntent().getIntExtra("repeat", 1);

        etTitle.setText(title);
        etContent.setText(content);
        etRepeat.setText(String.valueOf(repeat));

        btnUpdate.setOnClickListener(v -> updateZikr());
        btnDelete.setOnClickListener(v -> showDeleteDialog());
    }

    private void updateZikr() {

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

        if (repeat <= 0) {
            Toast.makeText(
                    this,
                    "Repeat count must be greater than zero",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        int result = databaseHelper.updateZikr(
                id,
                title,
                content,
                repeat
        );

        if (result > 0) {
            Toast.makeText(
                    this,
                    "Zikr updated successfully",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        } else {
            Toast.makeText(
                    this,
                    "Update failed",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void showDeleteDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Delete Zikr")
                .setMessage("Are you sure you want to delete this Zikr?")
                .setPositiveButton("Delete", (dialog, which) -> deleteZikr())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteZikr() {

        int result = databaseHelper.deleteZikr(id);

        if (result > 0) {
            Toast.makeText(
                    this,
                    "Zikr deleted successfully",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
        } else {
            Toast.makeText(
                    this,
                    "Delete failed",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}