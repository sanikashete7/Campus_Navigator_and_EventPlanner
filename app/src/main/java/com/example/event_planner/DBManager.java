package com.example.event_planner;

import static android.content.ContentValues.TAG;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

public class DBManager extends SQLiteOpenHelper
{
    private static final String dbname="event.db";

    public DBManager(Context context)
    {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
     String qry="create table student (name text,college_name text,email text)";
     db.execSQL(qry);
     Log.d(TAG, "Database and table created successfully");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("drop table if exists student");
        onCreate(db);
    }

    public String addRecords(String p1,String p2,String p3)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ContentValues cv=new ContentValues();
        cv.put("name",p1);
        cv.put("college_name",p2);
        cv.put("email",p3);
        /*cv.put("phone_no",p4);
        cv.put("event",p5);*/

        long res=db.insert("student",null,cv);

        if (res == -1) {
            Log.e(TAG, "Failed to insert data");
            return "Insertion failed"; // Return more informative error
        } else {
            Log.d(TAG, "Data inserted successfully");
            return "Successfully submitted";
        }
    }
}
