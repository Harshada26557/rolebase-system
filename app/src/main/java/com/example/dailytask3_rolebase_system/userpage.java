package com.example.dailytask3_rolebase_system;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import android.util.TypedValue;

public class userpage extends AppCompatActivity {

    LinearLayout taskListLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userpage);

        taskListLayout = findViewById(R.id.task_list_layout);

        if (admin_page.taskList != null && !admin_page.taskList.isEmpty()) {
            for (Task task : admin_page.taskList) {
                taskListLayout.addView(createTaskCard(this, task));
            }
        } else {
            TextView emptyView = new TextView(this);
            emptyView.setText("No tasks available.");
            emptyView.setPadding(16, 16, 16, 16);
            taskListLayout.addView(emptyView);
        }
    }

    // Helper method to create CardView for each task
    private CardView createTaskCard(Context context, Task task) {
        // Create CardView
        CardView cardView = new CardView(context);
        cardView.setRadius(16);
        cardView.setCardElevation(8);
        cardView.setUseCompatPadding(true);

        // Card layout parameters
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 32);
        cardView.setLayoutParams(cardParams);

        // Create internal LinearLayout
        LinearLayout contentLayout = new LinearLayout(context);
        contentLayout.setOrientation(LinearLayout.VERTICAL);
        contentLayout.setPadding(32, 32, 32, 32);

        // Task ID
        TextView idText = new TextView(context);
        idText.setText("ID: " + task.getId());
        idText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        contentLayout.addView(idText);

        // Title
        TextView titleText = new TextView(context);
        titleText.setText("Title: " + task.getTitle());
        titleText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        contentLayout.addView(titleText);

        // Description
        TextView descText = new TextView(context);
        descText.setText("Description: " + task.getDescription());
        descText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        contentLayout.addView(descText);

        // Add inner layout to CardView
        cardView.addView(contentLayout);

        return cardView;
    }
}
