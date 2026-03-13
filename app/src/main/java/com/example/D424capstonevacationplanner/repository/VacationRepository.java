package com.example.D424capstonevacationplanner.repository;

import android.content.Context;

import com.example.D424capstonevacationplanner.dao.VacationDAO;
import com.example.D424capstonevacationplanner.dao.ExcursionDAO;
import com.example.D424capstonevacationplanner.database.AppDatabase;
import com.example.D424capstonevacationplanner.entities.Excursion;
import com.example.D424capstonevacationplanner.entities.Vacation;

import java.util.List;

public class VacationRepository {

    private VacationDAO vacationDAO;
    private ExcursionDAO excursionDAO;

    public VacationRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);

        vacationDAO = db.vacationDAO();
        excursionDAO = db.excursionDAO();
    }

    public void insert(Vacation vacation) {
        vacationDAO.insert(vacation);
    }

    public void update(Vacation vacation) {
        vacationDAO.update(vacation);
    }

    public void delete(Vacation vacation) {
        vacationDAO.delete(vacation);
    }

    public List<Vacation> getAllVacations() {
        return vacationDAO.getAllVacations();
    }

    public List<Excursion> getAllExcursions() {
        return excursionDAO.getAllExcursions();
    }

    public Vacation getVacationById(int id) {
        return vacationDAO.getVacationById(id);
    }
}
// Scalable architecture: Repository pattern separates database logic from UI