package com.example.countryapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.Material;

import java.util.ArrayList;

public class MaterialAdapter extends RecyclerView.Adapter<MaterialAdapter.MaterialViewHolder>
{
    public interface OnMaterialClickListener
    {
        void onMaterialClick(Material material);
    }

    public interface OnMaterialLongClickListener
    {
        void onMaterialLongClick(Material material);
    }

    private ArrayList<Material> materialsList;
    private OnMaterialClickListener listener;
    private OnMaterialLongClickListener longListener;

    // Constructor
    public MaterialAdapter(ArrayList<Material> materialsList, OnMaterialClickListener listener, OnMaterialLongClickListener longListener)
    {
        this.materialsList = materialsList;
        this.listener = listener;
        this.longListener = longListener;
    }

    @NonNull
    @Override
    public MaterialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_material, parent, false);
        return new MaterialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MaterialViewHolder holder, int position)
    {
        Material material = materialsList.get(position);
        holder.bind(material);
    }

    @Override
    public int getItemCount()
    {
        return (materialsList != null) ? materialsList.size() : 0;
    }

    class MaterialViewHolder extends RecyclerView.ViewHolder
    {
        TextView tvTitle;

        public MaterialViewHolder(@NonNull View itemView)
        {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvMaterialListTitle);
        }

        void bind(final Material material)
        {
            tvTitle.setText(material.getTitlu());

            // Click Normal
            itemView.setOnClickListener(v ->
            {
                if (listener != null)
                {
                    listener.onMaterialClick(material);
                }
            });

            //  CLICK LUNG
            itemView.setOnLongClickListener(v -> {
                if (longListener != null) {
                    longListener.onMaterialLongClick(material);
                    return true;
                }
                return false;
            });
        }
    }
}