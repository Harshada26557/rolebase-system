package com.example.dailytask3_rolebase_system;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class admin_page extends AppCompatActivity {

        EditText idEditText, titleEditText, descriptionEditText;
        Button addBtn, updateBtn, deleteBtn, viewBtn;
        CardView tasksContainer;

        // Shared task list (static so other activities can access)
        public static List<Task> taskList = new ArrayList<>();

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_admin_page);

            // Bind views
            idEditText = findViewById(R.id.title_id);
            titleEditText = findViewById(R.id.title_edit_text);
            descriptionEditText = findViewById(R.id.description_edit_text);
            addBtn = findViewById(R.id.add_task_button);
            updateBtn = findViewById(R.id.update_task_button);
            deleteBtn = findViewById(R.id.delete_task_button);
            tasksContainer = findViewById(R.id.tasks_container);

            // Add Task
            addBtn.setOnClickListener(v -> {
                int id = getIdInput();
                if (id == -1) return;

                String title = titleEditText.getText().toString().trim();
                String desc = descriptionEditText.getText().toString().trim();

                if (title.isEmpty() || desc.isEmpty()) {
                    Toast.makeText(this, "Title and description required", Toast.LENGTH_SHORT).show();
                    return;
                }

                for (Task task : taskList) {
                    if (task.getId() == id) {
                        Toast.makeText(this, "Task with this ID already exists", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                Task newTask = new Task(id, title, desc);
                taskList.add(newTask);
                Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
                displayAllTasks();
            });

            // Update Task
            updateBtn.setOnClickListener(v -> {
                int id = getIdInput();
                if (id == -1) return;

                String title = titleEditText.getText().toString().trim();
                String desc = descriptionEditText.getText().toString().trim();

                for (Task task : taskList) {
                    if (task.getId() == id) {
                        task.setTitle(title);
                        task.setDescription(desc);
                        Toast.makeText(this, "Task updated", Toast.LENGTH_SHORT).show();
                        displayAllTasks();
                        return;
                    }
                }

                Toast.makeText(this, "Task not found", Toast.LENGTH_SHORT).show();
            });

            // Delete Task
            deleteBtn.setOnClickListener(v -> {
                int id = getIdInput();
                if (id == -1) return;

                Iterator<Task> iterator = taskList.iterator();
                while (iterator.hasNext()) {
                    Task task = iterator.next();
                    if (task.getId() == id) {
                        iterator.remove();
                        Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
                        displayAllTasks();
                        return;
                    }
                }

                Toast.makeText(this, "Task not found", Toast.LENGTH_SHORT).show();
            });

            // View All Tasks in User Page
            viewBtn = new Button(this);
            viewBtn.setText("View All Tasks");
            ((LinearLayout) tasksContainer.getParent()).addView(viewBtn);

            viewBtn.setOnClickListener(v -> {
                Intent intent = new Intent(admin_page.this, userpage.class);
                startActivity(intent);
            });

            // Show existing tasks on startup
            displayAllTasks();
        }

        private int getIdInput() {
            String idStr = idEditText.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "ID required", Toast.LENGTH_SHORT).show();
                return -1;
            }

            try {
                return Integer.parseInt(idStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid ID", Toast.LENGTH_SHORT).show();
                return -1;
            }
        }

        private void displayAllTasks() {
            tasksContainer.removeAllViews();

            for (Task task : taskList) {
                TextView tv = new TextView(this);
                tv.setText("ID: " + task.getId() +
                        "\nTitle: " + task.getTitle() +
                        "\nDescription: " + task.getDescription());
                tv.setPadding(16, 16, 16, 16);
                tv.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
                tv.setTextColor(getResources().getColor(android.R.color.black));

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 20);
                tv.setLayoutParams(params);

                tasksContainer.addView(tv);
            }
        }
    }

