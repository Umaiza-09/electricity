package com.example.electricity;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseConnection {
    public Connection database_link;

    public Connection getDBConnection() {
        String url = "jdbc:sqlite:electricity.db";
        try {

            database_link = DriverManager.getConnection(url);
            System.out.println("Connected");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return database_link;
    }
}
