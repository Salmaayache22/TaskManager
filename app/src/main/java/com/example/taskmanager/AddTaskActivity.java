package com.example.taskmanager;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {

    EditText taskInput, dateInput, timeInput;
    Button saveBtn;
    TaskDatabaseHelper db;

    String selectedDate = "";
    String selectedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        getSupportActionBar().setTitle("Créer une tâche");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        db = new TaskDatabaseHelper(this);

        taskInput = findViewById(R.id.taskInput);
        dateInput = findViewById(R.id.dateInput);
        timeInput = findViewById(R.id.timeInput);
        saveBtn = findViewById(R.id.saveBtn);

        dateInput.setOnClickListener(v -> showDatePicker());
        timeInput.setOnClickListener(v -> showTimePicker());

        saveBtn.setOnClickListener(v -> {
            String title = taskInput.getText().toString().trim();
            if (!title.isEmpty()) {
                String fullInfo = title;
                if (!selectedDate.isEmpty()) fullInfo += " - " + selectedDate;
                if (!selectedTime.isEmpty()) fullInfo += " à " + selectedTime;

                db.addTask(fullInfo);
                Toast.makeText(this, "Tâche enregistrée", Toast.LENGTH_SHORT).show();

                // ✅ Rediriger vers TaskListActivity
                Intent intent = new Intent(AddTaskActivity.this, TaskListActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Veuillez entrer un nom de tâche", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR), m = c.get(Calendar.MONTH), d = c.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(this, (view, year, month, day) -> {
            selectedDate = day + "/" + (month + 1) + "/" + year;
            dateInput.setText(selectedDate);
        }, y, m, d).show();
    }

    private void showTimePicker() {
        final Calendar c = Calendar.getInstance();
        int h = c.get(Calendar.HOUR_OF_DAY), min = c.get(Calendar.MINUTE);

        new TimePickerDialog(this, (view, hour, minute) -> {
            selectedTime = String.format("%02d:%02d", hour, minute);
            timeInput.setText(selectedTime);
        }, h, min, true).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
