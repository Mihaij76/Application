package com.example.countryapplication.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.Curs;

import java.util.ArrayList;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    // Lista de cursuri
    private ArrayList<Curs> courseList;
    private OnCourseClickListener listener;

    // Interfata pentru a gestiona click-urile
    public interface OnCourseClickListener {
        void onCourseClick(Curs curs);
    }

    public CourseAdapter(ArrayList<Curs> courseList, OnCourseClickListener listener) {
        this.courseList = courseList;
        this.listener = listener;
    }

    // Aceasta metoda actualizeaza lista
    public void updateList(ArrayList<Curs> newList) {
        courseList = new ArrayList<>();
        courseList.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Curs currentCourse = courseList.get(position);
        holder.bind(currentCourse, listener);
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    // Clasa ViewHolder
    public static class CourseViewHolder extends RecyclerView.ViewHolder {

        TextView tvCategory, tvTitle, tvProf, tvDesc;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCourseCategory);
            tvTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvProf = itemView.findViewById(R.id.tvCourseProf);
            tvDesc = itemView.findViewById(R.id.tvCourseDesc);
        }

        public void bind(final Curs curs, final OnCourseClickListener listener) {

            tvTitle.setText(curs.getTitlu());
            tvCategory.setText(curs.getCategorie().toUpperCase());
            tvDesc.setText(curs.getDescriere());

            if (curs.getNumeProfesor() != null && !curs.getNumeProfesor().isEmpty()) {
                tvProf.setText("Prof. " + curs.getNumeProfesor());
            } else {
                tvProf.setText("Prof. ID: " + curs.getProfesorId());
            }

            // Click listener pe tot cardul
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onCourseClick(curs);
                }
            });
        }
    }
}