package com.example.event_planner;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignInPage extends AppCompatActivity {

    Button signin;
    EditText Email,Pass,Name,phone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in_page);

        signin=findViewById(R.id.button3);
        Email=findViewById(R.id.editTextTextEmailAddress);
        Pass=findViewById(R.id.editTextText4);
        Name=findViewById(R.id.editTextText3);
        phone=findViewById(R.id.editTextPhone);


        signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email_id=Email.getText().toString().trim();
                String password=Pass.getText().toString().trim();
                String name=Name.getText().toString().trim();
                String ph=phone.getText().toString().trim();

                if( name.isEmpty() || ph.isEmpty() || email_id.isEmpty() || password.isEmpty())
                {
                    Toast.makeText(getApplicationContext(),"Please enter crenditial",Toast.LENGTH_LONG).show();
                }
 String phonePattern = "\\d{10}$";
        if (!ph.matches(phonePattern)) {
            Toast.makeText(getApplicationContext(), "Enter a valid 10-digit phone number", Toast.LENGTH_LONG).show();
            return;
        }

        // Validate email
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
        if (!email_id.matches(emailPattern)) {
            Toast.makeText(getApplicationContext(), "Enter a valid email address", Toast.LENGTH_LONG).show();
            return;
        }

        // Validate password (At least 1 uppercase letter, 1 symbol, and 1 digit, with a minimum length of 6)
        String passwordPattern = "^(?=.*[A-Z])(?=.*[!@#$%^&*(),.?\":{}|<>])(?=.*\\d)[A-Za-z\\d!@#$%^&*(),.?\":{}|<>]{6,}$";
        if (!password.matches(passwordPattern)) {
            Toast.makeText(getApplicationContext(), "Password must contain at least 1 uppercase letter, 1 symbol, 1 digit, and be at least 6 characters long", Toast.LENGTH_LONG).show();
            return;
        }
                else {
                    addRecord();
                    Intent i = new Intent(SignInPage.this, MainActivity.class);
                    i.putExtra("message_email", email_id);
                    i.putExtra("message_password", password);
                    startActivity(i);
               }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void addRecord()
    {
        DBManager1 db1=new DBManager1(this);
        String res=db1.addRecords(Name.getText().toString(),Email.getText().toString(),Pass.getText().toString());

        Toast.makeText(this,res,Toast.LENGTH_LONG).show();
        Name.setText("Name");
        Email.setText("Email ");
        Pass.setText("Paswword ");
    }
}