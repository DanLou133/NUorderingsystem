package com.vergara.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        RadioGroup rgFood = findViewById(R.id.rgFood);
        Button btnShare = findViewById(R.id.btnShare);

        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        btnShare.setOnClickListener(v -> {
            int checkedId = rgFood.getCheckedRadioButtonId();

            if (checkedId == -1) {
                Toast.makeText(DashboardActivity.this,
                        "Please choose a food first!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selected = findViewById(checkedId);
            String order = "My order: " + selected.getText().toString();

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, order);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
    }
}