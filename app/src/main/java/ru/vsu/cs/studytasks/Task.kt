package ru.vsu.cs.studytasks

data class Task(
    val id: Long,
    val title: String,
    val subject: String,
    val done: Boolean = false,
)

enum class TaskFilter(val label: String) {
    ALL("Все"),
    ACTIVE("Активные"),
    DONE("Готовые"),
}

data class TasksUiState(
    val tasks: List<Task> = emptyList(),
    val filter: TaskFilter = TaskFilter.ALL,
) {
    val visibleTasks: List<Task>
        get() = when (filter) {
            TaskFilter.ALL -> tasks
            TaskFilter.ACTIVE -> tasks.filterNot { it.done }
            TaskFilter.DONE -> tasks.filter { it.done }
        }

    val doneCount: Int get() = tasks.count { it.done }
}
