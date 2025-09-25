package com.example.taaskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openWelcome(View v) {
        startActivity(new Intent(this, WelcomeActivity.class));
    }

    public void openWidgets(View v) {
        startActivity(new Intent(this, WidgetsActivity.class));
    }

    public void openConstraint(View v) {
        startActivity(new Intent(this, ConstraintExampleActivity.class));
    }

    public void openTable(View v) {
        startActivity(new Intent(this, TableLayoutActivity.class));
    }

    public void openTasks(View v) {
        startActivity(new Intent(this, TasksActivity.class));
    }
}
