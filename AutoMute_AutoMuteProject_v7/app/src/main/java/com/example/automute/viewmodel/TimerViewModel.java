package com.example.automute.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.automute.db.AppDatabase;
import com.example.automute.db.TimerEntity;
import java.util.List;

public class TimerViewModel extends AndroidViewModel {
    private final AppDatabase db;
    public TimerViewModel(@NonNull Application application) {
        super(application);
        db = AppDatabase.getInstance(application);
    }
    public LiveData<List<TimerEntity>> getAllTimers() { return db.timerDao().getAll(); }
}
