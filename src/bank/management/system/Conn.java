
package bank.management.system;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    public Conn()
    {
        try{
            Class.forName("org.postgresql.Driver");
            c = DriverManager.getConnection("jdbc:postgresql:bankmanagementsystem","postgres","password");
            s = c.createStatement();
        } catch(Exception e){
            System.out.println(e);
        }
    }
    
}
