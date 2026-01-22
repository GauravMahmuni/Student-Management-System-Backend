package com.Student_Data.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.Student_Data.bean.Student;

public class Student_dao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/doit?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root";

    // Insert student
    public void setdata(Student s) {
        String sql = "INSERT INTO student (name, gender, email, password) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, s.getName());
            pr.setString(2, s.getGender());
            pr.setString(3, s.getEmail());
            pr.setString(4, s.getPassword());

            int i = pr.executeUpdate();

            System.out.println(i > 0
                ? "Student data inserted successfully ✅"
                : "Insert failed ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Login student
    public void login(Student s) {
        String sql = "SELECT * FROM student WHERE email=? AND password=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, s.getEmail());
            pr.setString(2, s.getPassword());

            ResultSet r = pr.executeQuery();

            if (r.next()) {
                System.out.println(
                    r.getInt("id") + " " +
                    r.getString("name") + " " +
                    r.getString("gender") + " " +
                    r.getString("email")
                );
            } else {
                System.out.println("Invalid email or password ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update name
    public void updatename(Student s) {
        String sql = "UPDATE student SET name=? WHERE id=? AND password=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, s.getName());
            pr.setLong(2, s.getId());
            pr.setString(3, s.getPassword());

            System.out.println(pr.executeUpdate() > 0
                ? "Name updated successfully ✅"
                : "Update failed ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update email
    public void update_email(Student s) {
        String sql = "UPDATE student SET email=? WHERE id=? AND password=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, s.getEmail());
            pr.setLong(2, s.getId());
            pr.setString(3, s.getPassword());

            System.out.println(pr.executeUpdate() > 0
                ? "Email updated successfully ✅"
                : "Update failed ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update password
    public void update_password(Student s) {
        String sql = "UPDATE student SET password=? WHERE id=? ";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setString(1, s.getPassword());
            pr.setLong(2, s.getId());
        //    pr.setString(3, s.getOldPassword()); // old password check

            System.out.println(pr.executeUpdate() > 0
                ? "Password updated successfully ✅"
                : "Update failed ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete account (not logout)
    public void deleteAccount(Student s) {
        String sql = "DELETE FROM student WHERE id=? AND password=?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement pr = con.prepareStatement(sql)) {

            pr.setLong(1, s.getId());
            pr.setString(2, s.getPassword());

            System.out.println(pr.executeUpdate() > 0
                ? "Account deleted successfully ✅"
                : "Delete failed ❌");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
