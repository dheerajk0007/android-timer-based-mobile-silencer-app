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
import androidx.recyclerview.widget.RecyclerView;
import com.example.automute.R;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.TimerEntity;
import java.text.DateFormat;
import java.util.concurrent.Executors;

public class TimerAdapter extends ListAdapter<TimerEntity, TimerAdapter.VH> {
    private final Context ctx;
    protected TimerAdapter(Context ctx) {
        super(DIFF_CALLBACK);
        this.ctx = ctx;
    }

    private static final DiffUtil.ItemCallback<TimerEntity> DIFF_CALLBACK = new DiffUtil.ItemCallback<TimerEntity>() {
        @Override
        public boolean areItemsTheSame(@NonNull TimerEntity oldItem, @NonNull TimerEntity newItem) {
            return oldItem.id == newItem.id;
        }
        @Override
        public boolean areContentsTheSame(@NonNull TimerEntity oldItem, @NonNull TimerEntity newItem) {
            return oldItem.startMillis == newItem.startMillis && oldItem.endMillis == newItem.endMillis && oldItem.mode.equals(newItem.mode);
        }
    };

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_timer, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        TimerEntity t = getItem(position);
        holder.title.setText("Timer #" + t.id + " - " + t.mode);
        String s = DateFormat.getDateTimeInstance().format(t.startMillis) + " → " + DateFormat.getDateTimeInstance().format(t.endMillis);
        holder.sub.setText(s);

        holder.itemView.setOnLongClickListener(v -> {
            AlertDialog.Builder b = new AlertDialog.Builder(ctx);
            b.setTitle("Timer options")
             .setItems(new CharSequence[]{ "Edit", "Delete" }, (dialog, which) -> {
                if (which == 0) {
                    Intent i = new Intent(ctx, EditTimerActivity.class);
                    i.putExtra("timer_id", t.id);
                    ctx.startActivity(i);
                } else {
                    Executors.newSingleThreadExecutor().execute(() -> AppDatabase.getInstance(ctx).timerDao().deleteById(t.id));
                }
             }).show();
            return true;
        });
    }

    static class VH extends RecyclerView.ViewHolder{
        TextView title, sub;
        public VH(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_timer_title);
            sub = itemView.findViewById(R.id.tv_timer_sub);
        }
    }
}
