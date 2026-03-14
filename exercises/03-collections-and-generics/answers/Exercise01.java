import java.util.ArrayList;

/**
 * Exercise 01 - ANSWER: List Basics - Todo List Manager
 *
 * Demonstrates ArrayList usage: adding, removing, iterating, and
 * maintaining state within list elements. The TodoList class wraps
 * an ArrayList and provides higher-level operations.
 */
public class Exercise01 {

    static class TodoItem {
        private String description;
        private boolean completed;

        public TodoItem(String description) {
            this.description = description;
            this.completed = false; // New tasks start incomplete
        }

        public String getDescription() {
            return description;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            // Show [X] for completed, [ ] for incomplete
            String status = completed ? "[X]" : "[ ]";
            return status + " " + description;
        }
    }

    static class TodoList {
        private ArrayList<TodoItem> tasks;

        public TodoList() {
            this.tasks = new ArrayList<>();
        }

        /** Adds a new incomplete task */
        public void addTask(String description) {
            tasks.add(new TodoItem(description));
            System.out.println("Added: " + description);
        }

        /** Marks the task at the given index as completed */
        public void completeTask(int index) {
            if (index < 0 || index >= tasks.size()) {
                System.out.println("Invalid index: " + index);
                return;
            }
            tasks.get(index).setCompleted(true);
            System.out.println("Completed: " + tasks.get(index).getDescription());
        }

        /** Removes the task at the given index */
        public void removeTask(int index) {
            if (index < 0 || index >= tasks.size()) {
                System.out.println("Invalid index: " + index);
                return;
            }
            TodoItem removed = tasks.remove(index);
            System.out.println("Removed: " + removed.getDescription());
        }

        /** Prints all tasks with their index and status */
        public void listTasks() {
            System.out.println("=== Todo List ===");
            if (tasks.isEmpty()) {
                System.out.println("  (no tasks)");
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println("  " + i + ". " + tasks.get(i));
                }
            }
        }

        public int getTaskCount() {
            return tasks.size();
        }

        /** Counts how many tasks are marked as completed */
        public int getCompletedCount() {
            int count = 0;
            for (TodoItem task : tasks) {
                if (task.isCompleted()) {
                    count++;
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        TodoList todos = new TodoList();

        // Add tasks
        System.out.println("--- Adding Tasks ---");
        todos.addTask("Buy groceries");
        todos.addTask("Read Java book");
        todos.addTask("Go for a walk");
        todos.addTask("Write exercise solutions");
        todos.addTask("Clean the house");

        // List all tasks
        System.out.println();
        todos.listTasks();

        // Complete some tasks
        System.out.println("\n--- Completing Tasks ---");
        todos.completeTask(0); // Buy groceries
        todos.completeTask(2); // Go for a walk

        // List again to see the changes
        System.out.println();
        todos.listTasks();

        // Remove a task
        System.out.println("\n--- Removing Task ---");
        todos.removeTask(1); // Read Java book

        // List final state
        System.out.println();
        todos.listTasks();

        // Print summary
        System.out.println("\nTotal tasks: " + todos.getTaskCount());
        System.out.println("Completed: " + todos.getCompletedCount());
        System.out.println("Remaining: " + (todos.getTaskCount() - todos.getCompletedCount()));
    }
}
