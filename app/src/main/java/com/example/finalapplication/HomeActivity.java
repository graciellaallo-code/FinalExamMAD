package com.example.finalapplication;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class HomeActivity extends Activity {

    TextView txtWelcome;
    Button btnEnrollment, btnSummary, btnLogout;
    DatabaseHelper db;
    int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        db = new DatabaseHelper(this);
        studentId = getIntent().getIntExtra("student_id", -1);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnEnrollment = findViewById(R.id.btnEnrollment);
        btnSummary = findViewById(R.id.btnSummary);
        btnLogout = findViewById(R.id.btnLogout);

        Cursor cursor = db.getStudent(studentId);

        if (cursor.moveToFirst()) {
            txtWelcome.setText("Welcome, " + cursor.getString(1) + "!");
        }
        cursor.close();

        btnEnrollment.setOnClickListener(v -> {
            Intent intent = new Intent(this, com.example.finalapplication.EnrollmentActivity.class);
            intent.putExtra("student_id", studentId);
            startActivity(intent);
        });

        btnSummary.setOnClickListener(v -> {
            Intent intent = new Intent(this, com.example.finalapplication.SummaryActivity.class);
            intent.putExtra("student_id", studentId);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, com.example.finalapplication.MainActivity.class));
            finish();
        });
    }
}
