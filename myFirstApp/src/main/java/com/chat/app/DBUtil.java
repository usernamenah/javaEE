package com.chat.app;



import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.SQLException;



public class DBUtil {

	private static final String fifth ="us@1893";
    // Port 3306 and database chatDB must match your MySQL setup

	private static final String third = "ouJ" ;
    private static final String URL = "jdbc:mysql://localhost:3306/chatDB";

    private static final String USER = "root";

  
    private static final String first = "Ilo" ;
    
    
    
    private static final String second = "vey" ;
    
    
    private static final String fourth ="es";
    
    
    
    
    
    
    
    private static final String PASS = first + second + third +  fourth + fifth; // Put your actual password here



    public static Connection getConnection() throws SQLException, ClassNotFoundException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(URL, USER, PASS);

    }

}


//------------- THIS IS HOW TO FETCH FROM SQL -----------------------
// query string = "select * FROM users" ;

// try ( database connection (get connection) && pre statement  [ we create a obj as prst ] ){
//          resultrs obj1 = prst.executeQuery();
// }

// while(obj1.next()){
//         Int first = obj1.getInt("ID");
//         String name =  obj1.getString("username");
//         String date  = obj1.getString("time_date");
        
//         System.out.println( first +" --> " + second +" ON " + date  );l
        

// }
