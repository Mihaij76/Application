package com.example.countryapplication.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.User;
import com.example.countryapplication.database.DatabaseHelper;

public class LoginActivity extends AppCompatActivity
{

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initializare UI
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // Initializare Baza de Date
        databaseHelper = new DatabaseHelper(this);

        // Logica Butonului de Login
        btnLogin.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                performLogin();
            }
        });
    }

    private void performLogin()
    {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty())
        {
            Toast.makeText(LoginActivity.this, "Te rog completează toate câmpurile!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Interog baza de date
        User user = databaseHelper.loginUser(email, password);

        if (user != null)
        {
            // Login succes
            Toast.makeText(LoginActivity.this, "Bine ai venit, " + user.getNume() + "!", Toast.LENGTH_SHORT).show();

            // GESTIONARE SESIUNE
            SharedPreferences preferences = getSharedPreferences("ElearningSession", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.putInt("USER_ID", user.getId());
            editor.putString("USER_TYPE", user.getTipUtilizator());
            editor.putString("USER_NAME", user.getNume() + " " + user.getPrenume());
            editor.apply();

            // Navig  Catalog
            Intent intent = new Intent(LoginActivity.this, CatalogActivity.class);
            startActivity(intent);

            finish();
        }
        else
        {
            Toast.makeText(LoginActivity.this, "Email sau parolă incorectă!", Toast.LENGTH_LONG).show();
        }
    }
}