import java.util.ArrayList;
import java.util.Scanner;

// --- ENCAPSULATION ---
// The Student class hides its private fields and exposes them safely via getters/setters.
class Student {
    private int id;
    private String name;
    private String course;
    private String grade;

    // Constructor
    public Student(int id, String name, String course, String grade) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getGrade() { return grade; }

    // Setters (Used for the update functionality)
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade(String grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + course + " | Grade: " + grade;
    }
}

// --- DATA HANDLING & ABSTRACTION ---
// This class manages the records and abstracts the complex logic away from the main menu.
class StudentManager {
    private ArrayList<Student> studentList;

    public StudentManager() {
        studentList = new ArrayList<>();
    }

    // 1. Registration Functionality
    public void registerStudent(int id, String name, String course, String grade) {
        // Prevent duplicate IDs
        if (findStudent(id) != null) {
            System.out.println("[Error] A student with ID " + id + " already exists.");
            return;
        }
        studentList.add(new Student(id, name, course, grade));
        System.out.println("[Success] Student '" + name + "' registered successfully!");
    }

    // 2. Record Management (View All)
    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- All Student Records ---");
        for (Student s : studentList) {
            System.out.println(s.toString());
        }
        System.out.println("---------------------------");
    }

    // Helper method for searching
    private Student findStudent(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                return s; // Found
            }
        }
        return null; // Not found
    }

    // 3. Search Functionality
    public void searchStudent(int id) {
        Student s = findStudent(id);
        if (s != null) {
            System.out.println("\n[Record Found] -> " + s.toString());
        } else {
            System.out.println("[Not Found] No student exists with ID " + id);
        }
    }

    // 4. Update Functionality
    public void updateStudent(int id, String newName, String newCourse, String newGrade) {
        Student s = findStudent(id);
        if (s != null) {
            s.setName(newName);
            s.setCourse(newCourse);
            s.setGrade(newGrade);
            System.out.println("[Success] Record for ID " + id + " updated successfully!");
        } else {
            System.out.println("[Error] Cannot update. No student exists with ID " + id);
        }
    }
}

// --- USER INTERFACE ---
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        // Pre-load some data for demonstration
        manager.registerStudent(101, "Alice Johnson", "Computer Science", "A");
        manager.registerStudent(102, "Bob Smith", "Mathematics", "B+");

        System.out.println("\nWelcome to the Student Management System!");

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Register New Student");
            System.out.println("2. View All Records");
            System.out.println("3. Search for a Student");
            System.out.println("4. Update a Student Record");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear the newline character from the buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter Full Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter Grade: ");
                    String grade = scanner.nextLine();
                    manager.registerStudent(id, name, course, grade);
                    break;
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = scanner.nextInt();
                    manager.searchStudent(searchId);
                    break;
                case 4:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter New Course: ");
                    String newCourse = scanner.nextLine();
                    System.out.print("Enter New Grade: ");
                    String newGrade = scanner.nextLine();
                    manager.updateStudent(updateId, newName, newCourse, newGrade);
                    break;
                case 5:
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        } while (choice != 5);

        scanner.close();
    }
}