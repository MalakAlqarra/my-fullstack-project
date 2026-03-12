package com.example.finalproject;


import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private List<DoctorModel> doctorList;
    private Context context;

    public DoctorAdapter(List<DoctorModel> doctorList, Context context) {
        this.doctorList = doctorList;
        this.context = context;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        DoctorModel doctor = doctorList.get(position);
        holder.txtName.setText(doctor.getName());
        holder.txtSpecialty.setText(doctor.getSpecialty());
        holder.txtDays.setText("Days: " + doctor.getDays());
        holder.txtHours.setText("Hours: " + doctor.getHours());

        holder.btnBook.setOnClickListener(v -> showBookingDialog(doctor));
    }

    private void showBookingDialog(DoctorModel doctor) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Book Appointment with " + doctor.getName());
        builder.setMessage("Confirm booking?");
        builder.setPositiveButton("Confirm", (dialog, which) -> {
            AppointmentStorage.addAppointment(
                    new AppointmentModel(doctor.getName(), doctor.getSpecialty(), "10/10/2025", "10:00 AM")
            );
            Toast.makeText(context, "Appointment booked!", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    @Override
    public int getItemCount() {
        return doctorList.size();
    }

    public static class DoctorViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtSpecialty, txtDays, txtHours;
        Button btnBook;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtSpecialty = itemView.findViewById(R.id.txtSpecialty);
            txtDays = itemView.findViewById(R.id.txtDays);
            txtHours = itemView.findViewById(R.id.txtHours);
            btnBook = itemView.findViewById(R.id.btnBook);
        }
    }
}
