package com.example.finalapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.database.Cursor;

public class MainActivity extends Activity {

    EditText email, password;
    Button btnLogin, btnRegister;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> {
            String userEmail = email.getText().toString().trim();
            String userPassword = password.getText().toString();

            Cursor cursor = db.loginStudent(userEmail, userPassword);

            if (cursor.moveToFirst()) {
                int studentId = cursor.getInt(0);

                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                intent.putExtra("student_id", studentId);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid email or password",
                        Toast.LENGTH_SHORT).show();
            }

            cursor.close();
        });

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, com.example.finalapplication.RegisterActivity.class)));
    }
}
