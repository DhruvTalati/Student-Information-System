package in.ac.adit.pwj.miniproject.students;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Information System ---");
            System.out.println("1. Add a Student");
            System.out.println("2. View All Students");
            System.out.println("3. Save to File");
            System.out.println("4. Load from File");
            System.out.println("5. Run Simulation");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            switch (choice) {
                case 1 -> manager.addStudentFromUser();
                case 2 -> manager.showAllStudents();
                case 3 -> manager.saveToFile("students.dat");
                case 4 -> manager.loadFromFile("students.dat");
                case 5 -> manager.startSimulation();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
