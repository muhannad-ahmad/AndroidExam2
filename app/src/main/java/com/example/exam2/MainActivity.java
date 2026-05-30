package com.example.exam2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

/**
 * Authentication screen with dynamic validation and a double-back-press exit.
 */
public class MainActivity extends AppCompatActivity {

    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final long BACK_PRESS_INTERVAL_MS = 2000L;

    private TextInputEditText emailInput;
    private TextInputEditText passwordInput;
    private Button loginButton;

    private boolean backPressedOnce = false;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);

        // Login is disabled until both fields are valid.
        loginButton.setEnabled(false);

        TextWatcher validationWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                validateForm();
            }
        };
        emailInput.addTextChangedListener(validationWatcher);
        passwordInput.addTextChangedListener(validationWatcher);

        loginButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ModeActivity.class)));

        setupDoubleBackToExit();
    }

    private void validateForm() {
        String email = emailInput.getText() == null ? "" : emailInput.getText().toString().trim();
        String password = passwordInput.getText() == null ? "" : passwordInput.getText().toString();

        boolean emailValid = !email.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches();
        boolean passwordValid = password.length() >= MIN_PASSWORD_LENGTH;

        loginButton.setEnabled(emailValid && passwordValid);
    }

    private void setupDoubleBackToExit() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (backPressedOnce) {
                    finish();
                    return;
                }
                backPressedOnce = true;
                Snackbar.make(
                        findViewById(android.R.id.content),
                        R.string.press_back_again,
                        Snackbar.LENGTH_SHORT).show();
                handler.postDelayed(() -> backPressedOnce = false, BACK_PRESS_INTERVAL_MS);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
