package com.example.countryapplication.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.countryapplication.R;
import com.example.countryapplication.database.DatabaseHelper;

public class AddMaterialActivity extends AppCompatActivity
{
    private EditText etTitle, etDesc;
    private Button btnSave;
    private DatabaseHelper dbHelper;
    private int courseId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_material);

        etTitle = findViewById(R.id.etMatTitle);
        etDesc = findViewById(R.id.etMatDesc);
        btnSave = findViewById(R.id.btnSaveMaterial);
        dbHelper = new DatabaseHelper(this);

        // Preluam ID-ul cursului
        if (getIntent().hasExtra("course_id"))
        {
            courseId = getIntent().getIntExtra("course_id", -1);
        }

        if (courseId == -1)
        {
            Toast.makeText(this, "Eroare: Cursul nu a fost identificat.", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnSave.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                saveMaterial();
            }
        });
    }

    private void saveMaterial()
    {
        String title = etTitle.getText().toString().trim();
        String desc = etDesc.getText().toString().trim();

        if (title.isEmpty() || desc.isEmpty())
        {
            Toast.makeText(this, "Completează toate câmpurile!", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = dbHelper.addMaterial(title, desc, courseId);

        if (id != -1)
        {
            Toast.makeText(this, "Material adăugat!", Toast.LENGTH_SHORT).show();
            sendNotification("Material Adăugat", "Ai adăugat materialul: " + title);
            finish();
        }
        else
        {
            Toast.makeText(this, "Eroare la salvare.", Toast.LENGTH_SHORT).show();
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