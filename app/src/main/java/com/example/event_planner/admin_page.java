package com.example.event_planner;
import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class admin_page extends AppCompatActivity {

    private DBManager2 dbHelper;
    private TableLayout tableLayout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_page);

        // Initialize TableLayout and database helper
        tableLayout = findViewById(R.id.tableLayout);
        dbHelper = new DBManager2(this);

        // Display data in the table
        displayDataInTable();
    }

    private void displayDataInTable() {
        // Clear the table before adding new rows
        tableLayout.removeAllViews();

        // Get data from SQLite
        Cursor cursor = dbHelper.getAllData();

        // Check if cursor contains rows
        if (cursor.getCount() == 0) {
            // Show message if no data found
            TableRow row = new TableRow(this);
            TextView noDataText = new TextView(this);
            noDataText.setText("No Data Found");
            row.addView(noDataText);
            tableLayout.addView(row);
            return;
        }

        // Create table headers
        TableRow headerRow = new TableRow(this);
        TextView headerName = new TextView(this);
        headerName.setText("Name");
        TextView headerclgName = new TextView(this);
        headerclgName.setText("College Name");
        TextView headerEmail = new TextView(this);
        headerEmail.setText("Email");
        headerRow.addView(headerName);
        headerRow.addView(headerclgName);
        headerRow.addView(headerEmail);
        tableLayout.addView(headerRow);

        // Loop through the cursor and add rows to the table
        while (cursor.moveToNext()) {
            TableRow row = new TableRow(this);
            TextView nameText = new TextView(this);
            TextView clgnameText = new TextView(this);
            TextView emailText = new TextView(this);

            nameText.setText(cursor.getString(0)); // ID column
            clgnameText.setText(cursor.getString(1));
            emailText.setText(cursor.getString(2)); // Name column

            row.addView(nameText);
            row.addView(clgnameText);
            row.addView(emailText);

            tableLayout.addView(row);
        }

        // Close cursor
        cursor.close();
    }
}

