package com.example.automute.ui;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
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
import java.util.Calendar;

public class AddTimerActivity extends AppCompatActivity {
    EditText etStart, etEnd;
    Spinner spMode;
    Button btnSave, btnPickStart, btnPickEnd;
    AppDatabase db;
    long startMillis = -1, endMillis = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_timer);
        db = AppDatabase.getInstance(this);
        etStart = findViewById(R.id.et_start_millis);
        etEnd = findViewById(R.id.et_end_millis);
        spMode = findViewById(R.id.sp_mode);
        btnSave = findViewById(R.id.btn_save_timer);

        btnPickStart = findViewById(R.id.btn_pick_start);
        btnPickEnd = findViewById(R.id.btn_pick_end);

        btnPickStart.setOnClickListener(v -> pickDateTime(true));
        btnPickEnd.setOnClickListener(v -> pickDateTime(false));

        btnSave.setOnClickListener(v -> {
            try {
                String mode = spMode.getSelectedItem().toString();
                if (startMillis <= 0 || endMillis <= 0) return;
                TimerEntity t = new TimerEntity();
                t.startMillis = startMillis;
                t.endMillis = endMillis;
                t.mode = mode;
                long id = db.timerDao().insert(t);

                AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                Intent i = new Intent(this, AlarmReceiver.class);
                i.putExtra("action", "START"); i.putExtra("mode", mode);
                PendingIntent pi = PendingIntent.getBroadcast(this, (int)id, i, PendingIntent.FLAG_IMMUTABLE);
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, startMillis, pi);

                Intent j = new Intent(this, AlarmReceiver.class);
                j.putExtra("action", "END"); j.putExtra("mode", "NORMAL");
                PendingIntent pj = PendingIntent.getBroadcast(this, (int)(id+1000000), j, PendingIntent.FLAG_IMMUTABLE);
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, endMillis, pj);

                finish();
            } catch (Exception ex) { ex.printStackTrace(); }
        });
    }

    void pickDateTime(boolean isStart) {
        final Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            c.set(year, month, dayOfMonth);
            new TimePickerDialog(this, (timeView, hourOfDay, minute) -> {
                c.set(Calendar.HOUR_OF_DAY, hourOfDay);
                c.set(Calendar.MINUTE, minute);
                c.set(Calendar.SECOND, 0);
                long ms = c.getTimeInMillis();
                if (isStart) { startMillis = ms; etStart.setText(String.valueOf(ms)); }
                else { endMillis = ms; etEnd.setText(String.valueOf(ms)); }
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), false).show();
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }
}
