package com.JDBC.crudOperation;

import com.JDBC.connectionDemo.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteRecord {
    public static  void deleteEmployeeById(int id){
        String sql = "DELETE FROM employees WHERE id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))

            {
                // Set the ID placeholder
                ps.setInt(1, id);
                // Execute the DELETE query
                int rows = ps.executeUpdate();
                System.out.println(rows + " Employee deleted successfully.");

        }catch(SQLException e){
          e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        deleteEmployeeById(6);
    }
}
