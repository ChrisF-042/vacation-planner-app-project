package com.example.D424capstonevacationplanner.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.D424capstonevacationplanner.dao.ExcursionDAO;
import com.example.D424capstonevacationplanner.dao.VacationDAO;
import com.example.D424capstonevacationplanner.entities.Excursion;
import com.example.D424capstonevacationplanner.entities.Vacation;


// REQ B: Database schema defined using Room ORM with Vacation and Excursion entities.
// Provides scalable relational data storage for CRUD operations.
@Database(entities = {Vacation.class, Excursion.class}, version = 3)
public abstract class AppDatabase extends RoomDatabase {

    public abstract VacationDAO vacationDAO();
    public abstract ExcursionDAO excursionDAO();
    private static AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "vacation_database"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }
}