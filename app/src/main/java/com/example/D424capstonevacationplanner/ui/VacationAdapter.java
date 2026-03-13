package com.example.D424capstonevacationplanner.ui;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D424capstonevacationplanner.R;
import com.example.D424capstonevacationplanner.VacationDetailsActivity;
import com.example.D424capstonevacationplanner.entities.Vacation;

import java.util.List;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {

    private List<Vacation> vacationList;

    // Allows updating RecyclerView data (used by search feature)
    public void setVacations(List<Vacation> vacations) {
        this.vacationList = vacations;
        notifyDataSetChanged();
    }


    public VacationAdapter(List<Vacation> vacationList) {
        this.vacationList = vacationList;
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.vacation_list_item, parent, false);
        return new VacationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position) {

        Vacation currentVacation = vacationList.get(position);

        holder.title.setText(currentVacation.getTitle());
        holder.hotel.setText(currentVacation.getHotel());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), VacationDetailsActivity.class);
            intent.putExtra("vacationID", currentVacation.getVacationId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return vacationList == null ? 0 : vacationList.size();
    }
    static class VacationViewHolder extends RecyclerView.ViewHolder {

        TextView title;
        TextView hotel;
        TextView dates;

        public VacationViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.vacationTitle);
            hotel = itemView.findViewById(R.id.vacationHotel);
            dates = itemView.findViewById(R.id.vacationDates);
        }
    }
}