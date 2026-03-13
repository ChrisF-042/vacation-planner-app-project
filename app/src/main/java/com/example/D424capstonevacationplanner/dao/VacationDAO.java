package com.example.D424capstonevacationplanner.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.D424capstonevacationplanner.entities.Vacation;

import java.util.List;

@Dao
public interface VacationDAO {
    // CRUD operations implemented using Room DAO methods for database interaction
    @Insert
    void insert(Vacation vacation);

    @Update
    void update(Vacation vacation);

    @Delete
    void delete(Vacation vacation);
    // Security: Room ORM uses parameterized queries to prevent SQL injection
    //and safely handle database interactions.
    @Query("SELECT * FROM vacations ORDER BY vacationId ASC")
    List<Vacation> getAllVacations();

    @Query("SELECT * FROM vacations WHERE vacationID = :id")
    Vacation getVacationById(int id);
}


