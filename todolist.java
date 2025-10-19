import java.util.ArrayList;
import java.util.Scanner;

public class todolist {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            displayMenu();

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    markTaskComplete();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        }
    }

    private static void markTaskComplete() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'markTaskComplete'");
    }

    public static void displayMenu() {
        System.err.println("\n--To-Do List Menu--");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Delete a Task");
        System.out.println("5. Exit");
        System.out.println("Enter your choice:");
    }

    public static void addTask() {
        System.err.println("Enter your choice: ");
        String task = sc.nextLine();
        tasks.add(task);
        System.out.println("Task assed successfully.");
    }

    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.err.println("\n---Your Tasks---");
        for (int i = 0; i < tasks.size();) {
            System.err.println((i + 1) + "." + tasks.get(i));
            return;
        }

        viewTasks();
        System.err.println("Enter the task number to mark as complete: ");
        int taskNumber = sc.nextInt();
        sc.nextLine();
        if (taskNumber <= 0 || taskNumber > tasks.size()) {
            System.err.println("Invalid task number.");
        } else {
            String completredTask = tasks.get(taskNumber - 1) + "[Completed]";
            tasks.set(taskNumber - 1, completredTask);
            System.err.println("Back to main menu.");
        }
    }

    public static void deleteTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        viewTasks();
        System.err.println("Enter the task number to delete: ");
        int taskNumber = sc.nextInt();
        sc.nextLine();

        if (taskNumber <= 0 || taskNumber > tasks.size()) {
            System.err.println("Invalid task number.");
        } else {
            tasks.remove(taskNumber - 1);
            System.err.println("Task deleted successfully.");
        }
    }
}