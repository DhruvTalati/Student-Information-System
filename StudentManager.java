package in.ac.adit.pwj.miniproject.students;

import java.io.*;
import java.util.*;

public class StudentManager {

    private Map<String, Student> studentMap = new HashMap<>();
    private final Scanner sc = new Scanner(System.in);

    public void addStudentFromUser() {
        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks (0-100): ");
        int marks;
        try {
            marks = Integer.parseInt(sc.nextLine());
            if (marks < 0 || marks > 100) throw new IllegalArgumentException();
        } catch (Exception e) {
            System.out.println("Invalid marks input.");
            return;
        }

        System.out.print("Is the student UG or PG? (UG/PG): ");
        String type = sc.nextLine();

        Student student = null;
        if (type.equalsIgnoreCase("UG")) {
            student = new Undergraduate(id, name, marks);
        } else if (type.equalsIgnoreCase("PG")) {
            student = new Graduate(id, name, marks);
        } else {
            System.out.println("Invalid type, student not added.");
            return;
        }

        studentMap.put(id, student);
        System.out.println("Student added successfully.");
    }

    public void showAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : studentMap.values()) {
            System.out.println(s);
        }
    }

    public void startSimulation() {
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("Simulating enrollment...");
                Thread.sleep(1000);
                System.out.println("Enrollment done.");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                System.out.println("Updating records...");
                Thread.sleep(1200);
                System.out.println("Update complete.");
            } catch (InterruptedException e) {
                System.out.println("Thread error.");
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println("Simulation error.");
        }
    }

    public void saveToFile(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(studentMap);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            studentMap = (Map<String, Student>) ois.readObject();
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }
}
