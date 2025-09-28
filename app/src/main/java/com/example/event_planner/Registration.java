package com.example.event_planner;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registration extends AppCompatActivity {

    EditText n,cn,e,p,event;
    Button s;   @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);

        n=findViewById(R.id.editTextText5);
        cn=findViewById(R.id.editTextText6);
        e=findViewById(R.id.editTextTextEmailAddress2);
        p=findViewById(R.id.editTextPhone2);
        s=findViewById(R.id.button10);
       // event=findViewById(R.id.event);

        s.setOnClickListener(this::addRecord);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void addRecord(View view)
    {
        DBManager db=new DBManager(this);

        String name = n.getText().toString().trim();
        String collegeName = cn.getText().toString().trim();
        String email = e.getText().toString().trim();
        /*String phoneNo = p.getText().toString().trim(); // Ensure this is captured
        String eventName = event.getText().toString().trim();*/

        String res = db.addRecords(name, collegeName, email);

        Toast.makeText(this,res,Toast.LENGTH_LONG).show();
        n.setText("");
        cn.setText("");
        e.setText("");
        p.setText("");
        event.setText("");
    }
}