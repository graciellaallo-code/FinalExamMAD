package com.example.finalapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends Activity {

    EditText name, email, password;
    Button btnCreate;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = new DatabaseHelper(this);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnCreate = findViewById(R.id.btnCreate);

        btnCreate.setOnClickListener(v -> {
            String studentName = name.getText().toString().trim();
            String studentEmail = email.getText().toString().trim();
            String studentPassword = password.getText().toString();

            if (studentName.isEmpty() || studentEmail.isEmpty()
                    || studentPassword.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            boolean success = db.registerStudent(
                    studentName, studentEmail, studentPassword);

            if (success) {
                Toast.makeText(this, "Account created successfully",
                        Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Registration failed. Email may already exist.",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
