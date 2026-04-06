
package bank.management.system;
import java.sql.*;
import java.io.*;
import java.util.*;

public class SwitchCase {
    
    public static void main(String[] args)throws SQLException
    { 
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps1=null;
          PreparedStatement ps2=null;
          PreparedStatement ps3=null;
        int mno;
        int ch;
        String mname,mcolor,sim_type,NetworkType,BatteryCapacity,InternalStorage,Ram,ProcessorType;

        try
        {
            Scanner sc = new Scanner(System.in);
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection("jdbc:postgresql:mobdb","postgres","abcd1234");
            if(con==null)
            
                System.out.println("Connection failed");
            else
            {
                System.out.print("Connection succesfull");
                stmt = con.createStatement();
                ps1 = con.prepareStatement("Insert into Mobile values(?,?,?,?,?,?,?,?,?)");
                ps2 = con.prepareStatement("delete from Mobile where mno=?");
                ps3 = con.prepareStatement("update Mobile set mname=? where mno=?");
                
                do{
               System.out.println("Enter 1 for Display,Enter 2 for insert,Enter 3 for Delete,Enter 4 for update,Enter 5 forsearch Enter 6 for Exit");
               ch = sc.nextInt();
               
               switch(ch)
               {
                   case 1:
                   
                 rs = stmt.executeQuery("Select*from Mobile");
                while(rs.next())
                {
                    System.out.println("Mobile no ="+rs.getInt(1));
                    System.out.println("Mobile NAME ="+rs.getString(2));
                    System.out.println("Model color="+rs.getString(3));
                    System.out.println("Sim Type="+rs.getString(4));
                    System.out.println("Network Type="+rs.getString(5));
                    System.out.println("Battery Capacity="+rs.getString(6));
                    System.out.println("InternalStorage="+rs.getString(7));
                    System.out.println("RAM="+rs.getString(8));
                    System.out.println("Processor Type="+rs.getString(9));


                    
                }
                break;
                   case 2:
                       System.out.println("Enter the Mobile no,Mobile name, model color,sim type,Network type,Battery Capacity,Internal storage,Ram,Processor Type");
                       mno = sc.nextInt();
                       mname = sc.next();
                       mcolor = sc.next();
                       sim_type = sc.next();
                       NetworkType = sc.next();
                       BatteryCapacity = sc.next();
                       InternalStorage = sc.next();
                       Ram = sc.next();
                       ProcessorType = sc.next();
                       ps1.setInt(1,mno);
                       ps1.setString(2, mname);
                       ps1.setString(3, mcolor);
                       ps1.setString(4, sim_type);
                       ps1.setString(5, NetworkType);
                       ps1.setString(6, BatteryCapacity);
                        ps1.setString(7, InternalStorage);
                         ps1.setString(8, Ram);
                          ps1.setString(9, ProcessorType);
                       ps1.executeUpdate();
                       break;
                   case 3:
                       System.out.println("Enter the Mobile no to be deleted");
                       mno = sc.nextInt();
                       ps2.setInt(1,mno);
                       ps2.executeUpdate();
                       break;
                       
                   case 4:
                       System.out.println("Enter the Mobile no to be updated");
                       System.out.println("Enter name");
                       mname = sc.next();
                       System.out.println("Enter no");
                       mno= sc.nextInt();
                       ps3.setString(1, mname);
                       ps3.setInt(2,mno);
                       ps3.executeUpdate();
                      break;
                   case 5:
                        System.out.println("Enter the mobile number to be searched");
                        mno = sc.nextInt();
                         rs = stmt.executeQuery("select*from Mobile where mno="+mno);
                         
                         if(rs.next()){
                             System.out.println("Mobile Number="+rs.getInt(1));
                             System.out.println("Mobile NAME ="+rs.getString(2));
                    System.out.println("Model color="+rs.getString(3));
                    System.out.println("Sim Type="+rs.getString(4));
                    System.out.println("Network Type="+rs.getString(5));
                    System.out.println("Battery Capacity="+rs.getString(6));
                    System.out.println("InternalStorage="+rs.getString(7));
                    System.out.println("RAM="+rs.getString(8));
                    System.out.println("Processor Type="+rs.getString(9));
                             
                         } else
                         {
                             System.out.println("Mobile no notfound");
                         }
                         break;
                   case 6:
                       System.exit(0);
                       break;
                               
            }
               
                }
                while(ch!=7);
                con.close();
            }
        }
        catch(Exception e)
        {
            System.out.println("Error"+e);
        }
    }
           
}


