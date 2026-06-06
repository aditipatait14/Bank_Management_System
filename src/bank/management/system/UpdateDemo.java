
package bank.management.system;
import java.sql.*;
import java.io.*;

public class UpdateDemo {
    public static void main(String[] args)throws SQLException
    {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        PreparedStatement ps1 =null,ps2=null;
        int eid;
        String ename;
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       try
       {
        Class.forName("org.postgresql.Driver");
        System.out.println("Driver loaded");
        con = DriverManager.getConnection("jdbc:postgresql:empdb","postgres","password");
        st = con.createStatement();
        ps1 = con.prepareStatement("update employee set name=? where id=?");
 
           if(con!=null)
        {
            System.err.println("Connection succesfull");
            System.out.println("update name using id ");
         
            System.out.println("Enter name");
            ename = br.readLine();
             System.out.println("Enter id");
            eid = Integer.parseInt(br.readLine());
          
            
           
            ps1.setString(1, ename);
            ps1.setInt(2,eid);
            ps1.executeUpdate();
            con.close();
        }
       } catch(Exception e){
           System.out.println("Error"+e);
       }
    }
}

    

