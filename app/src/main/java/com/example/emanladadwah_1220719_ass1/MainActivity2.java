package com.example.emanladadwah_1220719_ass1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    public static final String PREFS = "LoginPrefs";
    public static final String KEY_USER = "username";
    public static final String KEY_PASS = "password";
    public static final String KEY_REMEMBER = "remember";

    EditText etUsername, etPassword;
    CheckBox cbRemember;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);
        btnLogin = findViewById(R.id.btnLogin);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);

        boolean isRemembered = prefs.getBoolean(KEY_REMEMBER, false);

        if (isRemembered) {
            etUsername.setText(prefs.getString(KEY_USER, ""));
            etPassword.setText(prefs.getString(KEY_PASS, ""));
            cbRemember.setChecked(true);
        }

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty()) {
                etUsername.setError("Username is required");
                return;
            }
            if (pass.isEmpty()) {
                etPassword.setError("Password is required");
                return;
            }

            SharedPreferences.Editor editor = prefs.edit();

            if (cbRemember.isChecked()) {
                editor.putString(KEY_USER, user);
                editor.putString(KEY_PASS, pass);
                editor.putBoolean(KEY_REMEMBER, true);
            } else {
                editor.clear();
            }

            editor.apply();

            startActivity(new Intent(MainActivity2.this, MainActivity.class));
            finish();
        });
    }
}
