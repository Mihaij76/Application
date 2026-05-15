package com.example.countryapplication.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

import com.example.countryapplication.R;
import com.example.countryapplication.fragments.CourseListFragment;

public class MyCoursesActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // Setam layout
        setContentView(R.layout.activity_my_courses);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if(savedInstanceState == null)
        {
            loadFragment();
        }
    }

    private void loadFragment()
    {
        CourseListFragment fragment = new CourseListFragment();

        // Cream un Bundle pentru a semnaliza modul "Doar Cursuri Enrolate"
        Bundle args = new Bundle();
        args.putBoolean("ONLY_ENROLLED", true);
        fragment.setArguments(args);

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.my_courses_container, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}