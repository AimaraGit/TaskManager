import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private String filename;

    public FileManager(String filename) {
        this.filename = filename;
    }

    // Save all tasks to a CSV file
    public void saveTasks(@NotNull List<Task> tasks) {
        try {
            FileWriter writer = new FileWriter(filename);
            for (Task task : tasks) {
                writer.write(task.toCsvLine() + "\n");
            }
            writer.close();
            System.out.println("Tasks saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks from CSV file
    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("No saved tasks found. Starting fresh.");
            return tasks;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",", 4); // max 4 parts
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String description = parts[2];
                    String status = parts[3];
                    tasks.add(new Task(id, title, description, status));
                }
            }
            reader.close();
            System.out.println("Tasks loaded from " + filename);
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error reading task data. File might be corrupted.");
        }

        return tasks;
    }
}