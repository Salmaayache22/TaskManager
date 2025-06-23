package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAdd, btnView, btnDone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // assure-toi que ce layout correspond au fichier donné

        // Récupération des boutons
        btnAdd = findViewById(R.id.addTaskBtn);
        btnView = findViewById(R.id.viewTasksBtn);
        btnDone = findViewById(R.id.completedTasksBtn);

        // Clic sur "Créer une tâche"
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });

        // Clic sur "Voir les tâches"
        btnView.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TaskListActivity.class);
            startActivity(intent);
        });

        // Clic sur "Tâches terminées" (à créer)
        btnDone.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CompletedTasksActivity.class);
            startActivity(intent);
        });
    }
}
