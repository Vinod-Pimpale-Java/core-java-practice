package com.JDBC.connectionDemo;

import com.sun.tools.javac.Main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database URL: specifies database type, host, port, and database name
    // jdbc:mysql://localhost:3306/jdbc_practice
        private static final String URL ="jdbc:mysql://localhost:3306/jdbc_practice";
    // Database username
        private static final String USER ="root";
    // Database password (replace "your_password" with actual password)
        private static final String PASSWORD = "MyNewStrong@123";
    // Static method to get a Connection object
    // You can call DBConnection.getConnection() without creating an instance
        public  static Connection getConnection() throws SQLException {
            Connection con = null;
            // DriverManager.getConnection may throw SQLException
            return DriverManager.getConnection(URL,USER,PASSWORD);

        }
    // Main method for testing the connection
    public static void main(String[] args) {
        // Try-with-resources ensures connection is closed automatically
        try(Connection con =DBConnection.getConnection()) {
            if(con !=null){
                System.out.println("Database Connected Successfully");
            }

        }catch(SQLException e){
            System.out.println("Failed to connect to database.");
            e.printStackTrace();

        }
    }


}
