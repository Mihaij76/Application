package com.example.countryapplication.fragments;

import android.app.AlertDialog;
import android.app.DatePickerDialog; 
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.countryapplication.R;
import com.example.countryapplication.activities.AddCourseActivity;
import com.example.countryapplication.activities.AddMaterialActivity;
import com.example.countryapplication.activities.AddSubmissionActivity;
import com.example.countryapplication.activities.MyCoursesActivity;
import com.example.countryapplication.adapters.MaterialAdapter;
import com.example.countryapplication.adapters.SubmissionAdapter;
import com.example.countryapplication.classes.Curs;
import com.example.countryapplication.classes.Material;
import com.example.countryapplication.classes.Submisie;
import com.example.countryapplication.classes.User;
import com.example.countryapplication.database.DatabaseHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar; 
import java.util.Date;
import java.util.Locale;

public class CourseDetailFragment extends Fragment
{
    public CourseDetailFragment() {
      
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState)
    {
        View view = inflater.inflate(R.layout.fragment_course_detail, container, false);

        //    Initializare Elemente UI
        TextView tvTitle = view.findViewById(R.id.tvDetailTitle);
        TextView tvProf = view.findViewById(R.id.tvDetailProf);
        TextView tvCategory = view.findViewById(R.id.tvDetailCategory);
        TextView tvDescription = view.findViewById(R.id.tvDetailDesc);
        Button btnAction = view.findViewById(R.id.btnAction);

        // Elemente Admin (Profesor)
        View layoutProfActions = view.findViewById(R.id.layoutProfActions);
        Button btnEdit = view.findViewById(R.id.btnEditCourse);
        Button btnDelete = view.findViewById(R.id.btnDeleteCourse);
        Button btnAddMaterial = view.findViewById(R.id.btnAddMaterial);
        Button btnAddSubmission = view.findViewById(R.id.btnAddSubmission);

        // RecyclerViews
        RecyclerView rvMaterials = view.findViewById(R.id.rvMaterials);
        RecyclerView rvSubmissions = view.findViewById(R.id.rvSubmissions);

        // Database & Sesiune
        DatabaseHelper dbHelper = new DatabaseHelper(requireContext());
        SharedPreferences prefs = requireActivity().getSharedPreferences("ElearningSession", Context.MODE_PRIVATE);
        int userId = prefs.getInt("USER_ID", -1);
        String userType = prefs.getString("USER_TYPE", "");

        Bundle args = getArguments();

        if(args != null)
        {
            Curs curs = (Curs)(args.getSerializable("selected_course"));

            if (curs != null)
            {
                //    Populare Date Generale
                tvTitle.setText(curs.getTitlu());
                tvCategory.setText(curs.getCategorie());
                tvDescription.setText(curs.getDescriere());

                if (curs.getNumeProfesor() != null)
                    tvProf.setText("Profesor: " + curs.getNumeProfesor());
                else
                    tvProf.setText("Profesor ID: " + curs.getProfesorId());

                //    Lista mat
                ArrayList<Material> materials = dbHelper.getMaterialsForCourse(curs.getId());

                MaterialAdapter matAdapter = new MaterialAdapter(materials,

                        material -> {
                            Bundle bundle = new Bundle();
                            bundle.putSerializable("selected_material", material);
                            MaterialDetailFragment fragment = new MaterialDetailFragment();
                            fragment.setArguments(bundle);

                            int containerId = R.id.fragment_container;
                            if (getActivity() instanceof MyCoursesActivity) {
                                containerId = R.id.my_courses_container;
                            }

                            requireActivity().getSupportFragmentManager().beginTransaction()
                                    .replace(containerId, fragment)
                                    .addToBackStack(null)
                                    .commit();
                        },
                        // CLICK LUNG: Editare
                        material -> {
                            if ("PROFESOR".equals(userType) && curs.getProfesorId() == userId) {
                                showEditMaterialDialog(material);
                            }
                        }
                );
                rvMaterials.setLayoutManager(new LinearLayoutManager(getContext()));
                rvMaterials.setAdapter(matAdapter);


                //    Lista SUBMISII
                ArrayList<Submisie> submissions = dbHelper.getSubmissionsForCourse(curs.getId());

                SubmissionAdapter subAdapter = new SubmissionAdapter(submissions,
                        // CLICK NORMAL: Vizualizare Note / Deadline
                        submisie -> {
                            showGradeViewDialog(submisie, userType, userId, curs);
                        },
                        // CLICK LUNG: Editare (Doar Profesorul cursului)
                        submisie -> {
                            if ("PROFESOR".equals(userType) && curs.getProfesorId() == userId) {
                                showEditSubmissionDialog(submisie);
                            }
                        }
                );
                rvSubmissions.setLayoutManager(new LinearLayoutManager(getContext()));
                rvSubmissions.setAdapter(subAdapter);


                //    Logica Butoane Principale
                if ("PROFESOR".equals(userType) && curs.getProfesorId() == userId)
                {
                    // Mod Profesor
                    btnAction.setVisibility(View.GONE);
                    layoutProfActions.setVisibility(View.VISIBLE);

                    btnDelete.setOnClickListener(v -> {
                        dbHelper.deleteCourse(curs.getId());
                        Toast.makeText(getContext(), "Curs șters!", Toast.LENGTH_SHORT).show();
                        requireActivity().getSupportFragmentManager().popBackStack();
                    });

                    btnEdit.setOnClickListener(v -> {
                        Intent intent = new Intent(getActivity(), AddCourseActivity.class);
                        intent.putExtra("course_to_edit", curs);
                        startActivity(intent);
                    });

                    btnAddMaterial.setOnClickListener(v -> {
                        Intent intent = new Intent(getActivity(), AddMaterialActivity.class);
                        intent.putExtra("course_id", curs.getId());
                        startActivity(intent);
                    });

                    btnAddSubmission.setOnClickListener(v -> {
                        Intent intent = new Intent(getActivity(), AddSubmissionActivity.class);
                        intent.putExtra("course_id", curs.getId());
                        startActivity(intent);
                    });
                }
                else
                {
                    // Mod Student
                    layoutProfActions.setVisibility(View.GONE);
                    if ("PROFESOR".equals(userType)) {
                        btnAction.setVisibility(View.GONE);
                    } else {
                        boolean isEnrolled = dbHelper.isStudentEnrolled(userId, curs.getId());
                        if (isEnrolled) {
                            btnAction.setText("Ești deja înscris");
                            btnAction.setEnabled(false);
                            btnAction.setBackgroundTintList(requireContext().getColorStateList(android.R.color.darker_gray));
                        } else {
                            btnAction.setText("Înscrie-te la Curs");
                            btnAction.setEnabled(true);
                            btnAction.setOnClickListener(v -> {
                                boolean success = dbHelper.enrollStudent(userId, curs.getId());
                                if (success) {
                                    Toast.makeText(getContext(), "Te-ai înscris cu succes!", Toast.LENGTH_SHORT).show();
                                    sendNotification(curs.getTitlu());
                                    btnAction.setText("Ești deja înscris");
                                    btnAction.setEnabled(false);
                                    btnAction.setBackgroundTintList(requireContext().getColorStateList(android.R.color.darker_gray));
                                }
                            });
                        }
                    }
                }
            }
        }
        return view;
    }


