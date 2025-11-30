package com.example.automute.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import com.example.automute.R;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.GeofenceEntity;
import java.util.concurrent.Executors;

public class GeofenceAdapter extends ListAdapter<GeofenceEntity, GeofenceAdapter.VH> {
    private final Context ctx;
    protected GeofenceAdapter(Context ctx) {
        super(DIFF_CALLBACK);
        this.ctx = ctx;
    }

    private static final DiffUtil.ItemCallback<GeofenceEntity> DIFF_CALLBACK = new DiffUtil.ItemCallback<GeofenceEntity>() {
        @Override
        public boolean areItemsTheSame(@NonNull GeofenceEntity oldItem, @NonNull GeofenceEntity newItem) { return oldItem.id == newItem.id; }
        @Override
        public boolean areContentsTheSame(@NonNull GeofenceEntity oldItem, @NonNull GeofenceEntity newItem) {
            return oldItem.lat == newItem.lat && oldItem.lng == newItem.lng && oldItem.radius == newItem.radius && oldItem.mode.equals(newItem.mode);
        }
    };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_geofence, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        GeofenceEntity g = getItem(position);
        holder.title.setText("Geofence #" + g.id + " - " + g.mode);
        holder.sub.setText(String.format("Lat: %.5f, Lng: %.5f, R: %.0fm", g.lat, g.lng, g.radius));

        holder.itemView.setOnLongClickListener(v -> {
            AlertDialog.Builder b = new AlertDialog.Builder(ctx);
            b.setTitle("Geofence options")
             .setItems(new CharSequence[]{ "Edit", "Delete" }, (dialog, which) -> {
                if (which == 0) {
                    Intent i = new Intent(ctx, EditGeofenceActivity.class);
                    i.putExtra("geo_id", g.id);
                    ctx.startActivity(i);
                } else {
                    Executors.newSingleThreadExecutor().execute(() -> AppDatabase.getInstance(ctx).geofenceDao().deleteById(g.id));
                }
             }).show();
            return true;
        });
    }

    static class VH extends RecyclerView.ViewHolder{
        TextView title, sub;
        public VH(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_geo_title);
            sub = itemView.findViewById(R.id.tv_geo_sub);
        }
    }
}
