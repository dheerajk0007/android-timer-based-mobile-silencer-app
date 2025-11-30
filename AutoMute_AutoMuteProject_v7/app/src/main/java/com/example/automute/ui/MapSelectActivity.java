package com.example.automute.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.automute.R;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.GeofenceEntity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapSelectActivity extends AppCompatActivity implements OnMapReadyCallback {
    GoogleMap map;
    LatLng selected;
    EditText etRadius, etMode;
    Button btnSave;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_select);
        db = AppDatabase.getInstance(this);
        etRadius = findViewById(R.id.et_radius_map);
        etMode = findViewById(R.id.et_mode_map);
        btnSave = findViewById(R.id.btn_save_map);
        SupportMapFragment smf = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (smf != null) smf.getMapAsync(this);

        btnSave.setOnClickListener(v -> {
            if (selected == null) return;
            GeofenceEntity g = new GeofenceEntity();
            g.lat = selected.latitude;
            g.lng = selected.longitude;
            g.radius = Float.parseFloat(etRadius.getText().toString());
            g.mode = etMode.getText().toString();
            db.geofenceDao().insert(g);
            finish();
        });
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.map = googleMap;
        LatLng seed = new LatLng(12.9716, 77.5946); // default (Bangalore)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(seed, 12f));
        map.setOnMapClickListener(latLng -> {
            selected = latLng;
            map.clear();
            map.addMarker(new MarkerOptions().position(latLng).title("Selected"));
        });
    }
}
