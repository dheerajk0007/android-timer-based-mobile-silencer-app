package com.example.automute.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "geofences")
public class GeofenceEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public double lat;
    public double lng;
    public float radius;
    public String mode;
}
