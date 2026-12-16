package com.example.finalapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import com.example.finalapplication.DatabaseHelper;
import com.example.finalapplication.R;

import java.util.ArrayList;

public class EnrollmentActivity extends Activity {

    CheckBox cb1, cb2, cb3, cb4, cb5, cb6, cb7, cb8;
    TextView txtCredits;
    Button btnSave;
    com.example.finalapplication.DatabaseHelper db;
    int studentId;
    int totalCredits = 0;

    CheckBox[] boxes;

    String[] subjects = {
            "Mobile Application Development",
            "Database Management",
            "Web Application Development",
            "Information Systems",
            "Computer Networks",
            "Software Engineering",
            "Data Structures",
            "Human Computer Interaction"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment);

        db = new DatabaseHelper(this);
        studentId = getIntent().getIntExtra("student_id", -1);

        cb1 = findViewById(R.id.cb1);
        cb2 = findViewById(R.id.cb2);
        cb3 = findViewById(R.id.cb3);
        cb4 = findViewById(R.id.cb4);
        cb5 = findViewById(R.id.cb5);
        cb6 = findViewById(R.id.cb6);
        cb7 = findViewById(R.id.cb7);
        cb8 = findViewById(R.id.cb8);

        boxes = new CheckBox[]{cb1, cb2, cb3, cb4, cb5, cb6, cb7, cb8};

        txtCredits = findViewById(R.id.txtCredits);
        btnSave = findViewById(R.id.btnSave);

        for (CheckBox box : boxes) {
            box.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int credits = 0;

                for (CheckBox cb : boxes) {
                    if (cb.isChecked()) {
                        credits += 3;
                    }
                }

                if (credits > 24) {
                    buttonView.setOnCheckedChangeListener(null);
                    buttonView.setChecked(false);
                    buttonView.setOnCheckedChangeListener((b, checked) -> updateCredits());
                    Toast.makeText(this, "Maximum is 24 credits!",
                            Toast.LENGTH_SHORT).show();
                }

                updateCredits();
            });
        }

        btnSave.setOnClickListener(v -> {
            ArrayList<String> selected = new ArrayList<>();

            for (int i = 0; i < boxes.length; i++) {
                if (boxes[i].isChecked()) {
                    selected.add(subjects[i]);
                }
            }

            if (selected.isEmpty()) {
                Toast.makeText(this, "Please select subjects",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String subjectData = String.join(", ", selected);

            if (db.saveEnrollment(studentId, subjectData, totalCredits)) {
                Toast.makeText(this, "Enrollment saved!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, com.example.finalapplication.SummaryActivity.class);
                intent.putExtra("student_id", studentId);
                startActivity(intent);
            }
        });
    }

    private void updateCredits() {
        totalCredits = 0;

        for (CheckBox cb : boxes) {
            if (cb.isChecked()) {
                totalCredits += 3;
            }
        }

        txtCredits.setText("Total Credits: " + totalCredits + " / 24");
    }
}
