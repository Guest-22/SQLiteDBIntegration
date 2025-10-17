package com.example.sqlitedbintegration;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class MainActivity extends AppCompatActivity {

    // Declaring all the variables.
    private EditText txteCourseName, txteCourseDuration, txteCourseTracks,
            txteCourseDescription;
    private Button btnAddCourse;
    private DBHandler dbHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initializing our variables.
        txteCourseName = findViewById(R.id.txteCourseName);
        txteCourseDuration = findViewById(R.id.txteCourseDuration);
        txteCourseTracks = findViewById(R.id.txteCourseTracks);
        txteCourseDescription = findViewById(R.id.txteCourseDescription);
        btnAddCourse = findViewById(R.id.btnAddCourse);

        // Do this action when add course button is clicked.
        btnAddCourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHandler = new DBHandler(MainActivity.this);

                // Retrieve all inputs from EditText Fields.
                String courseName = txteCourseName.getText().toString();
                String courseDuration = txteCourseDuration.getText().toString();
                String courseTracks = txteCourseTracks.getText().toString();
                String courseDescription = txteCourseDescription.getText().toString();

                // Validate if any of the fields is empty.
                if (courseName.isEmpty() || courseTracks.isEmpty() ||
                        courseDuration.isEmpty() || courseDescription.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter all the data..", Toast.LENGTH_SHORT).show();
                    return; // Stops the code.
                }

                // If all fields are filled, insert the data into our DB.
                dbHandler.addNewCourse(courseName, courseDuration, courseDescription,
                        courseTracks);

                // Display a message for successful data insertion.
                Toast.makeText(MainActivity.this, "Course has been added.",
                        Toast.LENGTH_SHORT).show();
                // Clear all EditText fields.
                txteCourseName.setText("");
                txteCourseDuration.setText("");
                txteCourseTracks.setText("");
                txteCourseDescription.setText("");
            }
        });
    }
}