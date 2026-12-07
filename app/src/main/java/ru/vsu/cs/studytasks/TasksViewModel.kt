package ru.vsu.cs.studytasks

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TasksViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        TasksUiState(
            tasks = listOf(
                Task(1, "Сдать лабораторную №3", "Мобильная разработка"),
                Task(2, "Прочитать главу про корутины", "Kotlin"),
                Task(3, "Подготовиться к коллоквиуму", "Базы данных", done = true),
            )
        )
    )
    val state: StateFlow<TasksUiState> = _state.asStateFlow()

    private var nextId = 4L

    fun addTask(title: String, subject: String): Boolean {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return false
        val task = Task(nextId++, cleanTitle, subject.trim().ifEmpty { "Без предмета" })
        _state.update { it.copy(tasks = listOf(task) + it.tasks) }
        return true
    }

    fun toggleDone(id: Long) {
        _state.update { s ->
            s.copy(tasks = s.tasks.map { if (it.id == id) it.copy(done = !it.done) else it })
        }
    }

    fun setFilter(filter: TaskFilter) {
        _state.update { it.copy(filter = filter) }
    }

    fun deleteTask(id: Long): Pair<Int, Task>? {
        val index = _state.value.tasks.indexOfFirst { it.id == id }
        if (index < 0) return null
        val removed = _state.value.tasks[index]
        _state.update { s -> s.copy(tasks = s.tasks.filterNot { it.id == id }) }
        return index to removed
    }

    fun restoreTask(index: Int, task: Task) {
        _state.update { s ->
            val list = s.tasks.toMutableList()
            list.add(index.coerceIn(0, list.size), task)
            s.copy(tasks = list)
        }
    }
}
