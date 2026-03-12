package com.example.d308vacationplanner.repository;

import android.content.Context;

import com.example.d308vacationplanner.dao.ExcursionDAO;
import com.example.d308vacationplanner.database.AppDatabase;
import com.example.d308vacationplanner.entities.Excursion;

import java.util.List;

public class ExcursionRepository {

    private ExcursionDAO excursionDAO;

    public ExcursionRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        excursionDAO = db.excursionDAO();
    }

    public void insert(Excursion excursion) {
        excursionDAO.insert(excursion);
    }

    public void update(Excursion excursion) {
        excursionDAO.update(excursion);
    }

    public void delete(Excursion excursion) {
        excursionDAO.delete(excursion);
    }

    public List<Excursion> getExcursionsForVacation(int vacationId) {
        return excursionDAO.getExcursionsForVacation(vacationId);
    }

    public Excursion getExcursionById(int id) {
        return excursionDAO.getExcursionById(id);
    }
}
