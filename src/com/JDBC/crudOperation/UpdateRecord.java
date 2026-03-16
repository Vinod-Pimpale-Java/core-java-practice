package com.JDBC.crudOperation;


import com.JDBC.connectionDemo.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateRecord {
    // Method to update salary of a student by ID
    public static void updateSalary(int id, double newSalary){

        String sql = "UPDATE employees SET salary = ? WHERE id = ?";


        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql
            ))
            {
                // Set values for placeholders
                ps.setDouble(1, newSalary);
                ps.setInt(2, id);

                // Execute the UPDATE query
                int rows =ps.executeUpdate();
                System.out.println(rows+"Employee detailed are updated");

        }catch(SQLException e){
            e.printStackTrace();
        }


    }

    public static void main(String[] args) {
        updateSalary(7, 55000);
    }
}
