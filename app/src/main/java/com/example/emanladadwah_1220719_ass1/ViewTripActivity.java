package com.example.emanladadwah_1220719_ass1;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ViewTripActivity extends AppCompatActivity {

    ImageView imgTrip;
    TextView txtName, txtDestination, txtDate, txtBudget, txtType, txtNotes;
    TextView txtPacked, txtReminder;
    Button btnEdit, btnDelete, btnBack;

    String tripId;
    Trip currentTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_trip);

        imgTrip = findViewById(R.id.imgTrip);
        txtName = findViewById(R.id.txtTripName);
        txtDestination = findViewById(R.id.txtTripDestination);
        txtDate = findViewById(R.id.txtTripDate);
        txtBudget = findViewById(R.id.txtTripBudget);
        txtType = findViewById(R.id.txtTripType);
        txtNotes = findViewById(R.id.txtTripNotes);
        txtPacked = findViewById(R.id.txtPacked);
        txtReminder = findViewById(R.id.txtReminder);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnBack = findViewById(R.id.btnBack);

        tripId = getIntent().getStringExtra("tripId");

        if (tripId == null) {
            Toast.makeText(this, "Error loading trip", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadTripDetails();

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(ViewTripActivity.this, AddEditTripActivity.class);
            intent.putExtra("tripId", tripId);
            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> showDeleteDialog());

        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTripDetails();
    }

    private void loadTripDetails() {
        ArrayList<Trip> trips = TripStorage.loadTrips(this);

        for (Trip trip : trips) {
            if (trip.getId().equals(tripId)) {
                currentTrip = trip;
                displayTripInfo(trip);
                return;
            }
        }

        Toast.makeText(this, "Trip not found", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void displayTripInfo(Trip trip) {

        if (trip.getImageResId() != 0) {
            imgTrip.setImageResource(trip.getImageResId());
        } else {
            imgTrip.setImageResource(R.drawable.android1); // صورة افتراضية
        }

        txtName.setText(trip.getName());
        txtDestination.setText("📍 " + trip.getDestination());
        txtDate.setText("📅 " + trip.getDate());
        txtBudget.setText("💰 $" + String.format("%.2f", trip.getBudget()));
        txtType.setText("🏷️ " + trip.getType());

        if (trip.getNotes() != null && !trip.getNotes().isEmpty()) {
            txtNotes.setText(trip.getNotes());
            txtNotes.setVisibility(View.VISIBLE);
        } else {
            txtNotes.setVisibility(View.GONE);
        }

        txtPacked.setText(trip.isPacked() ? " Packing Complete" : " Not Packed Yet");
        txtPacked.setTextColor(trip.isPacked() ?
                getResources().getColor(android.R.color.holo_green_dark) :
                getResources().getColor(android.R.color.holo_orange_dark));

        txtReminder.setText(trip.isReminder() ? " Reminder ON" : " No Reminder");
        txtReminder.setTextColor(trip.isReminder() ?
                getResources().getColor(android.R.color.holo_blue_dark) :
                getResources().getColor(android.R.color.darker_gray));
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Trip")
                .setMessage("Are you sure you want to delete \"" + currentTrip.getName() + "\"?")
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Delete", (dialog, which) -> deleteTrip())
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteTrip() {
        TripStorage.deleteTripById(this, tripId);
        Toast.makeText(this, "Trip deleted successfully", Toast.LENGTH_SHORT).show();
        finish();
    }
}