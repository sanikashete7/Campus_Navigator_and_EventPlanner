package com.example.event_planner;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import android.annotation.SuppressLint;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;

import com.google.android.material.navigation.NavigationView;

import java.util.Locale;

public class MainHomePage extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    TextView textViewCollegeWebsite;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    public Toolbar toolbar;
    public ActionBarDrawerToggle toggle;
    ImageView map;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_home_page);

        drawerLayout=findViewById(R.id.main);
        navigationView=findViewById(R.id.nav_view);
        toolbar=findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        navigationView.bringToFront();
        toggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);

        textViewCollegeWebsite = findViewById(R.id.textView5);
        textViewCollegeWebsite.setOnClickListener(new View.OnClickListener() {
                                                      @Override
                                                      public void onClick(View v) {
                                                          String url = "https://coe.sveri.ac.in/";
                                                          Intent intent = new Intent(Intent.ACTION_VIEW);
                                                          intent.setData(Uri.parse(url));
                                                          startActivity(intent);
                                                      }
                                                  });

        map=findViewById(R.id.imageView2);
        map.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // SVERI COE Pandharpur, Maharashtra coordinates
                double latitude = 17.6692;
                double longitude = 75.3183;
                // Create a Uri from the coordinates
                String uri = String.format(Locale.ENGLISH, "geo:%f,%f?q=%f,%f(SVERI's College of Engineering)", latitude, longitude, latitude, longitude);
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.guest_details){
                Intent i=new Intent(MainHomePage.this, Guest.class);
                startActivity(i);
        }
        if (item.getItemId()==R.id.previous_year_event){
            Intent i=new Intent(MainHomePage.this, Previous_event.class);
            startActivity(i);
        }
        if (item.getItemId()==R.id.current_event_registration){
            Intent i=new Intent(MainHomePage.this, Event_Registration.class);
            startActivity(i);
        }
        return true;
    }
}