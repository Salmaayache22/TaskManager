package com.example.taskmanager;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TaskListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TaskAdapter adapter;
    TaskDatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        getSupportActionBar().setTitle("Toutes les tâches");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new TaskDatabaseHelper(this);

        // ✅ Récupérer uniquement les tâches NON terminées
        ArrayList<Task> pendingTasks = new ArrayList<>();
        for (Task task : db.getAllTasks()) {
            if (!task.isDone()) {
                pendingTasks.add(task);
            }
        }

        adapter = new TaskAdapter(pendingTasks, this, db);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
