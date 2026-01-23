package com.chat.app;



import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.SQLException;



public class DBUtil {

    // Port 3306 and database chatDB must match your MySQL setup

    private static final String URL = "jdbc:mysql://localhost:3306/chatDB";

    private static final String USER = "root";

    private static final String PASS = "IloveyouJesus@1893"; // Put your actual password here



    public static Connection getConnection() throws SQLException, ClassNotFoundException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(URL, USER, PASS);

    }

}