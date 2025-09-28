package com.example.event_planner;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBManager2 extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "event.db";
    private static final String TABLE_NAME = "student";

    public DBManager2(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    // Method to fetch all data
    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
