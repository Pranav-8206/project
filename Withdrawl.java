package zip;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Withdrawl extends JFrame implements ActionListener {

JTextField amount;
JButton withdraw, back;
String pinnumber;

     Withdrawl(String pinnumber) {

        this.pinnumber = pinnumber;


        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

    JLabel text=new JLabel("Enter The Amount you want to Withdraw");
    text.setBounds(170,300,400,25);
    text.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
    text.setForeground(java.awt.Color.WHITE);
    image.add(text);



    amount=new JTextField();
    amount.setFont(new java.awt.Font("Raleway", java.awt.Font.BOLD, 22));
    amount.setBounds(170,350,320,25);
    image.add(amount);



     withdraw=new JButton("Withdraw");
    withdraw.setBounds(355,485,150,30);
    withdraw.addActionListener(this);
    image.add(withdraw);


 back=new JButton("Back");
    back.setBounds(355,520,150,30);
    back.addActionListener(this);
    image.add(back);

    




        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                javax.swing.JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
            } else {
                try {
                    Conn conn = new Conn();
                    String query = "insert into bank values('" + pinnumber + "', '" + date + "', 'Withdrawal', '" + number + "')";
                    conn.s.executeUpdate(query);
                    javax.swing.JOptionPane.showMessageDialog(null, "Rs. " + number + " Withdrawn Successfully");
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
            // Code to handle withdraw logic goes here
        } else if (ae.getSource() == back) {
            setVisible(false);
           new Transaction(pinnumber).setVisible(true);
            // Code to handle back button logic goes here
        }
    }

    public static void main(String[] args) {
        new Withdrawl(" ");

    }

}