package com.JDBC.crudOperation;

import com.JDBC.connectionDemo.DBConnection;

import java.sql.*;
import java.util.Collection;

public class SelectRecords {

    public static void getAllEmployees(){
        String sql = "SELECT * FROM employees";
        // Try-with-resources to auto-close Connection, Statement, and ResultSet
        try(Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql))
        {
            // Loop through each row in ResultSet
            while (rs.next()){
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("firstName") + " | " +
                                rs.getString("lastName") + " | " +
                                rs.getString("department") + " | " +
                                rs.getDouble("salary") + " | " +
                                rs.getString("address")
                );
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        getAllEmployees();
    }
}
