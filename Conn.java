package zip;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
           c = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/bankmanegmentsystem",
    "root",
    "WJ28@krhps"
);
            s = c.createStatement();
            System.out.println("Connection Established");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
