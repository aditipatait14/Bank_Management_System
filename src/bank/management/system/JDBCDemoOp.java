
package bank.management.system;
import java.sql.*;
import java.io.*;

public class JDBCDemoOp {
    public static void main(String[] args)throws SQLException
    {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        PreparedStatement ps1 =null,ps2=null;
        int eid,esal;
        String ename;
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       try
       {
        Class.forName("org.postgresql.Driver");
        System.out.println("Driver loaded");
        con = DriverManager.getConnection("jdbc:postgresql:empdb","postgres","abcd1234");
        st = con.createStatement();
        ps1 = con.prepareStatement("Insert into employee values(?,?,?)");
        ps2 = con.prepareStatement("Delete from employee where id = ?");
        
        if(con!=null)
        {
            System.err.println("Connection succesfull");
            System.out.println("Enter the employee id ,employee name and employee salary to be inserted");
           eid = Integer.parseInt(br.readLine());
           ename = br.readLine();
           esal = Integer.parseInt(br.readLine());
            
            ps1.setInt(1,eid);
            ps1.setString(2, ename);
            ps1.setInt(3,esal);
            ps1.executeUpdate();
            
            System.out.println("Enter the employee id to be deleted");
            eid = Integer.parseInt(br.readLine());
            ps2.setInt(1,eid);
            ps2.executeUpdate();
            con.close();
            
        }
       }
        catch(Exception e){
                System.out.println("Error"+e);
                }
     
    }
    }
    

