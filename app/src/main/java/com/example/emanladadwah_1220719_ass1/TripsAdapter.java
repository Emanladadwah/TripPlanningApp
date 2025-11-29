package com.example.emanladadwah_1220719_ass1;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TripsAdapter extends RecyclerView.Adapter<TripsAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Trip> trips;

    public TripsAdapter(Context ctx, ArrayList<Trip> trips){
        this.context = ctx;
        this.trips = trips;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        CardView v = (CardView) LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Trip t = trips.get(position);
        holder.txtName.setText(t.getName());
        holder.txtDest.setText(t.getDestination());
        holder.txtDate.setText(t.getDate());

        if(t.getImageResId() != 0) {
            holder.img.setImageResource(t.getImageResId());
        } else {
            holder.img.setImageResource(R.drawable.android1);
        }

        holder.card.setOnClickListener(v -> {
            Intent i = new Intent(context, ViewTripActivity.class);
            i.putExtra("tripId", t.getId());
            context.startActivity(i);
        });

        holder.card.setOnLongClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Trip?")
                    .setMessage("Are you sure you want to delete \"" + t.getName() + "\"?")
                    .setPositiveButton("Delete", (d, which) -> {
                        trips.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, trips.size());
                        TripStorage.saveTrips(context, trips);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });
    }

    @Override
    public int getItemCount() { return trips.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView card;
        TextView txtName, txtDest, txtDate;
        ImageView img;

        public ViewHolder(CardView cv){
            super(cv);
            card = cv;
            txtName = cv.findViewById(R.id.tripName);
            txtDest = cv.findViewById(R.id.tripDestination);
            txtDate = cv.findViewById(R.id.tripDate);
            img = cv.findViewById(R.id.tripImage);
        }
    }
}