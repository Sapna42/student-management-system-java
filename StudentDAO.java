package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import connectivity.Dbconnection;
import student.Student;

public class StudentDAO {

    // ➤ Add student
    public void addStudent(String name, int age, String course) {
        String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
        try (Connection con = Dbconnection.getconnection();
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, name);
            pr.setInt(2, age);
            pr.setString(3, course);
            pr.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ Delete student
    public void deletestudent(int id) {
        String query = "DELETE FROM students WHERE id=?";
        try (Connection conn = Dbconnection.getconnection();
             PreparedStatement pr = conn.prepareStatement(query)) {

            pr.setInt(1, id);
            pr.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ Get all students
    public List<Student> listofstudent() {
        List<Student> stu = new ArrayList<>();
        String query = "SELECT * FROM students";

        try (Connection conn = Dbconnection.getconnection();
             PreparedStatement pr = conn.prepareStatement(query);
             ResultSet rs = pr.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getInt("fee")
                );
                stu.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return stu;
    }

    // ➤ Get student by id
    public Student studentbyid(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Student s = null;

        try (Connection con = Dbconnection.getconnection();
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setInt(1, id);
            ResultSet rs = pr.executeQuery();

            if (rs.next()) {
                s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getInt("fee")
                );
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return s;
    }

    // ➤ Update student
    public int updatestudent(int id, String name, int age, String course, int fee) {
        String sql = "UPDATE students SET name=?, age=?, course=?, fee=? WHERE id=?";
        int rows = 0;

        try (Connection conn = Dbconnection.getconnection();
             PreparedStatement pr = conn.prepareStatement(sql)) {

            pr.setString(1, name);
            pr.setInt(2, age);
            pr.setString(3, course);
            pr.setInt(4, fee);
            pr.setInt(5, id);

            rows = pr.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return rows;
    }
}

