package com.example.automute.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface TimerDao {
    @Insert
    long insert(TimerEntity t);
    @Query("SELECT * FROM timers ORDER BY startMillis DESC")
    LiveData<List<TimerEntity>> getAll();
    @Query("SELECT * FROM timers WHERE id = :id LIMIT 1")
    TimerEntity getById(int id);
    @Query("DELETE FROM timers WHERE id = :id")
    void deleteById(int id);
    @Update
    void update(TimerEntity t);
}
