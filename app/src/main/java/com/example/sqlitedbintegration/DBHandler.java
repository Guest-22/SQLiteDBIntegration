package com.example.sqlitedbintegration;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DBHandler extends SQLiteOpenHelper {

    // Initializing a Database constant.
    private static final String DB_NAME = "coursedb"; // Database name.
    private static final int DB_VERSION = 1; // Version
    private static final String TABLE_NAME = "mycourses"; // Table name.

    // All the necessary columns.
    private static final String ID_COL = "id"; // Primary Key (unique).
    private static final String NAME_COL = "name";
    private static final String DURATION_COL = "duration";
    private static final String DESCRIPTION_COL = "description";
    private static final String TRACKS_COL = "tracks";

    // DB constructor.
    public DBHandler(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Method that sets up the database structure; used in onUpgrade.
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Creating our database structure from tblName to up to their cols/fields.
        String query = "CREATE TABLE " + TABLE_NAME + " ("
                + ID_COL + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + NAME_COL + " TEXT,"
                + DURATION_COL + " TEXT,"
                + DESCRIPTION_COL + " TEXT,"
                + TRACKS_COL + " TEXT)";
        db.execSQL(query); // Executing our sql query statement.
    }

    // Insert method: accepts 4 String arguments to successfully add row/data.
    public void addNewCourse(String courseName, String courseDuration, String courseDescription, String
            courseTracks) {

        // Calling writable method.
        SQLiteDatabase db = this.getWritableDatabase();

        // For storing all of our values/data collected from the constructor.
        ContentValues values = new ContentValues();

        // Adding all the values up to their specified cols/fields.
        values.put(NAME_COL, courseName);
        values.put(DURATION_COL, courseDuration);
        values.put(DESCRIPTION_COL, courseDescription);
        values.put(TRACKS_COL, courseTracks);

        // Inserting the data into our table; creating a row of data.
        db.insert(TABLE_NAME, null, values);

        // Closing the DB connection.
        db.close();
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drops the table if it already exist.
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db); // Recreating the database structure.
    }
}