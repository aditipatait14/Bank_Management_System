
package bank.management.system;
import java.sql.*;
import java.io.*;

public class JDbcDemo {
    
    public static void main(String[] args)throws SQLException
    { 
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        try
        {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection("jdbc:postgresql:empdb","postgres","password");
            if(con==null)
            
                System.out.println("Connection failed");
            else
            {
                System.out.print("Connection succesfull");
                stmt = con.createStatement();
                rs = stmt.executeQuery("Select*from employee");
                while(rs.next())
                {
                    System.out.println("EMP ID ="+rs.getInt(1));
                    System.out.println("EMP NAME ="+rs.getString(2));
                    System.out.println("salary ="+rs.getInt(3));
                    
                }
                con.close();
            }
        }
        catch(Exception e)
        {
            System.out.println("Error"+e);
        }
    }
           
}  
    
        
    


