package com.example.D424capstonevacationplanner.entities;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vacations")
public class Vacation extends TravelItem{

    @PrimaryKey(autoGenerate = true)
    private int vacationId;


    // REQ B: Encapsulation: private fields with public getters/setters protect entity data
    private String title;
    private String hotel;
    private String startDate;
    private String endDate;

    public Vacation(String title, String hotel, String startDate, String endDate) {
        this.title = title;
        this.hotel = hotel;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getVacationId() { return vacationId; }
    public void setVacationId(int vacationId) { this.vacationId = vacationId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getHotel() { return hotel; }
    public void setHotel(String hotel) { this.hotel = hotel; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    // REQ B: Polymorphism - overriding method defined in TravelItem
    @Override
    public String getDetails() {
        return "Vacation: " + title + " at " + hotel +
                " from " + startDate + " to " + endDate;
    }


}