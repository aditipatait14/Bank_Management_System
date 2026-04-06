
package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignupOne extends JFrame implements ActionListener 
{
    long random;
    JTextField nameTextField,fnameTextField,emailTextField,addressTextField,cityTextField,stateTextField,pinTextField;
    JButton next;
    JRadioButton male,female,other,married ,unmarried;
    JDateChooser dateChooser;
    
    SignupOne(){
      
        setLayout(null);
     Random ran = new Random();
     random = Math.abs((ran.nextLong() % 9000L) + 1000L);
     
     ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bankicon.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(25,10,100,100);
         add(label);
     
         JPanel panel = new JPanel();
         panel.setSize(500,600);
         panel.setBackground(new Color(0,0,0,40));
         panel.setBounds(250,125,800,600);
         
     JLabel formno = new JLabel("APPLICATION FORM NO "+random);
     formno.setFont(new Font("Raleway",Font.BOLD,32)); 
     formno.setBounds(400,20,700,40);
     add(formno);

     JLabel personalDetails = new JLabel("Page 1: personal details");
     personalDetails.setFont(new Font("Raleway",Font.BOLD,22)); 
     personalDetails.setBounds(500,80,400,30);
     add(personalDetails);

     JLabel name = new JLabel("Name:");
     name.setFont(new Font("Raleway",Font.BOLD,20)); 
     name.setBounds(300,140,100,30);
     add(name);
     
     nameTextField = new JTextField();
     nameTextField.setFont(new Font("Raleway",Font.BOLD,14));
     nameTextField.setBounds(500,140,400,30);
     add(nameTextField);
     
     JLabel fname = new JLabel("Father's Name:");
     fname.setFont(new Font("Raleway",Font.BOLD,20)); 
     fname.setBounds(300,190,200,30);
     add(fname);
     
     fnameTextField = new JTextField();
     fnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
     fnameTextField.setBounds(500,190,400,30);
     add(fnameTextField);
     
      JLabel dob = new JLabel("Date of Birth:");
     dob.setFont(new Font("Raleway",Font.BOLD,20)); 
     dob.setBounds(300,240,200,30);
     add(dob);
     
     dateChooser = new JDateChooser();
     dateChooser.setBounds(500,240,400,30);
     dateChooser.setForeground(new  Color(105,105,105));
     add(dateChooser);
     
     JLabel gender = new JLabel("Gender:");
     gender.setFont(new Font("Raleway",Font.BOLD,20)); 
     gender.setBounds(300,290,200,30);
     add(gender);
     
     male = new JRadioButton("Male");
     male.setBounds(500,290,60,30);
     add(male);
     
     
     female = new JRadioButton("Female");
     female.setBounds(600,290,120,30);
     add(female);
     
     ButtonGroup gendergroup = new ButtonGroup();
     gendergroup.add(male);
     gendergroup.add(female);
     
     
       JLabel email = new JLabel("Email Address:");
     email.setFont(new Font("Raleway",Font.BOLD,20)); 
     email.setBounds(300,340,200,30);
     add(email);
     
     emailTextField = new JTextField();
     emailTextField.setFont(new Font("Raleway",Font.BOLD,14));
     emailTextField.setBounds(500,340,400,30);
     add(emailTextField);
     
       JLabel marital = new JLabel("Marital Status:");
     marital.setFont(new Font("Raleway",Font.BOLD,20)); 
     marital.setBounds(300,390,200,30);
     add(marital);
     
     married= new JRadioButton("Married");
     married.setBounds(500,390,100,30);
     add(married);
     
     
     unmarried = new JRadioButton("Unmarried");
     unmarried.setBounds(650,390,100,30);
     add(unmarried);
     
     other = new JRadioButton("Other");
     other.setBounds(800,390,100,30);
     add(other);
     
     ButtonGroup maritalgroup = new ButtonGroup();
     maritalgroup.add(married);
     maritalgroup.add(unmarried);
     maritalgroup.add(other);
     
    JLabel address = new JLabel("Adress:");
    address.setFont(new Font("Raleway",Font.BOLD,20)); 
    address.setBounds(300,440,200,30);
    add(address);
    
     addressTextField = new JTextField();
     addressTextField.setFont(new Font("Raleway",Font.BOLD,14));
     addressTextField.setBounds(500,440,400,30);
     add(addressTextField);
    
     JLabel city = new JLabel("City:");
     city.setFont(new Font("Raleway",Font.BOLD,20)); 
     city.setBounds(300,490,200,30);
     add(city);
     
     cityTextField = new JTextField();
     cityTextField.setFont(new Font("Raleway",Font.BOLD,14));
     cityTextField.setBounds(500,490,400,30);
     add(cityTextField);
     
     JLabel state = new JLabel("State:");
     state.setFont(new Font("Raleway",Font.BOLD,20)); 
     state.setBounds(300,540,200,30);
     add(state);
     
     stateTextField = new JTextField();
     stateTextField.setFont(new Font("Raleway",Font.BOLD,14));
     stateTextField.setBounds(500,540,400,30);
     add(stateTextField);
     
     JLabel pincode = new JLabel("Pin Code:");
     pincode.setFont(new Font("Raleway",Font.BOLD,20)); 
     pincode.setBounds(300,590,200,30);
     add(pincode);
     
     pinTextField = new JTextField();
     pinTextField.setFont(new Font("Raleway",Font.BOLD,14));
     pinTextField.setBounds(500,590,400,30);
     add(pinTextField);
     
     next = new JButton("Next");
     next.setBackground(Color.BLACK);
     next.setForeground(Color.WHITE);
     next.setFont(new Font("Raleway",Font.BOLD,14));
     next.setBounds(620,630,80,30);
     next.addActionListener(this);
     add(next);
     
     
     ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/bgimages.jpeg"));
        Image i5 = i4.getImage().getScaledInstance(1600,800,Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel label1 = new JLabel(i6);
        label1.setBounds(0,0,1600,800);
         add(label1);
         label1.add(panel);
        
    setSize(1600,800);
    setLocation(350,10);
    setVisible(true);
}
    public void actionPerformed(ActionEvent ae){
        String formno = "" +random;
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";
        } else if(female.isSelected()){
            gender = "Female";
        }
        
        String email = emailTextField.getText();
        String marital = null;
        if(married.isSelected()){
            marital = "Married";
        } else if(unmarried.isSelected()){
            marital = "Unmarried";
            
        } else if(other.isSelected()){
            marital = "Other";
        }
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pin = pinTextField.getText();
        
        try {
            if(name.equals("")){
                JOptionPane.showMessageDialog(null,"Name is required");
            } else if(fname.equals("")){
                JOptionPane.showMessageDialog(null,"Father Name is required");
            } else if(dob.equals("")){
                JOptionPane.showMessageDialog(null,"Date of Birth is required");
            } else  if(male.isSelected() == false && female.isSelected() == false){
                JOptionPane.showMessageDialog(null,"Please select gender");
            }
             else if(email.equals("")){
                JOptionPane.showMessageDialog(null,"Email is required");
            
            } else if(married.isSelected() == false && unmarried.isSelected() == false && other.isSelected()== false){
                JOptionPane.showMessageDialog(null,"Marital status is Required");
            }
             else if(address.equals("")){
                JOptionPane.showMessageDialog(null,"Address is required");
            } else if(city.equals("")){
                JOptionPane.showMessageDialog(null,"City Name is required");
            }else if(state.equals("")){
                JOptionPane.showMessageDialog(null,"State Name is required");
            }else if(pin.equals("")){
                JOptionPane.showMessageDialog(null,"Pin code is required");
            }
            else{
                Conn c = new Conn();
                String query ="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                c.s.executeUpdate(query);
                
                setVisible(false);
                new SignupTwo(formno).setVisible(true);
                
            }
        } catch(Exception e){
            System.out.println(e);
        }
       
        
    }
           
    
    public static void main(String args[]){
        new SignupOne();
    }
}
