package com.example.taaskmaster

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import androidx.core.content.edit

class TasksActivity : AppCompatActivity() {

    private lateinit var taskAdapter: TaskAdapter
    private lateinit var taskList: MutableList<Task>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tasks)

        val etDescription = findViewById<EditText>(R.id.etDescription)
        val etTime = findViewById<EditText>(R.id.etTime)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)

        // Cargar tareas guardadas
        taskList = loadTasks(this)

        taskAdapter = TaskAdapter(
            taskList,
            onEdit = { task, position -> showEditDialog(task, position) },
            onDelete = { position ->
                taskList.removeAt(position)
                taskAdapter.notifyItemRemoved(position)
                saveTasks(this, taskList)
                Toast.makeText(this, "Tarea eliminada", LENGTH_SHORT).show()
            }
        )

        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = taskAdapter

        btnAdd.setOnClickListener {
            val desc = etDescription.text.toString().trim()
            val time = etTime.text.toString().trim()

            if (desc.isNotEmpty() && time.isNotEmpty()) {
                val task = Task(description = desc, time = time)
                taskList.add(task)
                taskAdapter.notifyItemInserted(taskList.size - 1)
                saveTasks(this, taskList)

                etDescription.text.clear()
                etTime.text.clear()
            } else {
                Toast.makeText(this, "Completa todos los campos", LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener {
            etDescription.text.clear()
            etTime.text.clear()
        }
    }

    private fun showEditDialog(task: Task, position: Int) {
        val etNewDesc = EditText(this)
        etNewDesc.setText(task.description)

        AlertDialog.Builder(this)
            .setTitle("Editar tarea")
            .setView(etNewDesc)
            .setPositiveButton("Guardar") { _, _ ->
                task.description = etNewDesc.text.toString()
                taskAdapter.notifyItemChanged(position)
                saveTasks(this, taskList)
                Toast.makeText(this, "Tarea actualizada", LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    // Guardar lista de tareas en SharedPreferences
    private fun saveTasks(context: Context, tasks: List<Task>) {
        val sharedPreferences = context.getSharedPreferences("TaskPrefs", MODE_PRIVATE)
        sharedPreferences.edit {
            val json = Gson().toJson(tasks)
            putString("task_list", json)
        }
    }

    // Cargar lista de tareas desde SharedPreferences
    private fun loadTasks(context: Context): MutableList<Task> {
        val sharedPreferences = context.getSharedPreferences("TaskPrefs", MODE_PRIVATE)
        val json = sharedPreferences.getString("task_list", null)
        val type = object : TypeToken<MutableList<Task>>() {}.type

        return if (json != null) {
            Gson().fromJson(json, type)
        } else {
            // Lista vacía si no hay tareas guardadas
            return mutableListOf()
        }
    }
}



