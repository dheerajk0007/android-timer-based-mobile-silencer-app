package com.example.automute.ui;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import com.example.automute.R;

public class SettingsActivity extends AppCompatActivity {
    Switch swTheme;
    Button btnDnd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        swTheme = findViewById(R.id.sw_theme);
        btnDnd = findViewById(R.id.btn_dnd);

        boolean dark = getSharedPreferences("automute_prefs", MODE_PRIVATE).getBoolean("dark", false);
        swTheme.setChecked(dark);
        swTheme.setOnCheckedChangeListener((CompoundButton buttonView, boolean isChecked) -> {
            getSharedPreferences("automute_prefs", MODE_PRIVATE).edit().putBoolean("dark", isChecked).apply();
            recreate();
        });

        btnDnd.setOnClickListener(v -> {
            NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
            if (!nm.isNotificationPolicyAccessGranted()) {
                Intent i = new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS);
                startActivity(i);
            } else {
                nm.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_PRIORITY);
            }
        });
    }
}
