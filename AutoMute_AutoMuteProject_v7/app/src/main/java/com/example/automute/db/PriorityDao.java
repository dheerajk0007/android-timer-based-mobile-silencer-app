package com.example.automute.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface PriorityDao {
    @Insert
    long insert(PriorityContact p);
    @Query("SELECT * FROM priority_contacts ORDER BY id DESC")
    LiveData<List<PriorityContact>> getAll();
}
