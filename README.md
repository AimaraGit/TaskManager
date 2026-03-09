# Student Task Manager
A simple Command-Line Task Manager built in Java.

## Features
- Add tasks with a title and description
- List all tasks
- Mark tasks as completed
- Delete tasks
- Save and load tasks from a CSV file

## How to Run

### Compile
```bash
cd src
javac *.java
```

### Run
```bash
java Main
```
or you can open my project in any of IntelliJ IDEA/VisualStudioCode
## Project Structure
```
TaskManager/
├── src/
│   ├── Main.java         # Entry point, handles menu and user input
│   ├── Task.java         # Task class (data model)
│   ├── TaskManager.java  # Manages the list of tasks
│   └── FileManager.java  # Handles saving and loading from CSV
└── README.md
```

## Git Commit History (follow this order)

git add src/Task.java
git commit -m "feat: add Task class with id, title, description, status"

git add src/TaskManager.java
git commit -m "feat: add task creation and listing feature"

git add src/FileManager.java
git commit -m "feat: add file saving and loading logic"

git add src/Main.java
git commit -m "feat: add mark complete and delete feature"

## Example Output
```
Welcome to Student Task Manager!
No saved tasks found. Starting fresh.
=== Task Manager Menu ===
1. Add task
2. List all tasks
3. Mark task as completed
4. Delete task
5. Save tasks to file
6. Load tasks from file
7. Exit
Choose an option:
```
