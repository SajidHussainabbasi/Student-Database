import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();
    private static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        students = manager.loadStudents();

        int choice;
        do {
            showMenu();
            choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> exitProgram();
                default -> System.out.println("⚠️ Invalid choice. Try again.");
            }
        } while (choice != 3);
    }

    private static void showMenu() {
        System.out.println("\n===== 🎓 Student Database Menu =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Exit");
        System.out.println("====================================");
    }

    private static void addStudent() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        int id = getIntInput("Enter ID: ");
        double grade = getDoubleInput("Enter grade: ");

        Student student = new Student(name, id, grade);
        students.add(student);
        manager.saveStudents(students);
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("\n--- Student List ---");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private static void exitProgram() {
        manager.saveStudents(students);
        System.out.println("👋 Exiting... Goodbye!");
    }

    private static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid number. Try again.");
            }
        }
    }

    private static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid number. Try again.");
            }
        }
    }
}
