package com.example.automute.db;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

@Database(entities = {TimerEntity.class, GeofenceEntity.class, PriorityContact.class}, version = 4)
public abstract class AppDatabase extends RoomDatabase {
    public abstract TimerDao timerDao();
    public abstract GeofenceDao geofenceDao();
    public abstract PriorityDao priorityDao();

    private static AppDatabase INSTANCE;
    public static synchronized AppDatabase getInstance(Context ctx){
        if (INSTANCE == null){
            INSTANCE = Room.databaseBuilder(ctx.getApplicationContext(), AppDatabase.class, "automute.db").build();
        }
        return INSTANCE;
    }
}
