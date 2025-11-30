package com.example.automute.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.automute.R;
import com.example.automute.db.TimerEntity;
import com.example.automute.viewmodel.TimerViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class TimerListActivity extends AppCompatActivity {
    RecyclerView rv;
    TimerAdapter adapter;
    TimerViewModel vm;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timers);
        rv = findViewById(R.id.rv_timers);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setItemAnimator(new DefaultItemAnimator());
        adapter = new TimerAdapter(this);
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(TimerViewModel.class);
        vm.getAllTimers().observe(this, (List<TimerEntity> list) -> adapter.submitList(list));

        FloatingActionButton fab = findViewById(R.id.fab_add_timer);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddTimerActivity.class)));
    }
}
