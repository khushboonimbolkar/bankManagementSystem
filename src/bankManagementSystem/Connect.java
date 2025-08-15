package bankManagementSystem;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;
import java.sql.*;

public class Connect {
    Connection connection;
    Statement statement;
    public Connect(){
      try{
          connection= DriverManager.getConnection("" +
                  "jdbc:mysql://localhost:3306/bankmanagementsystem","root","khushboo29@8989");
          statement =connection.createStatement();
      }catch(Exception e){
           e.printStackTrace();
        }
    }


}
