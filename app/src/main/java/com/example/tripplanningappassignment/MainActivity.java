package com.example.tripplanningappassignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    private SharedPrefManager prefs;
    private ArrayList<TripItem> trips;
    private ArrayList<TripItem> filteredTrips;

    private TripAdapter adapter;
    private EditText etSearch;
    private Button btnAdd, btnSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = new SharedPrefManager(this);
        trips = prefs.loadTrips();
        filteredTrips = new ArrayList<>(trips);

        RecyclerView rv = findViewById(R.id.rvTrips);
        rv.setLayoutManager(new LinearLayoutManager(this));


        adapter = new TripAdapter(this, filteredTrips);
        rv.setAdapter(adapter);

        etSearch = findViewById(R.id.etSearch);
        btnAdd = findViewById(R.id.btnAddTrip);
        btnSearch = findViewById(R.id.btnSearch);

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddTripActivity.class));
        });

        btnSearch.setOnClickListener(v -> Search());
    }

    private void Search() {
        String search = etSearch.getText().toString().trim();

        filteredTrips.clear();

        if (search.isEmpty()) {
            filteredTrips.addAll(trips);

        } else {
            for (TripItem t : trips) {
                if (t.title.contains(search) ||
                        t.destination.contains(search) ||
                        t.tripType.contains(search)) {
                    filteredTrips.add(t);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        trips = prefs.loadTrips();
        Search();
    }
}
