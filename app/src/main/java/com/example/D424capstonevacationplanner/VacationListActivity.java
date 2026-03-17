package com.example.D424capstonevacationplanner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D424capstonevacationplanner.entities.Vacation;
import com.example.D424capstonevacationplanner.repository.VacationRepository;
import com.example.D424capstonevacationplanner.ui.VacationAdapter;

import java.util.ArrayList;
import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private VacationRepository repository;
    private TextView emptyStateText;

    private List<Vacation> vacationList;
    private VacationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        emptyStateText = findViewById(R.id.emptyStateText);

        repository = new VacationRepository(this);

        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        vacationList = repository.getAllVacations();

        if (vacationList.isEmpty()) {
            emptyStateText.setVisibility(TextView.VISIBLE);
        } else {
            emptyStateText.setVisibility(TextView.GONE);
        }

        adapter = new VacationAdapter(vacationList);
        recyclerView.setAdapter(adapter);

        Button addButton = findViewById(R.id.addVacationButton);

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            startActivity(intent);
        });

        Button reportButton = findViewById(R.id.reportButton);

        reportButton.setOnClickListener(v -> {

            Intent intent = new Intent(
                    VacationListActivity.this,
                    ReportActivity.class
            );

            startActivity(intent);

        });

        SearchView searchView = findViewById(R.id.searchVacations);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {

            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {

                List<Vacation> filteredList = new ArrayList<>();

                for (Vacation vacation : vacationList) {

                    if (vacation.getTitle().toLowerCase().contains(newText.toLowerCase())) {
                        filteredList.add(vacation);
                    }

                }

                adapter.setVacations(filteredList);

                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        vacationList = repository.getAllVacations();
        adapter.setVacations(vacationList);
        emptyStateText.setVisibility(vacationList.isEmpty() ? TextView.VISIBLE : TextView.GONE);
    }
}