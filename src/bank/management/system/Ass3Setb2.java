
package bank.management.system;
import java.sql.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Ass3Setb2 extends JFrame implements ActionListener{
    JTextField cardTextField,nameTextField,descriptionTextField,statusTextField;
    JButton b1 ,b2,b3,b4,b5;
    JRadioButton r1,r2,r3,r4,r5,r6,r7,r8;
    JFrame f;
    Ass3Setb2(){
           setLayout(null);
           
           JLabel text = new JLabel("Co-WIN Registration");
         text.setFont(new Font("Raleway",Font.BOLD,24));
         text.setBounds(250,30,300,40);
         add(text);
         
        JLabel cardno = new JLabel("AadharCard no:");
         cardno.setFont(new Font("Raleway",Font.BOLD,18));
         cardno.setBounds(120,140,170,40);
         add(cardno);
        
          cardTextField = new JTextField();
         cardTextField.setBounds(360,140,260,30);
         cardTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(cardTextField);
         
         JLabel byear = new JLabel("Birth Year:");
         byear.setFont(new Font("Raleway",Font.BOLD,18));
         byear.setBounds(120,200,170,40);
         add(byear);
        
          nameTextField = new JTextField();
         nameTextField.setBounds(360,200,260,30);
         nameTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(nameTextField);
         
         JLabel mno = new JLabel("Mobile No:");
        mno.setFont(new Font("Raleway",Font.BOLD,18));
         mno.setBounds(120,260,170,40);
         add(mno);
        
          descriptionTextField = new JTextField();
         descriptionTextField.setBounds(360,260,260,30);
         descriptionTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(descriptionTextField);
       
         JLabel agroup = new JLabel("Age Group:");
       agroup.setFont(new Font("Raleway",Font.BOLD,18));
         agroup.setBounds(120,320,170,40);
         add(agroup);
         
         r1= new JRadioButton("18 & above");
         r1.setFont(new Font("Raleway",Font.BOLD,16));
         r1.setBounds(360,320,150,40);
     add(r1);
     
     
     r2 = new JRadioButton("45 &above");
     r2.setFont(new Font("Raleway",Font.BOLD,16));
     r2.setBounds(570,320,150,40);
      add(r2);
     
     ButtonGroup agroupe = new ButtonGroup();
     agroupe.add(r1);
     agroupe.add(r2);
     
      JLabel hs = new JLabel("Select Hospital:");
        hs.setFont(new Font("Raleway",Font.BOLD,18));
         hs.setBounds(120,380,170,40);
         add(hs);
     
      statusTextField = new JTextField();
        statusTextField.setBounds(360,380,260,30);
         statusTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(statusTextField);
     
           JLabel vaccines = new JLabel("Vaccines:");
       vaccines.setFont(new Font("Raleway",Font.BOLD,18));
         vaccines.setBounds(120,440,170,40);
         add(vaccines);
         
         r3= new JRadioButton("Covishield");
         r3.setFont(new Font("Raleway",Font.BOLD,16));
         r3.setBounds(250,440,150,40);
     add(r3);
     
     
     r4 = new JRadioButton("Covaxin");
     r4.setFont(new Font("Raleway",Font.BOLD,16));
     r4.setBounds(400,440,150,40);
      add(r4);
      
      r5 = new JRadioButton("Sputnik V");
     r5.setFont(new Font("Raleway",Font.BOLD,16));
     r5.setBounds(570,440,150,40);
      add(r5);
     
     ButtonGroup vaccine = new ButtonGroup();
    vaccine.add(r3);
     vaccine.add(r4);
     vaccine.add(r5);
     
        JLabel time = new JLabel("Time Slot:");
       time.setFont(new Font("Raleway",Font.BOLD,18));
         time.setBounds(120,500,170,40);
         add(time);
         
         r6= new JRadioButton("Morning");
         r6.setFont(new Font("Raleway",Font.BOLD,16));
         r6.setBounds(250,500,150,40);
     add(r6);
     
     
     r7 = new JRadioButton("Afternoon");
     r7.setFont(new Font("Raleway",Font.BOLD,16));
     r7.setBounds(400,500,150,40);
      add(r7);
      
      r8 = new JRadioButton("Evening");
     r8.setFont(new Font("Raleway",Font.BOLD,16));
     r8.setBounds(570,500,150,40);
      add(r8);
     
     ButtonGroup times = new ButtonGroup();
    times.add(r6);
     times.add(r7);
     times.add(r8);
     
        b1 = new JButton("INSERT ");
         b1.setBounds(50,600,100,30);
         b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
         b1.addActionListener(this);
         add(b1);
         
          b2 = new JButton("UPDATE ");
         b2.setBounds(200,600,100,30);
         b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
         add(b2);
         
          b3 = new JButton("DELETE ");
         b3.setBounds(350,600,100,30);
         b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
         b3.addActionListener(this);
         add(b3);
         
          b4 = new JButton("VIEW ");
         b4.setBounds(500,600,100,30);
         b4.setBackground(Color.BLACK);
        b4.setForeground(Color.WHITE);
         b4.addActionListener(this);
         add(b4);
         
          b5 = new JButton("SEARCH ");
         b5.setBounds(650,600,100,30);
         b5.setBackground(Color.BLACK);
        b5.setForeground(Color.WHITE);
         b5.addActionListener(this);
         add(b5);
         
          setSize(800,800);
          setVisible(true);
       setLocation(350,200);
    }
    public void actionPerformed(ActionEvent ae){
        
         Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps1 ,ps2,ps3 ,ps4= null;
       
         try
        {
            Scanner sc = new Scanner(System.in);
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection("jdbc:postgresql:vaccine","postgres","abcd1234");
            if(con==null)
            
                System.out.println("Connection failed");
            else
            {
                System.out.print("Connection succesfull");
                stmt = con.createStatement();
                ps1 = con.prepareStatement("insert into register values(?,?,?,?,?,?,?)");
                rs = stmt.executeQuery("select*from register");
                 
                if(ae.getSource() == b1){
                    String aadharno= cardTextField.getText();
                    int year = Integer.parseInt(nameTextField.getText());
                    if(year == 0000){
                        JOptionPane.showMessageDialog(null,"please enter correct birth year");
                    }
                    String mobileno = descriptionTextField.getText();
                    String age = null;
                    if(r1.isSelected()){
                        age ="18 & above";
                    } else if(r2.isSelected()){
                        age = "45 &above";
                    }
                     String hospital = statusTextField.getText();
                     String vaccine = null;
                     if(r3.isSelected()){
                        vaccine ="Covishield";
                    } else if(r4.isSelected()){
                        vaccine = "Covaxin";
                    } else if(r5.isSelected()){
                        vaccine = "Sputnik V";
                    }
                     String timeslot = null;
                      if(r6.isSelected()){
                        timeslot ="Morning";
                    } else if(r7.isSelected()){
                        timeslot = "Afternoon";
                    } else if(r8.isSelected()){
                       timeslot = "Evening";
                    }
                
            
                ps1.setString(1,aadharno);
                ps1.setInt(2,year);
                ps1.setString(3,mobileno);
                ps1.setString(4, age);
                 ps1.setString(5, hospital);
                  ps1.setString(6, vaccine);
                  ps1.setString(7, timeslot);
                
                ps1.executeUpdate();
                } else if (ae.getSource() == b2)
                {
                        
                     ps3 = con.prepareStatement("update register set adharno=? where mobileno=?");
                          String adharno= cardTextField.getText();
                     String mobileno = descriptionTextField.getText();
                       ps3.setString(1, adharno);
                       ps3.setString(2,mobileno);
                       ps3.executeUpdate();
                          
                } else if(ae.getSource() == b3)
                {
                    ps4 = con.prepareStatement("delete from register where mobileno=?");
                    String mobileno = descriptionTextField.getText();
                    ps4.setString(1,mobileno);
                    ps4.executeUpdate();
                    JOptionPane.showMessageDialog(null,"deleted");
                } else if(ae.getSource()== b4){
                
            }  else if(ae.getSource() == b5){
                 ResultSet rs1= null;
                 String s = JOptionPane.showInputDialog(this,"Enter mobile no to be searched");
                 ps2 = con.prepareStatement("select*from register where mobileno=?");
                 ps2.setString(1,s);
                 
                 rs1= ps2.executeQuery();
                 if(rs1.next()){
                     cardTextField.setText(rs1.getString(1));
                     nameTextField.setText(rs1.getString(2));
                     descriptionTextField.setText(rs1.getString(3));
                     
                     statusTextField.setText(rs1.getString(5));
                     
                     
                 }
                   
            }
            } }
         catch(Exception e)
         {
                    System.out.println("Error"+e);
                    }
    }
    public static void main(String args[]){
        new Ass3Setb2();
    }
        
}
