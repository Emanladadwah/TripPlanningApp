package com.example.emanladadwah_1220719_ass1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnViewTrips, btnAddTrip, btnSearch, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addSampleTripsIfNeeded();

        btnViewTrips = findViewById(R.id.btnViewTrips);
        btnAddTrip = findViewById(R.id.btnAddTrip);
        btnSearch = findViewById(R.id.btnSearch);
        btnLogout = findViewById(R.id.btnLogout);

        btnViewTrips.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MyTripsActivity.class)));
        btnAddTrip.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddEditTripActivity.class)));
        btnSearch.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MyTripsActivity.class)));

        btnLogout.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences(MainActivity2.PREFS, MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean(MainActivity2.KEY_REMEMBER, false);
            editor.remove(MainActivity2.KEY_USER);
            editor.apply();
            startActivity(new Intent(MainActivity.this, MainActivity2.class));
            finish();
        });
    }

    private void addSampleTripsIfNeeded() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        boolean isFirstRun = prefs.getBoolean("isFirstRun", true);

        if (isFirstRun) {
            ArrayList<Trip> sampleTrips = new ArrayList<>();


            sampleTrips.add(new Trip(
                    "Paris Adventure",
                    "Paris, France",
                    "15/1/2025",
                    770.00,
                    "Leisure",
                    true,
                    true,
                    "no ",
                    R.drawable.android1
            ));

            sampleTrips.add(new Trip(
                    "Dubai Business Trip",
                    "Dubai, UAE",
                    "20/1/2026",
                    3000.00,
                    "Business",
                    false,
                    true,
                    "no.",
                    R.drawable.android1
            ));

            sampleTrips.add(new Trip(
                    "ramallah",
                    "ramallah",
                    "10/2/2026",
                    4000.00,
                    "Leisure",
                    false,
                    false,
                    "no.",
                    R.drawable.android1
            ));

            sampleTrips.add(new Trip(
                    "London Weekend",
                    "London, UK",
                    "5/3/2026",
                    1800.00,
                    "Leisure",
                    true,
                    true,
                    "Short weekend trip to see Big Ben and British Museum.",
                    R.drawable.android1
            ));

            sampleTrips.add(new Trip(
                    "Swiss Alps Adventure",
                    "Interlaken, Switzerland",
                    "15/4/2026",
                    3500.00,
                    "Adventure",
                    false,
                    true,
                    "Skiing, hiking, and mountain adventures!",
                    R.drawable.android1
            ));

            TripStorage.saveTrips(this, sampleTrips);

            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("isFirstRun", false);
            editor.apply();
        }
    }
}