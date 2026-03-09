import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public void setTasks(List<Task> loadedTasks) {
        tasks = loadedTasks;
        // Figure out what the next ID should be
        nextId = 1;
        for (Task task : tasks) {
            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }
    }

    // Add a new task
    public void addTask(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }
        Task newTask = new Task(nextId, title.trim(), description.trim());
        tasks.add(newTask);
        nextId++;
        System.out.println("Task added: " + newTask.getTitle());
    }

    // List all tasks
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        System.out.println("\n--- Your Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
            if (!task.getDescription().isEmpty()) {
                System.out.println("   Description: " + task.getDescription());
            }
        }
        System.out.println("------------------\n");
    }

    // Mark a task as completed by ID
    public void markCompleted(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }
        if (task.getStatus().equals("Completed")) {
            System.out.println("Task is already completed.");
            return;
        }
        task.markCompleted();
        System.out.println("Task marked as completed: " + task.getTitle());
    }

    // Delete a task by ID
    public void deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }
        tasks.remove(task);
        System.out.println("Task deleted: " + task.getTitle());
    }

    // Helper method to find a task by its ID
    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> getAllTasks() {
        return tasks;
    }
}