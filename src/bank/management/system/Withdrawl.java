package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class Withdrawl extends JFrame implements ActionListener{
    
    JTextField amount;
    JButton withdraw,back;
    String pinnumber;
    
    Withdrawl(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/iconimage1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,750,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(200,0,900,750);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,14));
        text.setBounds(200,150,400,20);
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(210,200,300,25);
        image.add(amount);
        
         withdraw = new JButton("Withdraw");
       withdraw.setBounds(355,330,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
         back = new JButton("Back");
        back.setBounds(355,370,150,30);
        back.addActionListener(this);
        image.add(back);
        
     getContentPane().setBackground(Color.darkGray);
        
         setSize(1600,800);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == withdraw){
           String number = amount.getText();
           Date date = new Date();
           if(number.equals("")){
               JOptionPane.showMessageDialog(null,"Please enter the amount you want to Withdraw");
               
           }
           else{
               try{
                   
               
               Conn conn = new Conn();
               String query = "insert into bank values('"+pinnumber+"','"+date+"','Withdrawl','"+number+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs "+number+" Withdraw Succesfully");
               setVisible(false);
               new Transactions(pinnumber).setVisible(true);
               
               }
                catch(Exception e){
                    System.out.println(e);
                }
           }
        } else if(ae.getSource() == back){
             setVisible(false);
         new Transactions(pinnumber).setVisible(true);
    }
    }
    public static void main(String args[]){
        new Withdrawl("");
    }
}
