package com.example.countryapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentTransaction;

import com.example.countryapplication.R;
import com.example.countryapplication.fragments.CourseListFragment;
import com.example.countryapplication.fragments.FilterFragment;

// Implementam interfata FilterListener pentru a primi datele de filtrare
public class CatalogActivity extends AppCompatActivity implements FilterFragment.FilterListener
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_catalog);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Incarcam lista initiala (fara filtre)
        if(savedInstanceState == null)
        {
            loadInitialFragment();
        }

        // Butonul Cursurile Mele
        Button btnMyCourses = findViewById(R.id.btnMyCourses);
        btnMyCourses.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Intent intent = new Intent(CatalogActivity.this, MyCoursesActivity.class);
                startActivity(intent);
            }
        });

        // Butonul Filtreaza
        Button btnFilter = findViewById(R.id.btnFilter);
        btnFilter.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                // Deschidem fragmentul de filtrare peste lista curenta
                FilterFragment filterFragment = new FilterFragment();
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                transaction.add(R.id.fragment_container, filterFragment);
                transaction.addToBackStack(null); // Permite butonul Back sa inchida filtrul
                transaction.commit();
            }
        });
        Button btnAddCourse = findViewById(R.id.btnAddCourse);

        // Verificam tipul utilizatorului
        android.content.SharedPreferences prefs = getSharedPreferences("ElearningSession", MODE_PRIVATE);
        String userType = prefs.getString("USER_TYPE", "");

        if ("PROFESOR".equals(userType))
        {
            // Daca e profesor, facem butonul vizibil
            btnAddCourse.setVisibility(View.VISIBLE);

            btnAddCourse.setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View v)
                {
                    Intent intent = new Intent(CatalogActivity.this, AddCourseActivity.class);
                    startActivity(intent);
                }
            });
        }

    }

    private void loadInitialFragment()
    {
        CourseListFragment fragment = new CourseListFragment();
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }

    // Aceasta metoda este apelata cand utilizatorul apasa "Aplica Filtre" in FilterFragment
    @Override
    public void onFilterApplied(String category, int professorId)
    {
        // Reincarcam lista cu parametrii de filtrare
        CourseListFragment fragment = new CourseListFragment();

        Bundle args = new Bundle();
        args.putString("FILTER_CATEGORY", category);
        args.putInt("FILTER_PROF_ID", professorId);
        fragment.setArguments(args);

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
    }
    @Override
    protected void onResume()
    {
        super.onResume();
        // Reincarcam lista pentru a vedea cursurile noi adaugate
        loadInitialFragment();
    }
}