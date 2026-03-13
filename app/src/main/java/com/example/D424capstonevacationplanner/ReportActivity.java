package com.example.D424capstonevacationplanner;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.VacationRepository;
import com.example.D424capstonevacationplanner.entities.Excursion;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReportActivity extends AppCompatActivity {

    private VacationRepository repository;
    private TextView reportText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        reportText = findViewById(R.id.reportText);

        repository = new VacationRepository(this);

        generateReport();
    }

    private void generateReport() {

        List<Vacation> vacations = repository.getAllVacations();
        List<Excursion> excursions = repository.getAllExcursions();

        StringBuilder report = new StringBuilder();

        report.append("VACATION REPORT\n");
        report.append("===============================================================\n\n");

        String timestamp = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm",
                Locale.getDefault()
        ).format(new Date());

        report.append("Generated: ").append(timestamp).append("\n\n");

        report.append(String.format("%-15s %-22s %-12s %-12s %-10s\n",
                "Title", "Hotel", "Start", "End", "Excursions"));

        report.append("-----------------------------------------------------------------------\n");

        int totalExcursions = 0;

        for (Vacation v : vacations) {

            int excursionCount = 0;

            for (Excursion e : excursions) {

                if (e.getVacationId() == v.getVacationId()) {
                    excursionCount++;
                }

            }

            totalExcursions += excursionCount;

            report.append(String.format("%-15s %-22s %-12s %-12s %-10d\n",
                    v.getTitle(),
                    v.getHotel(),
                    v.getStartDate(),
                    v.getEndDate(),
                    excursionCount
            ));
        }

        report.append("\n");
        report.append("-----------------------------------------------------------------------\n");

        report.append("Total Vacations: ").append(vacations.size()).append("\n");
        report.append("Total Excursions: ").append(totalExcursions).append("\n");

        reportText.setText(report.toString());
    }
}