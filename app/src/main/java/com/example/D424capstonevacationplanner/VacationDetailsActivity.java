package com.example.D424capstonevacationplanner;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.app.DatePickerDialog;
import java.util.Calendar;

import androidx.appcompat.app.AppCompatActivity;

import com.example.D424capstonevacationplanner.entities.Excursion;
import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.ExcursionRepository;
import com.example.D424capstonevacationplanner.repository.VacationRepository;
import com.example.D424capstonevacationplanner.ui.ExcursionAdapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;

import java.util.List;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

public class VacationDetailsActivity extends AppCompatActivity {

    private EditText titleEditText;
    private EditText hotelEditText;
    private EditText startDateEditText;
    private EditText endDateEditText;

    private VacationRepository repository;
    private int vacationID = -1;
    private Vacation currentVacation;

    private ExcursionRepository excursionRepository;
    private RecyclerView excursionRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);

        createNotificationChannel();

        titleEditText = findViewById(R.id.titleEditText);
        hotelEditText = findViewById(R.id.hotelEditText);
        startDateEditText = findViewById(R.id.startDateEditText);
        endDateEditText = findViewById(R.id.endDateEditText);

        Button saveButton = findViewById(R.id.saveButton);

        repository = new VacationRepository(this);

        vacationID = getIntent().getIntExtra("vacationID", -1);

        if (vacationID != -1) {
            currentVacation = repository.getVacationById(vacationID);

            if (currentVacation != null) {
                titleEditText.setText(currentVacation.getTitle());
                hotelEditText.setText(currentVacation.getHotel());
                startDateEditText.setText(currentVacation.getStartDate());
                endDateEditText.setText(currentVacation.getEndDate());
            }
        }

        saveButton.setOnClickListener(v -> saveVacation());

        Button deleteButton = findViewById(R.id.deleteButton);

        deleteButton.setOnClickListener(v -> {

            List<Excursion> excursions =
                    excursionRepository.getExcursionsForVacation(vacationID);

            if (!excursions.isEmpty()) {

                Toast.makeText(this,
                        "Cannot delete vacation with associated excursions",
                        Toast.LENGTH_LONG).show();

                return;
            }

            repository.delete(currentVacation);

            Toast.makeText(this,
                    "Vacation deleted",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
        excursionRepository = new ExcursionRepository(this);

        excursionRecyclerView = findViewById(R.id.excursionRecyclerView);
        excursionRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadExcursions();


        Button addExcursionButton = findViewById(R.id.addExcursionButton);

        addExcursionButton.setOnClickListener(v -> {
            Intent intent = new Intent(VacationDetailsActivity.this, ExcursionDetailsActivity.class);
            intent.putExtra("vacationID", vacationID);
            startActivity(intent);
        });

        Button shareButton = findViewById(R.id.shareVacationButton);

        shareButton.setOnClickListener(v -> shareVacation());

        startDateEditText.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        String date = (month + 1) + "/" + dayOfMonth + "/" + (year % 100);

                        startDateEditText.setText(date);

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        endDateEditText.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        String date = (month + 1) + "/" + dayOfMonth + "/" + (year % 100);

                        endDateEditText.setText(date);

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            ).show();
        });
    }

    private void saveVacation() {

        // REQ B: Security - input sanitization and validation to prevent malformed or malicious user input
        String title = titleEditText.getText().toString().trim();
        String hotel = hotelEditText.getText().toString().trim();
        String startDate = startDateEditText.getText().toString().trim();
        String endDate = endDateEditText.getText().toString().trim();

        // Prevent extremely long inputs
        if (title.length() > 50) {
            Toast.makeText(this, "Title too long (max 50 characters)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (hotel.length() > 50) {
            Toast.makeText(this, "Hotel name too long (max 50 characters)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show();
            return;
        }

        String format = "MM/dd/yy";
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.US);

        try {

            Date start = sdf.parse(startDate);
            Date end = sdf.parse(endDate);

            if (end.before(start)) {
                Toast.makeText(this,
                        "End date must be after start date",
                        Toast.LENGTH_LONG).show();
                return;
            }

        } catch (ParseException e) {

            Toast.makeText(this,
                    "Invalid date format (MM/dd/yy)",
                    Toast.LENGTH_LONG).show();

            return;
        }

        if (vacationID == -1) {

            Vacation vacation =
                    new Vacation(title, hotel, startDate, endDate);

            repository.insert(vacation);

        } else {

            currentVacation.setTitle(title);
            currentVacation.setHotel(hotel);
            currentVacation.setStartDate(startDate);
            currentVacation.setEndDate(endDate);

            repository.update(currentVacation);
        }

        scheduleAlert(startDate, title + " vacation starting");

        scheduleAlert(endDate, title + " vacation ending");

        finish();


    }
    private void loadExcursions() {

        if (vacationID != -1) {

            List<Excursion> excursions =
                    excursionRepository.getExcursionsForVacation(vacationID);

            ExcursionAdapter adapter = new ExcursionAdapter(excursions);

            excursionRecyclerView.setAdapter(adapter);
        }
    }

    protected void onResume() {
        super.onResume();
        loadExcursions();
    }

    private void shareVacation() {

        List<Excursion> excursions =
                excursionRepository.getExcursionsForVacation(vacationID);

        StringBuilder details = new StringBuilder();

        details.append(currentVacation.getTitle()).append("\n");
        details.append(currentVacation.getHotel()).append("\n");
        details.append(currentVacation.getStartDate())
                .append(" - ")
                .append(currentVacation.getEndDate())
                .append("\n\nExcursions:\n");

        for (Excursion e : excursions) {
            details.append(e.getTitle())
                    .append(" ")
                    .append(e.getDate())
                    .append("\n");
        }

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");

        intent.putExtra(Intent.EXTRA_SUBJECT,
                currentVacation.getTitle());

        intent.putExtra(Intent.EXTRA_TEXT,
                details.toString());

        startActivity(Intent.createChooser(intent,
                "Share Vacation"));
    }

    private void scheduleAlert(String dateString, String message) {

        try {

            // Convert the date string into a Date object
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy", Locale.US);
            Date alertDate = sdf.parse(dateString);

            // Create intent for the receiver
            Intent intent = new Intent(this, NotificationReceiver.class);
            intent.putExtra("message", message);

            // Create PendingIntent
            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    (int) System.currentTimeMillis(),
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
            );

            // Get AlarmManager
            AlarmManager alarmManager =
                    (AlarmManager) getSystemService(Context.ALARM_SERVICE);

            // Schedule the alert
            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    alertDate.getTime(),
                    pendingIntent
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createNotificationChannel() {

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

            CharSequence name = "Vacation Alerts";
            String description = "Vacation start and end alerts";
            int importance = NotificationManager.IMPORTANCE_HIGH;

            NotificationChannel channel =
                    new NotificationChannel("vacation_channel", name, importance);

            channel.setDescription(description);

            NotificationManager notificationManager =
                    getSystemService(NotificationManager.class);

            notificationManager.createNotificationChannel(channel);
        }
    }
}