package com.example.emanladadwah_1220719_ass1;

import android.os.Bundle;
import android.view.View;
import android.widget.SearchView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyTripsActivity extends AppCompatActivity {

    RecyclerView recycler;
    TripsAdapter adapter;
    ArrayList<Trip> trips;
    SearchView searchView;
    TextView txtNoResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_trips);

        searchView = findViewById(R.id.searchTrips);
        recycler = findViewById(R.id.recyclerTrips);
        txtNoResults = findViewById(R.id.txtNoResults);

        recycler.setLayoutManager(new LinearLayoutManager(this));

        trips = TripStorage.loadTrips(this);

        updateRecyclerView(trips);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener(){
            @Override
            public boolean onQueryTextSubmit(String query){
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText.isEmpty()) {

                    updateRecyclerView(trips);
                } else {

                    ArrayList<Trip> filtered = new ArrayList<>();
                    for(Trip t: trips){
                        if((t.getName() != null && t.getName().toLowerCase().contains(newText.toLowerCase())) ||
                                (t.getDestination() != null && t.getDestination().toLowerCase().contains(newText.toLowerCase()))){
                            filtered.add(t);
                        }
                    }
                    updateRecyclerView(filtered);
                }
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        trips = TripStorage.loadTrips(this);
        updateRecyclerView(trips);
        searchView.setQuery("", false);
        searchView.clearFocus();
    }

    private void updateRecyclerView(ArrayList<Trip> tripList) {
        if (tripList.isEmpty()) {

            recycler.setVisibility(View.GONE);
            txtNoResults.setVisibility(View.VISIBLE);
        } else {

            recycler.setVisibility(View.VISIBLE);
            txtNoResults.setVisibility(View.GONE);
            adapter = new TripsAdapter(this, tripList);
            recycler.setAdapter(adapter);
        }
    }
}