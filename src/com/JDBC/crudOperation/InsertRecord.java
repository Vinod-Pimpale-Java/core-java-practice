package com.JDBC.crudOperation;

import com.JDBC.connectionDemo.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecord {
    // Method to add a new student to the database
    public  static void addEmployee(String firstName,String lastName,
                                    String department, double salary, String address){
        // SQL query with placeholders for PreparedStatement
         String sql ="INSERT INTO employees(firstName,lastName,department,salary,address)" +
                 " VALUES(?,?,?,?,?)";
        // Try-with-resources to auto-close Connection and PreparedStatement
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps =con.prepareStatement(sql))

        {
            // Set values for placeholders
            ps.setString(1,firstName);
            ps.setString(2,lastName);
            ps.setString(3,department);
            ps.setDouble(4,salary);
            ps.setString(5,address);
            // Execute the INSERT query
            int row = ps.executeUpdate();
            System.out.println("Employee added successfully");

        }
        catch(SQLException e){
            // Handle SQL exceptions
            e.printStackTrace();

        }

    }

    public static void main(String[] args) {
        addEmployee("Vinod","Gaikwad","Music",100000.00,"Panvel");
    }
}
