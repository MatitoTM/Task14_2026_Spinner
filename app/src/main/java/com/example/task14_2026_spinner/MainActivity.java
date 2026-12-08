package com.example.task14_2026_spinner;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etStartNum, etStep;
    RadioGroup rgBase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStartNum = findViewById(R.id.etStartNum);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
    }

    public void onClick(View view) {
    }
}