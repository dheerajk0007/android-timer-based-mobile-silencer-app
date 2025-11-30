package com.example.automute.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.automute.R;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.GeofenceEntity;
import java.util.concurrent.Executors;

public class EditGeofenceActivity extends AppCompatActivity {
    EditText etLat, etLng, etRadius, etMode;
    Button btnSave;
    AppDatabase db;
    int geoId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_geofence);
        db = AppDatabase.getInstance(this);
        etLat = findViewById(R.id.et_lat);
        etLng = findViewById(R.id.et_lng);
        etRadius = findViewById(R.id.et_radius);
        etMode = findViewById(R.id.et_mode);
        btnSave = findViewById(R.id.btn_save_geofence);

        geoId = getIntent().getIntExtra("geo_id", -1);
        if (geoId != -1) {
            Executors.newSingleThreadExecutor().execute(() -> {
                GeofenceEntity g = db.geofenceDao().getById(geoId);
                runOnUiThread(() -> {
                    etLat.setText(String.valueOf(g.lat));
                    etLng.setText(String.valueOf(g.lng));
                    etRadius.setText(String.valueOf((int)g.radius));
                    etMode.setText(g.mode);
                });
            });
        }

        btnSave.setOnClickListener(v -> {
            try {
                Executors.newSingleThreadExecutor().execute(() -> {
                    GeofenceEntity g = db.geofenceDao().getById(geoId);
                    g.lat = Double.parseDouble(etLat.getText().toString());
                    g.lng = Double.parseDouble(etLng.getText().toString());
                    g.radius = Float.parseFloat(etRadius.getText().toString());
                    g.mode = etMode.getText().toString();
                    db.geofenceDao().update(g);
                    runOnUiThread(this::finish);
                });
            } catch (Exception ex) { ex.printStackTrace(); }
        });
    }
}
