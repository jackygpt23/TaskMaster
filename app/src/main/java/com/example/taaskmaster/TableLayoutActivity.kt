package com.example.taaskmaster

import android.content.Context
import android.os.Bundle
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TableLayoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_table_layout)

        val tableLayout = findViewById<TableLayout>(R.id.tableLayout)
        val tasks = loadTasks(this)

        for (task in tasks) {
            val row = TableRow(this)

            val descText = TextView(this).apply {
                text = task.description
                setPadding(16, 16, 16, 16)
            }

            val timeText = TextView(this).apply {
                text = task.time
                setPadding(16, 16, 16, 16)
            }

            row.addView(descText)
            row.addView(timeText)

            tableLayout.addView(row)
        }
    }

    private fun loadTasks(context: Context): MutableList<Task> {
        val sharedPreferences = context.getSharedPreferences("TaskPrefs", MODE_PRIVATE)
        val json = sharedPreferences.getString("task_list", null)
        val type = object : TypeToken<MutableList<Task>>() {}.type

        return if (json != null) {
            Gson().fromJson(json, type)
        } else {
            mutableListOf()
        }
    }
}

