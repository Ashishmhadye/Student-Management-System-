package studentDetailsProject;
import java.util.*;
import java.sql.*;

public class JDBCPractice {
    public static void main(String args[]){
        int choice;
        boolean running = true;
        Scanner sc = new Scanner(System.in);

    while(running){
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====\n" + 
                        "\n" + 
                        "1. Add Student\n" + 
                        "2. View All Students\n" + 
                        "3. Search Student\n" + 
                        "4. Update Student\n" + 
                        "5. Delete Student\n" + 
                        "6. Exit\n" + 
                        "\n" + 
                        "Enter your choice:");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    studentOperations.addStudent();
                    break;

                case 2:
                    studentOperations.viewStudents();
                    break;

                case 3:
                    studentOperations.searchStudent();
                    break;

                case 4:
                    studentOperations.updateStudent();
                    break;

                case 5:
                    studentOperations.deleteStudent();
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

