import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class StudentManagementSystem {
    private static HashMap<Integer, Student> studentMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Record Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students (Unsorted)");
            System.out.println("3. View Students (Sorted by ID)");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: viewStudentsSorted(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (studentMap.containsKey(id)) {
            System.out.println("ID already exists!");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        studentMap.put(id, new Student(id, name, marks));
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Student Records (Unsorted) ---");
        for (Student s : studentMap.values()) {
            System.out.println(s);
        }
    }

    private static void viewStudentsSorted() {
        if (studentMap.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        TreeMap<Integer, Student> sorted = new TreeMap<>(studentMap);
        System.out.println("\n--- Student Records (Sorted by ID) ---");
        for (Student s : sorted.values()) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter ID of student to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (!studentMap.containsKey(id)) {
            System.out.println("Student not found!");
            return;
        }
        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new marks: ");
        double marks = sc.nextDouble();

        studentMap.put(id, new Student(id, name, marks));
        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID of student to delete: ");
        int id = sc.nextInt();
        if (studentMap.remove(id) != null) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}
