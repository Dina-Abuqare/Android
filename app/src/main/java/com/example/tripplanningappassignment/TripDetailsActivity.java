package com.example.tripplanningappassignment;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TripDetailsActivity extends AppCompatActivity {

    private SharedPrefManager prefs;
    private ArrayList<TripItem> trips;
    private TripItem trip;
    private TextView Title, Destination, Date, Type, Paid, Visa;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_detailss);

        prefs = new SharedPrefManager(this);
        trips = prefs.loadTrips();

        // Get Trip ID
        int id = getIntent().getIntExtra("trip_id", -1);
        for (TripItem t : trips) {
            if (t.id == id) {
                trip = t;
                break;
            }
        }

        Title = findViewById(R.id.Title);
        Destination  = findViewById(R.id.Destination);
        Date  = findViewById(R.id.Date);
        Type  = findViewById(R.id.Type);
        Paid  = findViewById(R.id.Paid);
        Visa  = findViewById(R.id.Visa);

        Button btnEdit = findViewById(R.id.btnEdit);

        loadTripDetails();

        // Edit button → go to AddTripActivity
        btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(TripDetailsActivity.this, AddTripActivity.class);
            i.putExtra("edit_id", trip.id);
            startActivity(i);
        });
    }

    private void loadTripDetails() {
        if (trip != null) {
            Title.setText(trip.title);
            Destination.setText(trip.destination);
            Date.setText(trip.date);
            Type.setText(trip.tripType);
            Paid.setText(trip.isPaid ? "Yes" : "No");
            Visa.setText(trip.needVisa ? "Yes" : "No");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        trips = prefs.loadTrips();

        // update after editing
        if (trip != null) {
            for (TripItem t : trips) {
                if (t.id == trip.id) {
                    trip = t;
                    break;
                }
            }
            loadTripDetails();
        }
    }
}
