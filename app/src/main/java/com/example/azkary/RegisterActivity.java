package com.example.azkary;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends BaseActivity {

    private EditText etEmail;
    private EditText etPassword;
    private EditText etConfirmPassword;

    private Button btnRegister;
    private TextView tvTitle;
    private TextView tvLogin;
    private ProgressBar progressBar;

    private FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        applyTheme();

        tvTitle = findViewById(R.id.tvTitle);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);
        progressBar = findViewById(R.id.progressBar);

        applyRegisterColors();

        firebaseAuth = FirebaseAuth.getInstance();

        btnRegister.setOnClickListener(v -> registerUser());

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);
            finish();
        });
    }

    private void applyRegisterColors() {

        SharedPreferences preferences =
                getSharedPreferences("AzkaryPrefs", MODE_PRIVATE);

        boolean isDark =
                preferences.getBoolean("darkMode", false);

        int textColor = isDark
                ? 0xFFFFFFFF
                : 0xFF000000;

        int hintColor = isDark
                ? 0xFFCCCCCC
                : 0xFF808080;

        tvTitle.setTextColor(textColor);
        tvLogin.setTextColor(textColor);

        etEmail.setTextColor(textColor);
        etPassword.setTextColor(textColor);
        etConfirmPassword.setTextColor(textColor);

        etEmail.setHintTextColor(hintColor);
        etPassword.setHintTextColor(hintColor);
        etConfirmPassword.setHintTextColor(hintColor);
    }

    @Override
    protected void onResume() {
        super.onResume();

        applyTheme();
        applyRegisterColors();
    }

    private void registerUser() {

        String email =
                etEmail.getText().toString().trim();

        String password =
                etPassword.getText().toString().trim();

        String confirmPassword =
                etConfirmPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("أدخل البريد الإلكتروني");
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("البريد الإلكتروني غير صحيح");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("أدخل كلمة المرور");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError(
                    "كلمة المرور يجب أن تكون 6 أحرف على الأقل"
            );

            etPassword.requestFocus();
            return;
        }

        if (confirmPassword.isEmpty()) {
            etConfirmPassword.setError("أكد كلمة المرور");
            etConfirmPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError(
                    "كلمتا المرور غير متطابقتين"
            );

            etConfirmPassword.requestFocus();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false);

        firebaseAuth
                .createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    progressBar.setVisibility(View.GONE);
                    btnRegister.setEnabled(true);

                    if (task.isSuccessful()) {

                        Toast.makeText(
                                RegisterActivity.this,
                                "تم إنشاء الحساب بنجاح",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent intent = new Intent(
                                RegisterActivity.this,
                                HomeActivity.class
                        );

                        intent.addFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK
                                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );

                        startActivity(intent);
                        finish();

                    } else {

                        String errorMessage =
                                "فشل إنشاء الحساب";

                        if (task.getException() != null
                                && task.getException().getMessage() != null) {

                            errorMessage =
                                    task.getException().getMessage();
                        }

                        Toast.makeText(
                                RegisterActivity.this,
                                errorMessage,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}