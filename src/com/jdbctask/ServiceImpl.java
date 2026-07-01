package com.jdbctask;

import java.sql.*;

public class ServiceImpl implements Service {

    @Override
    public void createDatabase(String dbName) {

        String sql = "CREATE DATABASE IF NOT EXISTS " + dbName;

        try (Connection con = DBUtil.getConnectionToServer();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
            System.out.println("Database Created Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS student (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "regNo VARCHAR(20)," +
                "name VARCHAR(50)," +
                "dept VARCHAR(50)," +
                "email VARCHAR(50))";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
            System.out.println("Table Created Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void insertData(Student student) {

        String sql = "INSERT INTO student(regNo,name,dept,email) VALUES(?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getRegNo());
            ps.setString(2, student.getName());
            ps.setString(3, student.getDept());
            ps.setString(4, student.getEmail());

            ps.executeUpdate();

            System.out.println("Record Inserted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(String regNo, String name) {

        String sql = "UPDATE student SET name=? WHERE regNo=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, regNo);

            ps.executeUpdate();

            System.out.println("Updated Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(String regNo) {

        String sql = "DELETE FROM student WHERE regNo=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, regNo);

            ps.executeUpdate();

            System.out.println("Deleted Successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void findAll() {

        String sql = "SELECT * FROM student";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println("---------------------------");

                System.out.println("ID      : " + rs.getInt("id"));
                System.out.println("RegNo   : " + rs.getString("regNo"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Dept    : " + rs.getString("dept"));
                System.out.println("Email   : " + rs.getString("email"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}