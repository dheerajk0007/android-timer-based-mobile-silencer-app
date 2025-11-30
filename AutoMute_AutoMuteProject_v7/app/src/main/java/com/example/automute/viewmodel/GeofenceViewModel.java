package com.example.automute.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.GeofenceEntity;
import java.util.List;

public class GeofenceViewModel extends AndroidViewModel {
    private final AppDatabase db;
    public GeofenceViewModel(@NonNull Application application) {
        super(application);
        db = AppDatabase.getInstance(application);
    }
    public LiveData<List<GeofenceEntity>> getAllGeofences() { return db.geofenceDao().getAll(); }
}
