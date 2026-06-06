
package bank.management.system;

import java.sql.*;

public class DonarTable {
    
    public static void main(String args[]) throws Exception
    {
        
        Statement stmt;
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection("jdbc:postgresql:projectdb","postgres","password");
      stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("select*from project2");
        ResultSetMetaData rsmd = rs.getMetaData();
        
       
        int noOfColumns = rsmd.getColumnCount();
        System.out.println("Number of columns "+noOfColumns);
        for(int i=1;i<=noOfColumns;i++){
            System.out.println("Column No "+i);
            System.out.println("Column Name "+rsmd.getColumnName(i));
             System.out.println("Column Type "+rsmd.getColumnTypeName(i));
              System.out.println("Column display size "+rsmd.getColumnDisplaySize(i));
        }con.close();
    }
    
}
