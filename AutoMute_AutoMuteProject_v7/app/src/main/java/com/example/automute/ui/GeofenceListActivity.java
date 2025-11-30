package com.example.automute.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.automute.R;
import com.example.automute.db.GeofenceEntity;
import com.example.automute.viewmodel.GeofenceViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class GeofenceListActivity extends AppCompatActivity {
    RecyclerView rv;
    GeofenceAdapter adapter;
    GeofenceViewModel vm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_geofences);
        rv = findViewById(R.id.rv_geofences);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setItemAnimator(new DefaultItemAnimator());
        adapter = new GeofenceAdapter(this);
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(GeofenceViewModel.class);
        vm.getAllGeofences().observe(this, (List<GeofenceEntity> list) -> adapter.submitList(list));

        FloatingActionButton fab = findViewById(R.id.fab_add_geofence);
        fab.setOnClickListener(v -> startActivity(new Intent(this, MapSelectActivity.class)));
    }
}
