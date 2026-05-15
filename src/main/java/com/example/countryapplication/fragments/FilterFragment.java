package com.example.countryapplication.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.User;
import com.example.countryapplication.database.DatabaseHelper;

import java.util.ArrayList;

public class FilterFragment extends Fragment
{
    public interface FilterListener
    {
        void onFilterApplied(String category, int professorId);
    }

    private Spinner spinnerCategory, spinnerProfessor;
    private Button btnApply;
    private DatabaseHelper dbHelper;
    private ArrayList<User> professorsList;

    public FilterFragment()
    {

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_filter, container, false);

        spinnerCategory = view.findViewById(R.id.spinnerCategory);
        spinnerProfessor = view.findViewById(R.id.spinnerProfessor);
        btnApply = view.findViewById(R.id.btnApplyFilter);
        dbHelper = new DatabaseHelper(getContext());

        //  Populare Spinner Categorii
        ArrayList<String> categories = dbHelper.getAllCategories();
        categories.add(0, "Toate");

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(catAdapter);

        //  Populare Spinner Profesori
        professorsList = dbHelper.getAllProfessors();
        ArrayList<String> profNames = new ArrayList<>();
        profNames.add("Toți"); // Default

        for (User prof : professorsList)
        {
            profNames.add(prof.getNume() + " " + prof.getPrenume());
        }

        ArrayAdapter<String> profAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, profNames);
        spinnerProfessor.setAdapter(profAdapter);

        //  Logica Buton Aplicare
        btnApply.setOnClickListener(v ->
        {
            String selectedCategory = spinnerCategory.getSelectedItem().toString();
            int selectedProfPos = spinnerProfessor.getSelectedItemPosition();

            int profId = -1;
            if (selectedProfPos > 0)
            {
                profId = professorsList.get(selectedProfPos - 1).getId();
            }

            //  datele catre Activitate
            if (getActivity() instanceof FilterListener)
            {
                ((FilterListener) getActivity()).onFilterApplied(selectedCategory, profId);
            }

            // Inchid fragmentul de filtrare
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        return view;
    }
}