
package com.ankesh.githubcopilot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Simple Task Manager that keeps tasks with a description and a done flag.
 */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();

    /**
     * Represents a task with description and done flag.
     */
    public static class Task {
        private final String description;
        private boolean done;

        public Task(String description) {
            this.description = Objects.requireNonNull(description, "description must not be null");
            this.done = false;
        }

        public String getDescription() {
            return description;
        }

        public boolean isDone() {
            return done;
        }

        private void setDone(boolean done) {
            this.done = done;
        }

        @Override
        public String toString() {
            return "Task{" +
                    "description='" + description + '\'' +
                    ", done=" + done +
                    '}';
        }
    }

    /**
     * Adds a new task with the given description and returns an unmodifiable view of all tasks.
     *
     * @param description task description
     * @return list of all tasks (unmodifiable)
     */
    public List<Task> addTask(String description) {
        tasks.add(new Task(description));
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }

    /**
     * Marks the first task matching the given description as done.
     *
     * @param description description to match
     * @return true if a task was found and marked done, false otherwise
     */
    public boolean markTaskAsDone(String description) {
        for (Task t : tasks) {
            if (t.getDescription().equals(description) && !t.isDone()) {
                t.setDone(true);
                return true;
            }
        }
        return false;
    }

    /**
     * Returns an unmodifiable view of current tasks.
     *
     * @return list of tasks
     */
    public List<Task> getTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }

    // main method for demonstration purposes
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.addTask("Write unit tests");
        manager.addTask("Implement feature X");
        System.out.println("Tasks after addition:");
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }

        manager.markTaskAsDone("Write unit tests");
        System.out.println("Tasks after marking one as done:");
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }
    }
}