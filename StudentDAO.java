package studentDetailsProject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // 1. DATABASE CONNECTION
    private static Connection getConnection() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            throw new SQLException(
                "DB_PASSWORD environment variable is not set!"
            );
        }

        return DriverManager.getConnection(url, username, password);
    }


    // 2. CHECK WHETHER STUDENT ID EXISTS
    public static boolean isIdExists(int id) throws SQLException {

        String sql = "SELECT id FROM students WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }


    // 3. ADD STUDENT
    public static boolean addStudent(Student student) throws SQLException {

        String sql = "INSERT INTO students (id, name, age, marks) VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());
            ps.setDouble(4, student.getMarks());

            return ps.executeUpdate() > 0;
        }
    }


    // 4. VIEW ALL STUDENTS
    public static List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                students.add(student);
            }
        }

        return students;
    }


    // 5. SEARCH STUDENT BY ID
    public static Student getStudentById(int id) throws SQLException {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDouble("marks")
                    );
                }
            }
        }

        return null;
    }


    // 6. UPDATE STUDENT MARKS
    public static boolean updateMarks(int id, double marks)
            throws SQLException {

        String sql = "UPDATE students SET marks = ? WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }


    // 7. DELETE STUDENT
    public static boolean deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
