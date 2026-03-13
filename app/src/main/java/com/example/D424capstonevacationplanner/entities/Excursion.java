package com.example.D424capstonevacationplanner.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;



@Entity(tableName = "excursions")
public class Excursion extends TravelItem {


    // REQ B: Encapsulation: private fields with public getters/setters protect entity data
    @PrimaryKey(autoGenerate = true)
    private int excursionId;

    private int vacationId;

    private String title;
    private String date;

    public Excursion(String title, String date, int vacationId) {
        this.title = title;
        this.date = date;
        this.vacationId = vacationId;
    }

    public int getExcursionId() {
        return excursionId;
    }

    public void setExcursionId(int excursionId) {
        this.excursionId = excursionId;
    }

    public int getVacationId() {
        return vacationId;
    }

    public void setVacationId(int vacationId) {
        this.vacationId = vacationId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // REQ B: Polymorphism - subclass-specific implementation
    @Override
    public String getDetails() {
        return "Excursion: " + title + " on " + date;
    }


}