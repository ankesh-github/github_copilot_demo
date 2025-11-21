package com.ankesh.githubcopilot;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerTest {

    @Test
    void addTask_addsTaskWithCorrectDescriptionAndNotDone() {
        TaskManager manager = new TaskManager();
        List<TaskManager.Task> tasks = manager.addTask("Test task");
        assertEquals(1, tasks.size());
        assertEquals("Test task", tasks.get(0).getDescription());
        assertFalse(tasks.get(0).isDone());
    }

    @Test
    void addTask_multipleTasksAreAddedAndReturned() {
        TaskManager manager = new TaskManager();
        manager.addTask("Task 1");
        List<TaskManager.Task> tasks = manager.addTask("Task 2");
        assertEquals(2, tasks.size());
        assertEquals("Task 1", tasks.get(0).getDescription());
        assertEquals("Task 2", tasks.get(1).getDescription());
    }

    @Test
    void markTaskAsDone_marksFirstMatchingTaskAsDone() {
        TaskManager manager = new TaskManager();
        manager.addTask("Task 1");
        manager.addTask("Task 2");
        boolean result = manager.markTaskAsDone("Task 1");
        assertTrue(result);
        List<TaskManager.Task> tasks = manager.getTasks();
        assertTrue(tasks.get(0).isDone());
        assertFalse(tasks.get(1).isDone());
    }

    @Test
    void markTaskAsDone_returnsFalseIfNoMatchingTask() {
        TaskManager manager = new TaskManager();
        manager.addTask("Task 1");
        boolean result = manager.markTaskAsDone("Nonexistent");
        assertFalse(result);
    }

    @Test
    void markTaskAsDone_returnsFalseIfTaskAlreadyDone() {
        TaskManager manager = new TaskManager();
        manager.addTask("Task 1");
        assertTrue(manager.markTaskAsDone("Task 1"));
        assertFalse(manager.markTaskAsDone("Task 1"));
    }

    @Test
    void getTasks_returnsUnmodifiableList() {
        TaskManager manager = new TaskManager();
        manager.addTask("Task 1");
        List<TaskManager.Task> tasks = manager.getTasks();
        assertThrows(UnsupportedOperationException.class, () -> tasks.add(new TaskManager.Task("Should fail")));
    }

    @Test
    void addTask_withNullDescription_throwsException() {
        TaskManager manager = new TaskManager();
        assertThrows(NullPointerException.class, () -> manager.addTask(null));
    }

    @Test
    void addTask_duplicateDescriptions_onlyFirstIsMarkedDone() {
        TaskManager manager = new TaskManager();
        manager.addTask("Duplicate");
        manager.addTask("Duplicate");
        assertTrue(manager.markTaskAsDone("Duplicate"));
        List<TaskManager.Task> tasks = manager.getTasks();
        assertTrue(tasks.get(0).isDone());
        assertFalse(tasks.get(1).isDone());
    }

    @Test
    void getTasks_reflectsCurrentStateAfterOperations() {
        TaskManager manager = new TaskManager();
        manager.addTask("A");
        manager.addTask("B");
        manager.markTaskAsDone("A");
        List<TaskManager.Task> tasks = manager.getTasks();
        assertEquals(2, tasks.size());
        assertTrue(tasks.get(0).isDone());
        assertFalse(tasks.get(1).isDone());
    }
}