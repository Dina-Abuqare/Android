package com.example.tripplanningappassignment;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripRow> {

    private Context context;
    private ArrayList<TripItem> trips;
    private SharedPrefManager prefs;

    public TripAdapter(Context context, ArrayList<TripItem> trips) {
        this.context = context;
        this.trips = trips;
        prefs = new SharedPrefManager(context);
    }

    @NonNull
    @Override
    public TripRow onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_trip, parent, false);
        return new TripRow(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripRow holder, int position) {
        TripItem trip = trips.get(position);

        holder.textTitle.setText(trip.title);
        holder.textDestination.setText(trip.destination);
        holder.textDate.setText(trip.date);
        holder.textType.setText(trip.tripType);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(context, TripDetailsActivity.class);
                i.putExtra("trip_id", trip.id);
                context.startActivity(i);
            }
        });


        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                trips.remove(trip);
                prefs.saveTrips(trips);
                notifyDataSetChanged();
                Toast.makeText(context, "Trip deleted", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class TripRow extends RecyclerView.ViewHolder {

        TextView textTitle, textDestination, textDate, textType;

        public TripRow(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.Title);
            textDestination = itemView.findViewById(R.id.Destination);
            textDate = itemView.findViewById(R.id.Date);
            textType = itemView.findViewById(R.id.Type);
        }
    }
}
