import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Exercise 01: List Basics - Todo List Manager
 *
 * Build a simple todo list manager using ArrayList.
 *
 * Requirements:
 * 1. Create a TodoItem class with: description (String), completed (boolean)
 * 2. Create a TodoList class with an ArrayList<TodoItem> that supports:
 *    - addTask(String description) -- adds a new incomplete task
 *    - completeTask(int index) -- marks a task as completed
 *    - removeTask(int index) -- removes a task
 *    - listTasks() -- prints all tasks with their status and index
 *    - getTaskCount() -- returns total number of tasks
 *    - getCompletedCount() -- returns number of completed tasks
 *
 * 3. Test in main() by adding tasks, completing some, removing one, and listing.
 *
 * Hint: Use "[X]" for completed tasks and "[ ]" for incomplete tasks.
 */
public class Exercise01 {

    static class TodoItem {
        // TODO: Fields: description, completed
        // TODO: Constructor (completed starts as false)
        // TODO: Getters and setters
        // TODO: toString() returning "[ ] description" or "[X] description"
    }

    static class TodoList {
        // TODO: Field: ArrayList<TodoItem> tasks

        // TODO: Constructor (initialize empty list)

        // TODO: addTask(String description)

        // TODO: completeTask(int index) -- mark as done, handle invalid index

        // TODO: removeTask(int index) -- remove from list, handle invalid index

        // TODO: listTasks() -- print all tasks with index numbers

        // TODO: getTaskCount()

        // TODO: getCompletedCount()
    }

    public static void main(String[] args) {
        // TODO: Create a TodoList
        // TODO: Add several tasks: "Buy groceries", "Read Java book", "Go for a walk",
        //       "Write exercise solutions", "Clean the house"
        // TODO: List all tasks
        // TODO: Complete tasks at index 0 and 2
        // TODO: List all tasks again
        // TODO: Remove task at index 1
        // TODO: List all tasks again
        // TODO: Print total count and completed count
    }
}
