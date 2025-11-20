package employee.management.system;

import java.sql.*;

public class Conn {
    
    Connection c;
    Statement s;
    
//    Steps to connect the databse MYSQL
    
    
    
    // 4-> executing mysql queried
    // 4-> Closing the connections
  
    public Conn () {
        try {
            // 1-> register the driver class
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // 2-> Creating the connection string
            c = DriverManager.getConnection("jdbc:mysql:///employeemanagementsystem", "username", "password");
            
            // 3-> creating statement
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
