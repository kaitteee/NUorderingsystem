package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML components
        username = findViewById(R.id.editTextText);
        password = findViewById(R.id.editTextText2);
        login = findViewById(R.id.button);

        // Login Button
        login.setOnClickListener(v -> {

            String user = username.getText().toString().trim();
            String pass = password.getText().toString().trim();

            // Check empty fields
            if (user.isEmpty()) {
                username.setError("Please enter username");
                username.requestFocus();
                return;
            }

            if (pass.isEmpty()) {
                password.setError("Please enter password");
                password.requestFocus();
                return;
            }

            // Login successful (input validation only)
            Toast.makeText(
                    MainActivity.this,
                    "Welcome, " + user + "!",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}
