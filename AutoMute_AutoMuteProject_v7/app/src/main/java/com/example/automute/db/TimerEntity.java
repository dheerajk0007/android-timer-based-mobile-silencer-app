package com.example.automute.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "timers")
public class TimerEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public long startMillis;
    public long endMillis;
    public String mode;
}
