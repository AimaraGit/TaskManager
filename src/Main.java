import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static TaskManager taskManager = new TaskManager();
    static FileManager fileManager = new FileManager("tasks.csv");

    public static void main(String[] args) {
        System.out.println("Welcome to Student Task Manager!");

        // Load tasks from file when program starts
        List<Task> savedTasks = fileManager.loadTasks();
        taskManager.setTasks(savedTasks);

        boolean running = true;

        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    handleAddTask();
                    break;
                case "2":
                    taskManager.listTasks();
                    break;
                case "3":
                    handleMarkCompleted();
                    break;
                case "4":
                    handleDeleteTask();
                    break;
                case "5":
                    fileManager.saveTasks(taskManager.getAllTasks());
                    break;
                case "6":
                    List<Task> loadedTasks = fileManager.loadTasks();
                    taskManager.setTasks(loadedTasks);
                    break;
                case "7":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-7.");
            }
        }

        scanner.close();
    }

    static void printMenu() {
        System.out.println("=== Task Manager Menu ===");
        System.out.println("1. Add task");
        System.out.println("2. List all tasks");
        System.out.println("3. Mark task as completed");
        System.out.println("4. Delete task");
        System.out.println("5. Save tasks to file");
        System.out.println("6. Load tasks from file");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    static void handleAddTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        System.out.print("Enter task description (or press Enter to skip): ");
        String description = scanner.nextLine().trim();

        taskManager.addTask(title, description);
    }

    static void handleMarkCompleted() {
        System.out.print("Enter task ID to mark as completed: ");
        String input = scanner.nextLine().trim();

        int id = parseId(input);
        if (id == -1) return;

        taskManager.markCompleted(id);
    }

    static void handleDeleteTask() {
        System.out.print("Enter task ID to delete: ");
        String input = scanner.nextLine().trim();

        int id = parseId(input);
        if (id == -1) return;

        taskManager.deleteTask(id);
    }

    // Helper to safely parse an integer ID from user input
    static int parseId(String input) {
        try {
            int id = Integer.parseInt(input);
            if (id <= 0) {
                System.out.println("ID must be a positive number.");
                return -1;
            }
            return id;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }
}
