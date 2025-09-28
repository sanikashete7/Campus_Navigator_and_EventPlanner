package com.example.event_planner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Event_Registration extends AppCompatActivity {

    TextView coding,idea,buzz,paper,mirror,gui;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_registration);

        coding=findViewById(R.id.textView25);
        coding.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, coding_master.class);
                startActivity(i);
            }
        });

        idea=findViewById(R.id.textView26);
        idea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, startup_idea.class);
                startActivity(i);
            }
        });

        buzz=findViewById(R.id.textView27);
        buzz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, win_to_buzz.class);
                startActivity(i);
            }
        });

        paper=findViewById(R.id.textView28);
        paper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, paper_presentation.class);
                startActivity(i);
            }
        });

        mirror=findViewById(R.id.textView29);
        mirror.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, mirror_code.class);
                startActivity(i);
            }
        });

        gui=findViewById(R.id.textView30);
        gui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Event_Registration.this, GUI_Programming.class);
                startActivity(i);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}