package com.revproject;
import java.sql.*;

public class DBConnection {
    public static void main(String[] args) {
        String host = "jdbc:oracle:thin:@db.freesql.com:1521/26ai_un3c1";
        String username = "PRAKASHTUSHAR924_SCHEMA_SHI1O";
        String password = "IXCGHX56LF5IF7PD4QLs3O550UJJ$S";
        try {
            Connection conn = DriverManager.getConnection(host, username, password);
            System.out.println("Connected to Oracle database");
        } catch (SQLException e) {
            System.out.println("Failed to connect to Oracle database");
            e.printStackTrace();
        }
    }
}