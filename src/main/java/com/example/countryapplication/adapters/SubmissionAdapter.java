package com.example.countryapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.Submisie;

import java.util.ArrayList;

public class SubmissionAdapter extends RecyclerView.Adapter<SubmissionAdapter.SubmissionViewHolder> {

    private ArrayList<Submisie> submissionList;

    private OnSubmissionClickListener listener;
    private OnSubmissionLongClickListener longListener;

    public interface OnSubmissionClickListener {
        void onSubmissionClick(Submisie submisie);
    }

    public interface OnSubmissionLongClickListener {
        void onSubmissionLongClick(Submisie submisie);
    }

    //Constructor Actualizat
    public SubmissionAdapter(ArrayList<Submisie> submissionList, OnSubmissionClickListener listener, OnSubmissionLongClickListener longListener) {
        this.submissionList = submissionList;
        this.listener = listener;
        this.longListener = longListener;
    }

    @NonNull
    @Override
    public SubmissionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_submission, parent, false);
        return new SubmissionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubmissionViewHolder holder, int position) {
        Submisie currentSubmisie = submissionList.get(position);
        holder.bind(currentSubmisie);
    }

    @Override
    public int getItemCount() {
        if (submissionList == null) {
            return 0;
        }
        return submissionList.size();
    }

    class SubmissionViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle;

        public SubmissionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvSubmissionListTitle);
        }

        void bind(final Submisie submisie) {
            tvTitle.setText(submisie.getTitlu());

            // Click Normal
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onSubmissionClick(submisie);
                    }
                }
            });

            //  CLICK LUNG
            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    if (longListener != null) {
                        longListener.onSubmissionLongClick(submisie);
                        return true;
                    }
                    return false;
                }
            });
        }
    }
}