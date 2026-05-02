package bank.management.system;

import java.sql.*;


public class Con {

    Connection con;
    Statement stmt;

    public Con(){
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","1291");
            stmt = con.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
