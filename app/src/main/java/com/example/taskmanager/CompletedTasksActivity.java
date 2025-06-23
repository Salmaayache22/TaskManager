package com.example.taskmanager;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CompletedTasksActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TaskAdapter adapter;
    TaskDatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_completed_tasks);

        getSupportActionBar().setTitle("Tâches terminées");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new TaskDatabaseHelper(this);

        ArrayList<Task> allTasks = db.getAllTasks();
        ArrayList<Task> completedTasks = new ArrayList<>();

        for (Task task : allTasks) {
            if (task.isDone()) {
                completedTasks.add(task);
            }
        }

        adapter = new TaskAdapter(completedTasks, this, db);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
