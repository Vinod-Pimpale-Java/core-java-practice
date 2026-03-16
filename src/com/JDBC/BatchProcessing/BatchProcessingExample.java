package com.JDBC.BatchProcessing;

import com.vinod.jdbc.connectionDemo.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchProcessingExample {
    public static void main(String[] args) {
        String sql = "INSERT INTO employees(firstName, lastName, department, salary, address) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Add multiple employees to the batch
            ps.setString(1, "Amit");
            ps.setString(2, "Kumar");
            ps.setString(3, "IT");
            ps.setDouble(4, 60000);
            ps.setString(5, "Wakad");
            ps.addBatch(); // first batch

            ps.setString(1, "Neha");
            ps.setString(2, "Shah");
            ps.setString(3, "Marketing");
            ps.setDouble(4, 55000);
            ps.setString(5, "Baner");
            ps.addBatch(); // second batch

            ps.setString(1, "Rohit");
            ps.setString(2, "Deshmukh");
            ps.setString(3, "Finance");
            ps.setDouble(4, 58000);
            ps.setString(5, "Hinjewadi");
            ps.addBatch(); // third batch

            // Execute all batched statements at once
            int[] results = ps.executeBatch();
            System.out.println("Batch executed successfully. Rows affected: " + results.length);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
