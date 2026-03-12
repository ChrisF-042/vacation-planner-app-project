package com.example.D424capstonevacationplanner;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.D424capstonevacationplanner.entities.Excursion;
import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.ExcursionRepository;
import com.example.D424capstonevacationplanner.repository.VacationRepository;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import android.app.DatePickerDialog;
import java.util.Calendar;

public class ExcursionDetailsActivity extends AppCompatActivity {

    private EditText titleEditText;
    private EditText dateEditText;

    private ExcursionRepository repository;

    private int excursionID = -1;
    private int vacationID = -1;

    private Excursion currentExcursion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        titleEditText = findViewById(R.id.excursionTitleEditText);
        dateEditText = findViewById(R.id.excursionDateEditText);

        dateEditText.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        String date = (month + 1) + "/" + dayOfMonth + "/" + (year % 100);

                        dateEditText.setText(date);

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        Button saveButton = findViewById(R.id.saveExcursionButton);
        Button deleteButton = findViewById(R.id.deleteExcursionButton);

        repository = new ExcursionRepository(this);

        excursionID = getIntent().getIntExtra("excursionID", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);

        if (excursionID != -1) {

            currentExcursion = repository.getExcursionById(excursionID);

            if (currentExcursion != null) {

                titleEditText.setText(currentExcursion.getTitle());
                dateEditText.setText(currentExcursion.getDate());

                // Get vacation ID from excursion when editing
                vacationID = currentExcursion.getVacationId();
            }



        } else {
            deleteButton.setVisibility(View.GONE);
        }

        saveButton.setOnClickListener(v -> saveExcursion());

        deleteButton.setOnClickListener(v -> {
            repository.delete(currentExcursion);
            Toast.makeText(this, "Excursion deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void saveExcursion() {

        String title = titleEditText.getText().toString();
        String date = dateEditText.getText().toString();

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show();
            return;
        }

        VacationRepository vacationRepository =
                new VacationRepository(this);

        Vacation vacation =
                vacationRepository.getVacationById(vacationID);

        if (vacation == null) {

            Toast.makeText(this,
                    "Vacation not found",
                    Toast.LENGTH_LONG).show();

            return;
        }

        String format = "MM/dd/yy";
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.US);

        try {

            Date excursionDate = sdf.parse(date);
            Date vacationStart = sdf.parse(vacation.getStartDate());
            Date vacationEnd = sdf.parse(vacation.getEndDate());
// Input validation: ensures excursions occur within vacation date range
            if (excursionDate.before(vacationStart) ||
                    excursionDate.after(vacationEnd)) {

                Toast.makeText(this,
                        "Excursion date must be during vacation",
                        Toast.LENGTH_LONG).show();

                return;
            }

        } catch (ParseException e) {

            Toast.makeText(this,
                    "Invalid date format",
                    Toast.LENGTH_LONG).show();

            return;
        }

        // ONLY SAVE AFTER VALIDATION PASSES

        if (excursionID == -1) {

            Excursion excursion = new Excursion(title, date, vacationID);
            repository.insert(excursion);
            scheduleAlert(date, title + " excursion today");

        } else {

            currentExcursion.setTitle(title);
            currentExcursion.setDate(date);

            repository.update(currentExcursion);

            scheduleAlert(date, title + " excursion today");
        }

        finish();
    }

    private void scheduleAlert(String dateString, String message) {

        try {

            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy", Locale.US);
            Date alertDate = sdf.parse(dateString);

            long triggerTime = alertDate.getTime();

            // If the date is today or earlier, trigger shortly for testing
            if (triggerTime <= System.currentTimeMillis()) {
                triggerTime = System.currentTimeMillis() + 5000;
            }

            Intent intent = new Intent(this, NotificationReceiver.class);
            intent.putExtra("message", message);

            PendingIntent pendingIntent =
                    PendingIntent.getBroadcast(
                            this,
                            (int) System.currentTimeMillis(),
                            intent,
                            PendingIntent.FLAG_IMMUTABLE
                    );

            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    pendingIntent
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}