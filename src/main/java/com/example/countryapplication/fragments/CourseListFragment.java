package com.example.countryapplication.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.countryapplication.R;
import com.example.countryapplication.adapters.CourseAdapter;
import com.example.countryapplication.classes.Curs;
import com.example.countryapplication.database.DatabaseHelper;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class CourseListFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;

    public CourseListFragment() {

    }

    public static CourseListFragment newInstance(String param1, String param2) {
        CourseListFragment fragment = new CourseListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_course_list, container, false);


        RecyclerView recyclerView = view.findViewById(R.id.rvCourseList);

        DatabaseHelper dbHelper = new DatabaseHelper(requireContext());
        ArrayList<Curs> courseList;

        // Verifica arg
        boolean showOnlyEnrolled = false;
        String filterCat = null;
        int filterProfId = -1;

        Bundle args = getArguments();

        if (args != null) {
            if (args.containsKey("ONLY_ENROLLED")) {
                showOnlyEnrolled = args.getBoolean("ONLY_ENROLLED");
            }

            filterCat = args.getString("FILTER_CATEGORY");
            filterProfId = args.getInt("FILTER_PROF_ID", -1);
        }

        // LOGICA DE SELECTIE A DATELOR

        if (showOnlyEnrolled) {
            //  in ecranul "Cursurile Mele"
            SharedPreferences prefs = requireActivity()
                    .getSharedPreferences("ElearningSession", Context.MODE_PRIVATE);
            int studentId = prefs.getInt("USER_ID", -1);

            courseList = dbHelper.getEnrolledCourses(studentId);
        } else if (filterCat != null || filterProfId != -1) {
            //  in Catalog, dar avem filtre active
            courseList = dbHelper.getFilteredCourses(filterCat, filterProfId);
        } else {
            //  Catalog normal
            courseList = dbHelper.getAllCourses();
        }

        // CONFIGURARE ADAPTOR
        CourseAdapter adapter = new CourseAdapter(courseList, new CourseAdapter.OnCourseClickListener() {
            @Override
            public void onCourseClick(Curs curs) {
                // Navigare catre detalii
                Bundle bundle = new Bundle();
                bundle.putSerializable("selected_course", curs);

                CourseDetailFragment fragment = new CourseDetailFragment();
                fragment.setArguments(bundle);

                // Deter containerul corect
                int containerId = R.id.fragment_container;

                if (container != null) {
                    containerId = container.getId();
                }

                if (getActivity() != null) {
                    FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                    transaction.replace(containerId, fragment);
                    transaction.addToBackStack(null);
                    transaction.commit();
                }
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        //  SWIPE TO UNENROLL
        if (showOnlyEnrolled) {
            SharedPreferences prefs = requireActivity()
                    .getSharedPreferences("ElearningSession", Context.MODE_PRIVATE);
            final int currentStudentId = prefs.getInt("USER_ID", -1);

            ItemTouchHelper.SimpleCallback simpleCallback =
                    new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
                        @Override
                        public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                            return false;
                        }

                        @Override
                        public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                            int position = viewHolder.getAdapterPosition();

                            // Identifcurs
                            Curs cursDeSters = courseList.get(position);

                            // sterg din bd
                            dbHelper.unenrollStudent(currentStudentId, cursDeSters.getId());

                            // Lista vizuala
                            courseList.remove(position);
                            adapter.notifyItemRemoved(position);

                            //  Undo
                            Snackbar.make(recyclerView, "Te-ai dezabonat de la " + cursDeSters.getTitlu(), Snackbar.LENGTH_LONG)
                                    .setAction("Undo", new View.OnClickListener() {
                                        @Override
                                        public void onClick(View v) {

                                            dbHelper.enrollStudent(currentStudentId, cursDeSters.getId());


                                            courseList.add(position, cursDeSters);
                                            adapter.notifyItemInserted(position);
                                        }
                                    }).show();
                        }
                    };

            new ItemTouchHelper(simpleCallback).attachToRecyclerView(recyclerView);
        }

        return view;
    }
}