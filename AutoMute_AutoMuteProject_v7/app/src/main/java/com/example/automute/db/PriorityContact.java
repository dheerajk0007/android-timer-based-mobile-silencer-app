package com.example.automute.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "priority_contacts")
public class PriorityContact {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;
    public String phone;
}
