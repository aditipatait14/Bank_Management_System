
package bank.management.system;

import java.sql.*;
import java.io.*;
public class ProjectTable {
    
       
    
    public static void main(String args[]) throws Exception{
        ResultSet rs = null;
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection("jdbc:postgresql:projectdb","postgres","password");
        DatabaseMetaData dbmd = con.getMetaData();
        rs = dbmd.getTables(null,null,null,new String[] {"TABLE"});
        System.out.println("List of tables");
        while(rs.next())
        {
            System.out.println(rs.getString("TABLE_NAME"));
        }
        con.close();
    }
}
