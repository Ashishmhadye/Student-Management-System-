package studentDetailsProject;

import java.sql.SQLException;
import java.util.*;

public class studentOperations {

    static Scanner sc = new Scanner(System.in);

    // 1. ADD STUDENT
    static void addStudent() {

        int id;

        while (true) {
            System.out.println("Enter Student ID:");

            if (sc.hasNextInt()) {
                id = sc.nextInt();

                if (id > 0) {
                    try {
                        if (!StudentDAO.isIdExists(id)) {
                            break;
                        } else {
                            System.out.println("This ID already exists!");
                        }
                    } catch (SQLException e) {
                        System.out.println("Database Error: " + e.getMessage());
                        return;
                    }
                } else {
                    System.out.println("ID must be greater than zero!");
                }
            } else {
                System.out.println("Enter a valid integer!");
                sc.nextLine();
            }
        }

        sc.nextLine();

        String name;

        while (true) {
            System.out.println("Enter Student Name:");
            name = sc.nextLine();

            if (!name.trim().isEmpty()) {
                break;
            }

            System.out.println("Name cannot be empty!");
        }

        int age;

        while (true) {
            System.out.println("Enter Student Age:");

            if (sc.hasNextInt()) {
                age = sc.nextInt();

                if (age > 0 && age <= 100) {
                    break;
                } else {
                    System.out.println("Age must be between 1 and 100!");
                }
            } else {
                System.out.println("Enter a valid integer!");
                sc.nextLine();
            }
        }

        double marks;

        while (true) {
            System.out.println("Enter marks (0-100):");

            if (sc.hasNextDouble()) {
                marks = sc.nextDouble();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Marks must be between 0 and 100!");
                }
            } else {
                System.out.println("Enter valid marks!");
                sc.nextLine();
            }
        }

        Student student = new Student(id, name, age, marks);

        try {
            if (StudentDAO.addStudent(student)) {
                System.out.println("Student inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }


    // 2. VIEW ALL STUDENTS
    static void viewStudents() {

        try {
            List<Student> students = StudentDAO.getAllStudents();

            if (students.isEmpty()) {
                System.out.println("No student records found!");
                return;
            }

            System.out.println("\nStudent Records:");

            for (Student student : students) {
                System.out.println("-------------------");
                student.displayStudent();
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }


    // 3. SEARCH STUDENT
    static void searchStudent() {

        int searchId;

        while (true) {
            System.out.println("Enter student ID to search:");

            if (sc.hasNextInt()) {
                searchId = sc.nextInt();

                if (searchId > 0) {
                    break;
                } else {
                    System.out.println("ID must be greater than zero!");
                }
            } else {
                System.out.println("Enter a valid ID!");
                sc.nextLine();
            }
        }

        try {
            Student student = StudentDAO.getStudentById(searchId);

            if (student != null) {
                System.out.println("-------------------");
                student.displayStudent();
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }


    // 4. UPDATE STUDENT MARKS
    static void updateStudent() {

        int id;

        while (true) {
            System.out.println("Enter student ID to update:");

            if (sc.hasNextInt()) {
                id = sc.nextInt();

                if (id > 0) {
                    break;
                } else {
                    System.out.println("Enter a valid ID!");
                }
            } else {
                System.out.println("Enter a valid integer!");
                sc.nextLine();
            }
        }

        double marks;

        while (true) {
            System.out.println("Enter new marks (0-100):");

            if (sc.hasNextDouble()) {
                marks = sc.nextDouble();

                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Marks must be between 0 and 100!");
                }
            } else {
                System.out.println("Enter valid marks!");
                sc.nextLine();
            }
        }

        try {
            if (StudentDAO.updateMarks(id, marks)) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }


    // 5. DELETE STUDENT
    static void deleteStudent() {

        int idToDelete;

        while (true) {
            System.out.println("Enter ID to delete:");

            if (sc.hasNextInt()) {
                idToDelete = sc.nextInt();

                if (idToDelete > 0) {
                    break;
                } else {
                    System.out.println("Enter a valid ID!");
                }
            } else {
                System.out.println("Enter a valid integer!");
                sc.nextLine();
            }
        }

        try {
            if (StudentDAO.deleteStudent(idToDelete)) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
