package ru.vsu.cs.studytasks

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TasksViewModelTest {

    @Test
    fun `UC-1 add task puts it on top`() {
        val vm = TasksViewModel()
        assertTrue(vm.addTask("  Курсовая  ", "ООП"))
        val first = vm.state.value.tasks.first()
        assertEquals("Курсовая", first.title)
        assertEquals("ООП", first.subject)
    }

    @Test
    fun `UC-1 blank title rejected`() {
        val vm = TasksViewModel()
        val before = vm.state.value.tasks.size
        assertFalse(vm.addTask("   ", "ООП"))
        assertEquals(before, vm.state.value.tasks.size)
    }

    @Test
    fun `UC-2 toggle and filter`() {
        val vm = TasksViewModel()
        val id = vm.state.value.tasks.first { !it.done }.id
        vm.toggleDone(id)
        vm.setFilter(TaskFilter.DONE)
        assertTrue(vm.state.value.visibleTasks.all { it.done })
        assertTrue(vm.state.value.visibleTasks.any { it.id == id })
        vm.setFilter(TaskFilter.ACTIVE)
        assertTrue(vm.state.value.visibleTasks.none { it.done })
    }

    @Test
    fun `UC-3 delete and undo restores position`() {
        val vm = TasksViewModel()
        val original = vm.state.value.tasks
        val target = original[1]
        val (index, removed) = vm.deleteTask(target.id)!!
        assertFalse(vm.state.value.tasks.contains(target))
        vm.restoreTask(index, removed)
        assertEquals(original, vm.state.value.tasks)
    }
}
