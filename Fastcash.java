package zip;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import javax.swing.*;

public class Fastcash extends JFrame implements ActionListener {

    JButton deposit,withdrawal,ministatement,fastcash,balanceenquiry,pinchange,exit;
    String pinnumber;
    public Fastcash(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);

JLabel text=new JLabel("Select withdrawl amount");
text.setBounds(210,300,700,35);
text.setForeground(Color.white);
text.setFont(new Font("System", Font.BOLD, 16));
image.add(text);

deposit=new JButton("Rs 100");
deposit.setBounds(170,415,150,30);
deposit.addActionListener(this);
image.add(deposit);


 withdrawal = new JButton("Rs 500");
withdrawal.setBounds(355,415,150,30);
withdrawal.addActionListener(this);
image.add(withdrawal);

 fastcash =new JButton("Rs 1000");
fastcash.setBounds(170,450,150,30);
fastcash.addActionListener(this);
image.add(fastcash);

 ministatement =new JButton("Rs 2000");
ministatement.setBounds(355,450,150,30);
ministatement.addActionListener(this);
image.add(ministatement);

 pinchange =new JButton("Rs 5000");
pinchange.setBounds(355,485,150,30);
pinchange.addActionListener(this);
image.add(pinchange);


 balanceenquiry =new JButton("Rs 10000");
balanceenquiry.setBounds(355,520,150,30);
balanceenquiry.addActionListener(this);
image.add(balanceenquiry);

exit =new JButton(" back");
exit.setBounds(170,520,150,30);
exit.addActionListener(this);
image.add(exit);







        setSize(900,900);
        setLocation(300,0);
         setUndecorated(true);
        setVisible(true);
       
    }
    @Override
    public void actionPerformed(ActionEvent ae){
        // action handling logic can be added here
        if(ae.getSource()==exit){
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
            return;
        }
     
        String amount = ((JButton)ae.getSource()).getText().replaceAll("[^0-9]", "");
        System.out.println("pin=" + pinnumber);
        System.out.println("Button clicked: " + ((JButton)ae.getSource()).getText());
        System.out.println("amount=" + amount);
        Conn conn = new Conn();
        try{
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            int balance = 0;
            while(rs.next()){
                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            if(ae.getSource()!=exit && balance < Integer.parseInt(amount)){
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }
                System.out.println("pin"+pinnumber);
            Date date = new Date();
            String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawal', '"+amount+"')";
            conn.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);



        }catch(SQLException e){
            System.out.println(e);
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public static void main(String[] args){
        new Fastcash(" ");
    }

    // Minimal Deposit stub so Transaction can compile and run without external files.
    // This can be replaced by the real Deposit implementation later.
}
  




