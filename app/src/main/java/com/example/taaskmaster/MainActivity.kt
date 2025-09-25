package com.example.taaskmaster

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    private lateinit var taskAdapter: TaskAdapter
    private val taskList = mutableListOf<Task>()

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etDescription = findViewById<EditText>(R.id.etDescription)
        val etTime = findViewById<EditText>(R.id.etTime)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val rvTasks = findViewById<RecyclerView>(R.id.rvTasks)

        // Configurar RecyclerView con editar y eliminar
        taskAdapter = TaskAdapter(
            taskList,
            onEdit = { task, position -> showEditDialog(task, position) },
            onDelete = { position ->
                taskList.removeAt(position)
                taskAdapter.notifyItemRemoved(position)
                Toast.makeText(this, "Tarea eliminada", LENGTH_SHORT).show()
            }
        )

        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = taskAdapter

        // Botón agregar
        btnAdd.setOnClickListener {
            val desc = etDescription.text.toString().trim()
            val time = etTime.text.toString().trim()

            if (desc.isNotEmpty() && time.isNotEmpty()) {
                val task = Task(description = desc, time = time)
                taskList.add(task)
                taskAdapter.notifyItemInserted(taskList.size - 1)

                etDescription.text.clear()
                etTime.text.clear()
            } else {
                Toast.makeText(this, "Completa todos los campos", LENGTH_SHORT).show()
            }
        }

        // Botón cancelar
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
                Toast.makeText(this, "Tarea actualizada", LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
