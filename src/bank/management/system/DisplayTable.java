
package bank.management.system;
import java.sql.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;



public class DisplayTable extends JFrame implements ActionListener{
    
    JTextField cardTextField,nameTextField,descriptionTextField,statusTextField;
    JButton b1 ,b2;
    JFrame f;
    JScrollPane jsp;
    JTable jt;
    DefaultTableModel model = new DefaultTableModel();
    
    DisplayTable(){
          setLayout(null);
           
        JLabel cardno = new JLabel("Project ID:");
         cardno.setFont(new Font("Raleway",Font.BOLD,28));
         cardno.setBounds(120,150,170,40);
         add(cardno);
        
          cardTextField = new JTextField();
         cardTextField.setBounds(360,150,260,30);
         cardTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(cardTextField);
         
          JLabel name = new JLabel("Project Name: ");
         name.setFont(new Font("Raleway",Font.BOLD,28));
         name.setBounds(120,190,240,40);
         add(name);
        
         nameTextField = new JTextField();
         nameTextField.setBounds(360,190,260,30);
        nameTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(nameTextField);
         
           JLabel description = new JLabel("Project DE: ");
         description.setFont(new Font("Raleway",Font.BOLD,28));
         description.setBounds(120,230,240,40);
         add(description);
        
         descriptionTextField = new JTextField();
         descriptionTextField.setBounds(360,230,260,30);
        descriptionTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(descriptionTextField);
         
            JLabel status = new JLabel("Project Status: ");
         status.setFont(new Font("Raleway",Font.BOLD,28));
        status.setBounds(120,270,260,40);
         add(status);
        
        statusTextField= new JTextField();
         statusTextField.setBounds(360,270,260,30);
        statusTextField.setFont(new Font("Arial",Font.BOLD,14));
         add(statusTextField);
         
           b1 = new JButton("INSERT ");
         b1.setBounds(400,400,100,30);
         b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
         b1.addActionListener(this);
         add(b1);
         
          b2= new JButton("DISPLAY");
         b2.setBounds(550,400,100,30);
         b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
         b2.addActionListener(this);
         add(b2);
         
         jt =new JTable(model);
         
         model.addColumn("Project ID");
         model.addColumn("Project Name ");
         model.addColumn("Project Description");
         model.addColumn("Project Status");
         
         jsp = new JScrollPane(jt);
         jsp.setBounds(5,310,400,400);
         add(jsp);
       setSize(800,800);
       setVisible(true);
       setLocation(350,200);
    }
    
    public void actionPerformed(ActionEvent ae){
         Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        PreparedStatement ps1 ,ps2 = null;
       
         try
        {
            Scanner sc = new Scanner(System.in);
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection("jdbc:postgresql:projectdb","postgres","abcd1234");
            if(con==null)
            
                System.out.println("Connection failed");
            else
            {
                System.out.print("Connection succesfull");
                stmt = con.createStatement();
                ps1 = con.prepareStatement("insert into project2 values(?,?,?,?)");
                rs = stmt.executeQuery("select*from project2");
                if(ae.getSource() == b1){
                    int id = Integer.parseInt(cardTextField.getText());
                    String name = nameTextField.getText();
                    String description = descriptionTextField.getText();
                    String status = statusTextField.getText();
                
                
            
                ps1.setInt(1,id);
                ps1.setString(2,name);
                ps1.setString(3,description);
                ps1.setString(4,status);
                ps1.executeUpdate();
                }
                else if(ae.getSource() == b2){
                    while(rs.next()){
                        
                      String ob[]= {rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4)};
                      model.addRow(ob);
                      
                        
                    }
                    
                    
                                }
            } con.close();
        } catch(Exception e){
            System.out.println(e);
           
        }
    }
    public static void main(String args[]){
        new DisplayTable();
        
           
        }
        
   
}
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
                    
        
