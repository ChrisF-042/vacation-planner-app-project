package com.example.D424capstonevacationplanner.ui;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D424capstonevacationplanner.ExcursionDetailsActivity;
import com.example.D424capstonevacationplanner.R;
import com.example.D424capstonevacationplanner.entities.Excursion;

import java.util.List;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {

    private List<Excursion> excursionList;

    public ExcursionAdapter(List<Excursion> excursionList) {
        this.excursionList = excursionList;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.excursion_list_item, parent, false);

        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {

        Excursion excursion = excursionList.get(position);

        holder.title.setText(excursion.getTitle());
        holder.date.setText(excursion.getDate());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ExcursionDetailsActivity.class);
            intent.putExtra("excursionID", excursion.getExcursionId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return excursionList.size();
    }

    static class ExcursionViewHolder extends RecyclerView.ViewHolder {

        TextView title;
        TextView date;

        public ExcursionViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.excursionTitle);
            date = itemView.findViewById(R.id.excursionDate);
        }
    }
}