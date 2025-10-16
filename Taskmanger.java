import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String title;
    private boolean isCompleted;

    public Task(String title) {
        this.title = title;
        this.isCompleted = false;
    }

    public String getTitle() { return title; }
    public boolean isCompleted() { return isCompleted; }
    public void markCompleted() { isCompleted = true; }
}

class ToDoList {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
        System.out.println("Task added!");
    }

    public void removeTask(int index) {
        if(index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task removed!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    public void markTaskCompleted(int index) {
        if(index >= 0 && index < tasks.size()) {
            tasks.get(index).markCompleted();
            System.out.println("Task marked completed!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    public void showTasks() {
        if(tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        for(int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            System.out.println((i+1) + ". " + t.getTitle() + (t.isCompleted() ? " [Completed]" : ""));
        }
    }
}

public class Taskmanger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoList todo = new ToDoList();
        int choice;

        do {
            System.out.println("\n=== To-Do List Menu ===");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Show Tasks");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    todo.addTask(title);
                    break;
                case 2:
                    System.out.print("Enter task number to remove: ");
                    int removeIndex = sc.nextInt() - 1;
                    todo.removeTask(removeIndex);
                    break;
                case 3:
                    System.out.print("Enter task number to mark completed: ");
                    int completeIndex = sc.nextInt() - 1;
                    todo.markTaskCompleted(completeIndex);
                    break;
                case 4:
                    todo.showTasks();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);

        sc.close();
    }
}
