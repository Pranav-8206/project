package zip;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JButton back;
    String pinnumber;

    public BalanceEnquiry( String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

back=new JButton("BACK");
back.setBounds(355,520,150,30);
back.addActionListener(this);
image.add(back);


Conn conn = new Conn();
int balance = 0;
        try{
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            while(rs.next()){
                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
        }catch(Exception e){
            System.out.println(e);

        }

          JLabel text = new JLabel("Your current account balance is Rs " + balance);
            text.setForeground(Color.WHITE);
            text.setBounds(200, 300, 400, 20);
            image.add(text);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setUndecorated(true);
        setVisible(true);
        // Constructor implementation
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
       if(ae.getSource() == back) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        new BalanceEnquiry(" ");
        // Implementation for balance enquiry
    }
    
}
// Simple placeholder Transactions class to resolve reference from BalanceEnquiry
class Transactions extends JFrame {
    public Transactions(String pinnumber) {
    //     setTitle("Transactions");
    //     setSize(400, 300);
    //     setLocationRelativeTo(null);
    //     setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    //     // add(l);
    // }

}
}