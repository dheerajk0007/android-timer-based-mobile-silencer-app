package com.example.automute.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface GeofenceDao {
    @Insert
    long insert(GeofenceEntity g);
    @Query("SELECT * FROM geofences ORDER BY id DESC")
    LiveData<List<GeofenceEntity>> getAll();
    @Query("SELECT * FROM geofences WHERE id = :id LIMIT 1")
    GeofenceEntity getById(int id);
    @Query("DELETE FROM geofences WHERE id = :id")
    void deleteById(int id);
    @Update
    void update(GeofenceEntity g);
}
