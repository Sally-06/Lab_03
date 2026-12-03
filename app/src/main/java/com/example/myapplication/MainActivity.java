package com.example.myapplication;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnImie, btnUrl, btnGps;
    EditText txtUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnImie = findViewById(R.id.btnImie);
        btnUrl = findViewById(R.id.btnUrl);
        btnGps = findViewById(R.id.btnGps);
        txtUrl = findViewById(R.id.txtUrl);

        btnImie.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    SecondActivity.class);
            startActivity(intent);
        });

        btnUrl.setOnClickListener(v -> {
            String url = txtUrl.getText().toString().trim();

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(url));

            startActivity(intent);
        });

        btnGps.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    ThirdActivity.class);
            startActivity(intent);
        });
    }
}