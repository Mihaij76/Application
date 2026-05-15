package com.example.countryapplication.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.countryapplication.R;
import com.example.countryapplication.database.DatabaseHelper;

import java.util.Calendar;

public class AddSubmissionActivity extends AppCompatActivity {

    private EditText etTitle, etDesc, etDeadline;
    private Button btnSave;
    private DatabaseHelper dbHelper;
    private int courseId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_submission);

        // Initializare UI
        etTitle = findViewById(R.id.etSubTitle);
        etDesc = findViewById(R.id.etSubDesc);
        etDeadline = findViewById(R.id.etSubDeadline); // Campul nou pentru data
        btnSave = findViewById(R.id.btnSaveSubmission);
        dbHelper = new DatabaseHelper(this);

        // Preluam ID-ul cursului
        if (getIntent().hasExtra("course_id")) {
            courseId = getIntent().getIntExtra("course_id", -1);
        }

        if (courseId == -1) {
            Toast.makeText(this, "Eroare: Cursul nu a fost identificat.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        //  CALENDAR
        etDeadline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        AddSubmissionActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {

                                String selectedDate = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year;
                                etDeadline.setText(selectedDate);
                            }
                        }, year, month, day);


                datePickerDialog.show();
            }
        });

        //  SALVARE
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSubmission();
            }
        });
    }

    private void saveSubmission() {
        String title = etTitle.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();
        String deadline = etDeadline.getText().toString().trim();

        // Validam ca toate campurile sa fie completate
        if (title.isEmpty() || desc.isEmpty() || deadline.isEmpty()) {
            Toast.makeText(this, "Te rog completează toate câmpurile, inclusiv data limită!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Salvam in baza de date
        long id = dbHelper.addSubmission(title, desc, deadline, courseId);

        if (id != -1) {
            Toast.makeText(this, "Tema a fost adăugată!", Toast.LENGTH_SHORT).show();
            sendNotification("Temă Creată", "Ai adăugat submisia: " + title);
            finish();
        } else {
            Toast.makeText(this, "Eroare la salvarea temei.", Toast.LENGTH_SHORT).show();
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