package com.rafael.tarefa

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.rafael.tarefa.databinding.FragmentTasksBinding

class TasksFragment : Fragment() {

    private var _binding: FragmentTasksBinding? = null
    private val binding get() = _binding!!
    private lateinit var databaseHelper: TaskDatabaseHelper
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d("TasksFragment", "onCreate chamado")
        _binding = FragmentTasksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        databaseHelper = TaskDatabaseHelper(requireContext())

        setupRecyclerView()
        loadTasks()
        showTaskCount()

        binding.buttonAddTask.setOnClickListener {
            addExampleTask()
        }
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            tasks = emptyList(),
            onTaskClick = { task -> showEditTaskDialog(task) },
            onTaskLongClick = { task -> showDeleteConfirmationDialog(task) }
        )
        binding.recyclerTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerTasks.adapter = taskAdapter
    }

    private fun loadTasks() {
        val tasks = databaseHelper.getAllTasks()
        taskAdapter.updateTasks(tasks)
    }

    private fun addExampleTask() {
        val result = databaseHelper.insertTask(
            title = "Estudar Kotlin",
            description = "Praticar SQLiteOpenHelper"
        )
        if (result != -1L) {
            Toast.makeText(requireContext(), "Tarefa cadastrada com sucesso!", Toast.LENGTH_SHORT).show()
            loadTasks()
        } else {
            Toast.makeText(requireContext(), "Erro ao cadastrar tarefa", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showEditTaskDialog(task: Task) {
        val inputTitle = EditText(requireContext())
        inputTitle.hint = "Título"
        inputTitle.setText(task.title)

        val inputDescription = EditText(requireContext())
        inputDescription.hint = "Descrição"
        inputDescription.setText(task.description)

        val container = LinearLayout(requireContext())
        container.orientation = LinearLayout.VERTICAL
        container.setPadding(50, 20, 50, 0)
        container.addView(inputTitle)
        container.addView(inputDescription)

        AlertDialog.Builder(requireContext())
            .setTitle("Editar tarefa")
            .setView(container)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Salvar") { _, _ ->
                val updatedTask = Task(
                    id = task.id,
                    title = inputTitle.text.toString(),
                    description = inputDescription.text.toString()
                )
                updateTask(updatedTask)
            }
            .show()
    }

    private fun updateTask(task: Task) {
        val result = databaseHelper.updateTask(task)
        if (result > 0) {
            Toast.makeText(requireContext(), "Tarefa atualizada com sucesso!", Toast.LENGTH_SHORT).show()
            loadTasks()
        } else {
            Toast.makeText(requireContext(), "Erro ao atualizar tarefa", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showTaskCount() {
        val tasks = databaseHelper.getAllTasks()
        Toast.makeText(
            requireContext(),
            "Você tem ${tasks.size} tarefa(s) cadastrada(s)",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun showDeleteConfirmationDialog(task: Task) {
        AlertDialog.Builder(requireContext())
            .setTitle("Excluir tarefa")
            .setMessage("Deseja excluir a tarefa \"${task.title}\"?")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Excluir") { _, _ -> deleteTask(task) }
            .show()
    }

    private fun deleteTask(task: Task) {
        val result = databaseHelper.deleteTask(task.id)
        if (result > 0) {
            Toast.makeText(requireContext(), "Tarefa excluída com sucesso!", Toast.LENGTH_SHORT).show()
            loadTasks()
        } else {
            Toast.makeText(requireContext(), "Erro ao excluir tarefa", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("TasksFragment", "onStart chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d("TasksFragment", "onResume chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("TasksFragment", "onPause chamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d("TasksFragment", "onStop chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("TasksFragment", "onDestroy chamado")
        _binding = null
    }
}