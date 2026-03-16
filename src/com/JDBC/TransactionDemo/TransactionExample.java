package com.JDBC.TransactionDemo;

import com.JDBC.connectionDemo.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionExample {
    public static void main(String[] args) {

        String sql = "INSERT INTO employees(firstName, lastName, department, salary, address) VALUES(?,?,?,?,?)";

        // Use Connection outside try-with-resources to manage transactions manually
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Disable auto-commit to manage transaction manually
            con.setAutoCommit(false);

            // First employee
            ps.setString(1, "Rahul");
            ps.setString(2, "Sharma");
            ps.setString(3, "HR");
            ps.setDouble(4, 45000);
            ps.setString(5, "Mumbai");
            ps.executeUpdate();

            // Second employee
            ps.setString(1, "Sneha");
            ps.setString(2, "Patil");
            ps.setString(3, "Finance");
            ps.setDouble(4, 50000);
            ps.setString(5, "Pune");
            ps.executeUpdate();

            // Uncomment this line to simulate an error and test rollback
            //int error = 1 / 0;

            // Commit transaction if both inserts succeed
            con.commit();
            System.out.println("Transaction committed successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
            try {
                // Rollback transaction if any error occurs
                System.out.println("Rolling back transaction...");
                e.getSQLState(); // Optional: check SQL error
                if (!e.getSQLState().equals("08003")) { // just a safe check
                    DBConnection.getConnection().rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
//con.setAutoCommit(false) → turns off auto-commit.
//con.commit() → commits all changes if everything succeeds.
//con.rollback() → undoes all changes if any error occurs.
//Perfect for multi-step operations where partial updates are not allowed.