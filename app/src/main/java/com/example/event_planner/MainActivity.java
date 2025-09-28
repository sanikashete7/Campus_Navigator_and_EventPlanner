package com.example.event_planner;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button sign_in,login;
    EditText email,pass;
    private DBManager1 dbHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sign_in=findViewById(R.id.button2);
        email=findViewById(R.id.editTextText);
        pass=findViewById(R.id.editTextText2);
        dbHelper = new DBManager1(this);

        sign_in.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(MainActivity.this, SignInPage.class);
                startActivity(i);
            }
        });

        login=findViewById(R.id.button);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String e = email.getText().toString().trim();
                String password = pass.getText().toString().trim();

                if (validateLogin(e, password)) {
                    // Login successful, redirect to next activity
                    Intent intent = new Intent(MainActivity.this, MainHomePage.class);
                    startActivity(intent);
                    finish();
                } else {
                    // Login failed, show error message
                    Toast.makeText(MainActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
                }
            }
        });
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private boolean validateLogin(String email, String password) {
        // Query the database for matching email and password
        Cursor cursor = dbHelper.getUserByEmailAndPassword(email, password);

        if (cursor != null && cursor.moveToFirst()) {
            cursor.close();
            return true; // Login success
        }
        if (cursor != null) {
            cursor.close();
        }
        return false; // Login failed
    }
}
