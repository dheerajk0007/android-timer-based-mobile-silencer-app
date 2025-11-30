package com.example.automute.ui;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.example.automute.R;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.TimerEntity;
import com.example.automute.receivers.AlarmReceiver;
import java.util.concurrent.Executors;

public class EditTimerActivity extends AppCompatActivity {
    EditText etStart, etEnd;
    Spinner spMode;
    Button btnSave;
    AppDatabase db;
    int timerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_timer);
        db = AppDatabase.getInstance(this);
        etStart = findViewById(R.id.et_start_millis);
        etEnd = findViewById(R.id.et_end_millis);
        spMode = findViewById(R.id.sp_mode);
        btnSave = findViewById(R.id.btn_save_timer);

        timerId = getIntent().getIntExtra("timer_id", -1);
        if (timerId != -1) {
            Executors.newSingleThreadExecutor().execute(() -> {
                TimerEntity t = db.timerDao().getById(timerId);
                runOnUiThread(() -> {
                    etStart.setText(String.valueOf(t.startMillis));
                    etEnd.setText(String.valueOf(t.endMillis));
                });
            });
        }

        btnSave.setOnClickListener(v -> {
            try {
                long start = Long.parseLong(etStart.getText().toString());
                long end = Long.parseLong(etEnd.getText().toString());
                String mode = spMode.getSelectedItem().toString();
                Executors.newSingleThreadExecutor().execute(() -> {
                    TimerEntity t = db.timerDao().getById(timerId);
                    t.startMillis = start;
                    t.endMillis = end;
                    t.mode = mode;
                    db.timerDao().update(t);

                    AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                    PendingIntent oldStart = PendingIntent.getBroadcast(this, t.id, new Intent(this, AlarmReceiver.class), PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
                    if (oldStart != null) am.cancel(oldStart);
                    PendingIntent oldEnd = PendingIntent.getBroadcast(this, t.id+1000000, new Intent(this, AlarmReceiver.class), PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
                    if (oldEnd != null) am.cancel(oldEnd);

                    Intent i = new Intent(this, AlarmReceiver.class);
                    i.putExtra("action", "START"); i.putExtra("mode", mode);
                    PendingIntent pi = PendingIntent.getBroadcast(this, t.id, i, PendingIntent.FLAG_IMMUTABLE);
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, start, pi);

                    Intent j = new Intent(this, AlarmReceiver.class);
                    j.putExtra("action", "END"); j.putExtra("mode", "NORMAL");
                    PendingIntent pj = PendingIntent.getBroadcast(this, t.id+1000000, j, PendingIntent.FLAG_IMMUTABLE);
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, end, pj);

                    runOnUiThread(this::finish);
                });
            } catch (Exception ex) { ex.printStackTrace(); }
        });
    }
}