    // Dialog Vizualizare Note (Student) & Meniu Notare (Profesor)
    private void showGradeViewDialog(Submisie submisie, String userType, int userId, Curs curs) {
        DatabaseHelper dbHelper = new DatabaseHelper(getContext());
        boolean isLate = false;
        String deadlineStr = submisie.getDeadline();

        try {
            if(deadlineStr != null && !deadlineStr.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("d/M/yyyy", Locale.getDefault());
                if (new Date().after(sdf.parse(deadlineStr))) isLate = true;
            }
        } catch (Exception e) { e.printStackTrace(); }

        String[] detaliiNota = null;
        if (!"PROFESOR".equals(userType)) {
            detaliiNota = dbHelper.getGradeDetails(userId, submisie.getId());
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(submisie.getTitlu());

        StringBuilder sb = new StringBuilder();
        sb.append(" Deadline: ").append(deadlineStr != null ? deadlineStr : "-").append("\n\n");
        sb.append(" Cerință:\n").append(submisie.getDescriere()).append("\n");

        if (detaliiNota != null) {
            sb.append("\n         -\n");
            sb.append(" NOTA: ").append(detaliiNota[0]).append("\n");
            sb.append(" Feedback: ").append(detaliiNota[1]).append("\n");
        } else if (!"PROFESOR".equals(userType)) {
            sb.append("\n         -\n");
            sb.append("Status: Nenotat încă.");
        }

        if (isLate) {
            sb.append("\n\n⚠ TERMEN DEPĂȘIT!");
            builder.setIcon(android.R.drawable.ic_delete);
        } else {
            sb.append("\n\n Termen valid.");
        }

        builder.setMessage(sb.toString());
        builder.setPositiveButton("Închide", null);

        if (!isLate && !"PROFESOR".equals(userType)) {
            builder.setNeutralButton("Încarcă Tema", (d, w) -> Toast.makeText(getContext(), "Upload...", Toast.LENGTH_SHORT).show());
        }

        if ("PROFESOR".equals(userType)) {
            builder.setNeutralButton("Notează Studenți", (d, w) -> showGradingDialog(submisie, curs, dbHelper));
        }
        builder.show();
    }

    //  Dialog Notare (Profesor)
    private void showGradingDialog(Submisie submisie, Curs curs, DatabaseHelper dbHelper) {
        ArrayList<User> students = dbHelper.getEnrolledStudents(curs.getId());
        if (students.isEmpty()) {
            Toast.makeText(getContext(), "Nu sunt studenți înscriși.", Toast.LENGTH_SHORT).show();
            return;
        }
        AlertDialog.Builder gradeDialog = new AlertDialog.Builder(getContext());
        gradeDialog.setTitle("Notează: " + submisie.getTitlu());

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final Spinner studentSpinner = new Spinner(getContext());
        ArrayList<String> studentNames = new ArrayList<>();
        for(User u : students) studentNames.add(u.getNume() + " " + u.getPrenume());
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, studentNames);
        studentSpinner.setAdapter(spinnerAdapter);
        layout.addView(studentSpinner);

        final EditText etNota = new EditText(getContext());
        etNota.setHint("Nota");
        layout.addView(etNota);

        final EditText etFeedback = new EditText(getContext());
        etFeedback.setHint("Feedback");
        layout.addView(etFeedback);

        gradeDialog.setView(layout);

        studentSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> p, View v, int pos, long id) {
                User selStd = students.get(pos);
                String[] dets = dbHelper.getGradeDetails(selStd.getId(), submisie.getId());
                if (dets != null) { etNota.setText(dets[0]); etFeedback.setText(dets[1]); }
                else { etNota.setText(""); etFeedback.setText(""); }
            }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });

        gradeDialog.setPositiveButton("Salvează", (d, w) -> {
            int pos = studentSpinner.getSelectedItemPosition();
            if(pos >= 0 && pos < students.size()) {
                User selStd = students.get(pos);
                dbHelper.saveGrade(selStd.getId(), submisie.getId(), etNota.getText().toString(), etFeedback.getText().toString());
                Toast.makeText(getContext(), "Notă salvată!", Toast.LENGTH_SHORT).show();
            }
        });
        gradeDialog.show();
    }

    //  Dialog Editare MATERIAL
    private void showEditMaterialDialog(Material material) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Editează Material");

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText etTitle = new EditText(getContext());
        etTitle.setHint("Titlu");
        etTitle.setText(material.getTitlu());
        layout.addView(etTitle);

        final EditText etDesc = new EditText(getContext());
        etDesc.setHint("Descriere");
        etDesc.setText(material.getDescriere());
        etDesc.setMinLines(3);
        layout.addView(etDesc);

        builder.setView(layout);

        builder.setPositiveButton("Salvează", (dialog, which) -> {
            DatabaseHelper db = new DatabaseHelper(getContext());
            db.updateMaterial(material.getId(), etTitle.getText().toString(), etDesc.getText().toString());
            Toast.makeText(getContext(), "Material actualizat!", Toast.LENGTH_SHORT).show();
            refreshFragment();
        });

        builder.setNeutralButton("Șterge", (dialog, which) -> {
            DatabaseHelper db = new DatabaseHelper(getContext());
            db.deleteMaterial(material.getId());
            Toast.makeText(getContext(), "Material șters!", Toast.LENGTH_SHORT).show();
            refreshFragment();
        });
        builder.setNegativeButton("Anulează", null);
        builder.show();
    }

    //  Dialog Editare SUBMISIE
    private void showEditSubmissionDialog(Submisie submisie) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Editează Temă");

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final EditText etTitle = new EditText(getContext());
        etTitle.setHint("Titlu");
        etTitle.setText(submisie.getTitlu());
        layout.addView(etTitle);

        final EditText etDesc = new EditText(getContext());
        etDesc.setHint("Cerință");
        etDesc.setText(submisie.getDescriere());
        etDesc.setMinLines(3);
        layout.addView(etDesc);

        final EditText etDeadline = new EditText(getContext());
        etDeadline.setHint("Deadline");
        etDeadline.setText(submisie.getDeadline());
        etDeadline.setFocusable(false);
        etDeadline.setClickable(true);
        layout.addView(etDeadline);

        etDeadline.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            DatePickerDialog dpd = new DatePickerDialog(requireContext(),
                    (view, year, month, dayOfMonth) ->
                            etDeadline.setText(dayOfMonth + "/" + (month + 1) + "/" + year),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
            dpd.show();
        });

        builder.setView(layout);

        builder.setPositiveButton("Salvează", (dialog, which) -> {
            DatabaseHelper db = new DatabaseHelper(getContext());
            db.updateSubmission(submisie.getId(), etTitle.getText().toString(),
                    etDesc.getText().toString(), etDeadline.getText().toString());
            Toast.makeText(getContext(), "Temă actualizată!", Toast.LENGTH_SHORT).show();
            refreshFragment();
        });

        builder.setNeutralButton("Șterge", (dialog, which) -> {
            DatabaseHelper db = new DatabaseHelper(getContext());
            db.deleteSubmission(submisie.getId());
            Toast.makeText(getContext(), "Temă ștearsă!", Toast.LENGTH_SHORT).show();
            refreshFragment();
        });
        builder.setNegativeButton("Anulează", null);
        builder.show();
    }

    //  Notificari
    private void sendNotification(String courseTitle) {
        String channelId = "enrollment_channel";
        Context context = requireContext();

        // Creare Canal
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "Inscrieri Cursuri",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }

        //Verificare și Cerere Permisiuni
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(requireActivity(), new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
                return;
            }
        }

        //  Notificare
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Înscriere Reușită!")
                .setContentText("Te-ai înscris la: " + courseTitle)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);


        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }

    // 6. Refresh Fragment
    private void refreshFragment() {
        if (getParentFragmentManager() != null) {
            getParentFragmentManager().beginTransaction().detach(this).attach(this).commit();
        }
    }
}