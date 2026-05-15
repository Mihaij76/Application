package com.example.countryapplication.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.countryapplication.R;
import com.example.countryapplication.classes.Curs;
import com.example.countryapplication.database.DatabaseHelper;

public class AddCourseActivity extends AppCompatActivity
{
    private EditText etTitle, etCategory, etDesc;
    private Button btnSave;
    private TextView tvHeader;
    private DatabaseHelper dbHelper;

    private Curs courseToEdit = null;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        // Initializare UI
        tvHeader = findViewById(R.id.textViewHeader);
        etTitle = findViewById(R.id.etCourseTitle);
        etCategory = findViewById(R.id.etCourseCategory);
        etDesc = findViewById(R.id.etCourseDesc);
        btnSave = findViewById(R.id.btnSaveCourse);
        dbHelper = new DatabaseHelper(this);

        // --- VERIFICAM DACA SUNTEM IN MODUL EDITARE ---
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("course_to_edit"))
        {
            courseToEdit = (Curs) extras.getSerializable("course_to_edit");
        }

        if (courseToEdit != null)
        {
            etTitle.setText(courseToEdit.getTitlu());
            etCategory.setText(courseToEdit.getCategorie());
            etDesc.setText(courseToEdit.getDescriere());
            btnSave.setText("Actualizează Cursul");
        }

        btnSave.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                saveOrUpdateCourse();
            }
        });
    }

    private void saveOrUpdateCourse()
    {
        String title = etTitle.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        if (title.isEmpty() || category.isEmpty() || desc.isEmpty())
        {
            Toast.makeText(this, "Completează toate câmpurile!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (courseToEdit != null)
        {
            // UPDATE
            boolean success = dbHelper.updateCourse(courseToEdit.getId(), title, desc, category);
            if (success)
            {
                Toast.makeText(this, "Curs actualizat!", Toast.LENGTH_SHORT).show();
                finish();
            }
            else
            {
                Toast.makeText(this, "Eroare la actualizare.", Toast.LENGTH_SHORT).show();
            }
        }
        else
        {
            // INSERT
            SharedPreferences prefs = getSharedPreferences("ElearningSession", MODE_PRIVATE);
            int profId = prefs.getInt("USER_ID", -1);

            if (profId == -1) return;

            long id = dbHelper.addCourse(title, desc, category, profId);
            if (id != -1)
            {
                Toast.makeText(this, "Curs adăugat!", Toast.LENGTH_SHORT).show();
                sendNotification("Curs Creat", "Ai creat cu succes cursul: " + title);
                finish();
            }
            else
            {
                Toast.makeText(this, "Eroare la salvare.", Toast.LENGTH_SHORT).show();
            }
        }
    }
    private void sendNotification(String title, String message) {
        String channelId = "professor_actions_channel";

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            android.app.NotificationChannel channel = new android.app.NotificationChannel(
                    channelId,
                    "Actiuni Profesor",
                    android.app.NotificationManager.IMPORTANCE_DEFAULT
            );
            android.app.NotificationManager manager = getSystemService(android.app.NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            if (androidx.core.content.ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                androidx.core.app.ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 101);
                return;
            }
        }


        androidx.core.app.NotificationCompat.Builder builder = new androidx.core.app.NotificationCompat.Builder(this, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(message)
                .setPriority(androidx.core.app.NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        androidx.core.app.NotificationManagerCompat notificationManager = androidx.core.app.NotificationManagerCompat.from(this);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}