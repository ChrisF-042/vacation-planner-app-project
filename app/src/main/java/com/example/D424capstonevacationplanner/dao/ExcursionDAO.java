package com.example.D424capstonevacationplanner.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.D424capstonevacationplanner.entities.Excursion;

import java.util.List;

@Dao
public interface ExcursionDAO {
    // CRUD operations implemented using Room DAO methods for database interaction
    @Insert
    void insert(Excursion excursion);

    @Update
    void update(Excursion excursion);

    @Delete
    void delete(Excursion excursion);
    // Security: Room ORM uses parameterized queries to prevent SQL injection
    // and safely handle database interactions.
    @Query("SELECT * FROM excursions WHERE vacationId = :vacationId")
    List<Excursion> getExcursionsForVacation(int vacationId);

    @Query("SELECT * FROM excursions WHERE excursionId = :id")
    Excursion getExcursionById(int id);

    @Query("SELECT * FROM excursions")
    List<Excursion> getAllExcursions();
}

