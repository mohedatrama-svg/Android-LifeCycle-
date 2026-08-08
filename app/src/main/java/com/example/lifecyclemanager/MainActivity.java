package com.example.lifecyclemanager;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    EditText editTextName;
    TextView tvState, tvSaved;
    Button btnRed, btnGreen, btnBlue, btnWhite, btnExit;
    ConstraintLayout mainLayout;
    SharedPreferences preferences;
    String currentColor = "WHITE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        tvState = findViewById(R.id.tvState);
        tvSaved = findViewById(R.id.tvSaved);

        btnRed = findViewById(R.id.btnRed);
        btnGreen = findViewById(R.id.btnGreen);
        btnBlue = findViewById(R.id.btnBlue);
        btnWhite = findViewById(R.id.btnWhite);
        btnExit = findViewById(R.id.btnExit);

        mainLayout = findViewById(R.id.mainLayout);
        // SharedPreferences for saving user data 
        preferences = getSharedPreferences("LifeCycleData", MODE_PRIVATE);
        String savedName = preferences.getString("name", "");
        tvSaved.setText("Saved Text: " + savedName);

        currentColor = preferences.getString("color", "WHITE");

        switch (currentColor) {
            case "RED":
                mainLayout.setBackgroundColor(Color.RED);
                break;

            case "GREEN":
                mainLayout.setBackgroundColor(Color.GREEN);
                break;

            case "BLUE":
                mainLayout.setBackgroundColor(Color.BLUE);
                break;

            default:
                mainLayout.setBackgroundColor(Color.WHITE);
                break;
        }

        btnRed.setOnClickListener(v -> {
            mainLayout.setBackgroundColor(Color.RED);
            currentColor = "RED";
        });

        btnGreen.setOnClickListener(v -> {
            mainLayout.setBackgroundColor(Color.GREEN);
            currentColor = "GREEN";
        });

        btnBlue.setOnClickListener(v -> {
            mainLayout.setBackgroundColor(Color.BLUE);
            currentColor = "BLUE";
        });

        btnWhite.setOnClickListener(v -> {
            mainLayout.setBackgroundColor(Color.WHITE);
            currentColor = "WHITE";
        });

        btnExit.setOnClickListener(v ->
                finish());

        Toast.makeText(this, "onCreate", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onCreate");
    }
    @Override
    // Activity Lifecycle Methods
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "onResume", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onPause");
        SharedPreferences.Editor editor = preferences.edit();

        editor.putString("name", editTextName.getText().toString());
        editor.putString("color", currentColor);

        editor.apply();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(this, "onRestart", Toast.LENGTH_SHORT).show();
        tvState.setText("Current State: onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy", Toast.LENGTH_SHORT).show();
    }
}