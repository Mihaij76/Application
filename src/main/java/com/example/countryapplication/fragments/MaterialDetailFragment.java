package com.example.countryapplication.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.Material;

public class MaterialDetailFragment extends Fragment
{

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public MaterialDetailFragment()
    {

    }

    public static MaterialDetailFragment newInstance(String param1, String param2)
    {
        MaterialDetailFragment fragment = new MaterialDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        if (getArguments() != null)
        {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)
    {
        // Inflate layout-ul actualizat
        View view = inflater.inflate(R.layout.fragment_material_detail, container, false);

        TextView tvTitle = view.findViewById(R.id.tvMaterialTitle);
        TextView tvDesc = view.findViewById(R.id.tvMaterialDesc);

        Bundle args = getArguments();

        // Verif pt date
        if(args != null)
        {
            Material material = (Material) args.getSerializable("selected_material");

            if (material != null)
            {
                tvTitle.setText(material.getTitlu());
                tvDesc.setText(material.getDescriere());
            }
        }

        return view;
    }
}