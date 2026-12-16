package com.example.finalapplication;

import android.app.Activity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class SummaryActivity extends Activity {

    TextView txtSummary;
    Button btnBack;
    DatabaseHelper db;
    int studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        db = new DatabaseHelper(this);
        studentId = getIntent().getIntExtra("student_id", -1);

        txtSummary = findViewById(R.id.txtSummary);
        btnBack = findViewById(R.id.btnBack);

        Cursor cursor = db.getEnrollment(studentId);

        if (cursor.moveToFirst()) {
            String subjects = cursor.getString(2);
            int credits = cursor.getInt(3);

            txtSummary.setText(
                    "Selected Subjects:\n\n" + subjects +
                            "\n\nTotal Credits: " + credits + " / 24"
            );
        } else {
            txtSummary.setText("You have not enrolled in any subjects yet.");
        }

        cursor.close();

        btnBack.setOnClickListener(v -> finish());
    }
}
