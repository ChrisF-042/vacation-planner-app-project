package com.example.D424capstonevacationplanner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.VacationRepository;
import com.example.D424capstonevacationplanner.ui.VacationAdapter;

import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private VacationRepository repository;
    private TextView emptyStateText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        emptyStateText = findViewById(R.id.emptyStateText);

        repository = new VacationRepository(this);

        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Vacation> vacations = repository.getAllVacations();
        if (vacations.isEmpty()) {

            emptyStateText.setVisibility(View.VISIBLE);

        } else {

            emptyStateText.setVisibility(View.GONE);
        }

        VacationAdapter adapter = new VacationAdapter(vacations);
        recyclerView.setAdapter(adapter);

        Button addButton = findViewById(R.id.addVacationButton);

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            startActivity(intent);
        });


    }
    @Override
    protected void onResume() {
        super.onResume();

        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);

        List<Vacation> vacations = repository.getAllVacations();
        VacationAdapter adapter = new VacationAdapter(vacations);

        recyclerView.setAdapter(adapter);
    }

}