import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    static class Student {
        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                students.add(new Student(id, name));
                System.out.println("Student added.");

            } else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No records found.");
                } else {
                    System.out.println("ID | Name");
                    for (Student s : students) {
                        System.out.println(s.id + " | " + s.name);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter ID to update: ");
                int id = sc.nextInt();
                sc.nextLine();

                boolean found = false;
                for (Student s : students) {
                    if (s.id == id) {
                        System.out.print("Enter new name: ");
                        s.name = sc.nextLine();
                        System.out.println("Student updated.");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();

                boolean removed = false;
                for (int i = 0; i < students.size(); i++) {
                    if (students.get(i).id == id) {
                        students.remove(i);
                        System.out.println("Student deleted.");
                        removed = true;
                        break;
                    }
                }
                if (!removed) {
                    System.out.println("Student not found.");
                }

            } else if (choice == 5) {
                System.out.println("Exiting program.");
                break;

            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
