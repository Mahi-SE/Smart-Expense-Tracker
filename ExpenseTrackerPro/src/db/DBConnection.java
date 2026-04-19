package db;

import java.sql.Connection;

import java.sql.DriverManager;

import db.DBConnection;

public class DBConnection {

    private static Connection con;
    public static Connection establishConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/expense_tracker",
                "root",
                "1968"
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public static void main(String[] args) {
        Connection conn = DBConnection.establishConnection();
        if (conn != null)
            System.out.println("Connected...");
        else
            System.out.println("Not connected..");
    }
}

