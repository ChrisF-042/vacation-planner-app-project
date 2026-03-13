package com.example.D424capstonevacationplanner;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.VacationRepository;
import com.example.D424capstonevacationplanner.entities.Excursion;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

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

        Button exportButton = findViewById(R.id.exportButton);

        exportButton.setOnClickListener(v -> {
            exportCSV();
        });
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

    private void exportCSV() {

        List<Vacation> vacations = repository.getAllVacations();
        List<Excursion> excursions = repository.getAllExcursions();

        StringBuilder csv = new StringBuilder();

        csv.append("Title,Hotel,Start Date,End Date,Excursions\n");

        for (Vacation v : vacations) {

            int excursionCount = 0;

            for (Excursion e : excursions) {
                if (e.getVacationId() == v.getVacationId()) {
                    excursionCount++;
                }
            }

            csv.append(v.getTitle()).append(",")
                    .append(v.getHotel()).append(",")
                    .append(v.getStartDate()).append(",")
                    .append(v.getEndDate()).append(",")
                    .append(excursionCount)
                    .append("\n");
        }

        try {

            File file = new File(getExternalFilesDir(null), "vacation_report.csv");

            FileWriter writer = new FileWriter(file);
            writer.write(csv.toString());
            writer.close();

            Uri uri = FileProvider.getUriForFile(
                    this,
                    getPackageName() + ".provider",
                    file
            );

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/csv");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivity(Intent.createChooser(shareIntent, "Share Vacation Report"));

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Export failed", Toast.LENGTH_SHORT).show();
        }
    }


}