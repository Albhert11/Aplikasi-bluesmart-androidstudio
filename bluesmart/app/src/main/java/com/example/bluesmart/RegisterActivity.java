package com.example.bluesmart;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Button btnDaftar = findViewById(R.id.btnDaftar);
        btnDaftar.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}
