package com.example.event_planner;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class admin_login extends AppCompatActivity {

    Button l;
    EditText u,p;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_login);

        l=findViewById(R.id.button);
        u=findViewById(R.id.editTextText);
        p=findViewById(R.id.editTextText2);

        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user=u.getText().toString().trim();
                String pass=p.getText().toString().trim();
                if(user.equals("root") && pass.equals("root"))
                {
                    Intent i=new Intent(admin_login.this,admin_page.class);
                    startActivity(i);
                }
                else {
                    Toast.makeText(admin_login.this,"Enter correct credintial",Toast.LENGTH_LONG).show();
                }
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}