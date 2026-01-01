package com.example.java2;

import java.sql.*;

public class StudentDAO {


    public void insertStudent(String name, int age) {
        String sql = "INSERT INTO Students (name, age) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.executeUpdate();

            System.out.println("Student inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void getAllStudents() {
        String sql = "SELECT * FROM Students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void updateStudent(int id, String name, int age) {
        String sql = "UPDATE Students SET name=?, age=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);
            ps.executeUpdate();

            System.out.println("Student updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteStudent(int id) {
        String sql = "DELETE FROM Students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Student deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
