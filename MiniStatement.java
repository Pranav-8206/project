package zip;
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class MiniStatement extends JFrame {
    MiniStatement(String pinnumber) {
        setTitle("Mini Statement");
        setLayout(null);

        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 360, 400);
        add(mini);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);
        add(card);

        JLabel balancelabel = new JLabel();
        balancelabel.setBounds(20, 400, 300, 20);
        add(balancelabel);


        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '" + pinnumber + "'");
            while (rs.next()) {
                card.setText("Card Number: " + rs.getString("cardnumber").substring(0,4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        try {
            Conn conn = new Conn();
            int balance = 0;
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '" + pinnumber + "'");
    String text = "<html>";

while(rs.next()) {

    String date = rs.getString("date");
    String type = rs.getString("type").trim();
    String amount = rs.getString("amount");

    text += date + "&nbsp;&nbsp;" + type + "&nbsp;&nbsp;" + amount + "<br><br>";

    if(type.equalsIgnoreCase("Deposit")) {
        balance += Integer.parseInt(amount);
    } else if(type.equalsIgnoreCase("Withdrawal")) {
        balance -= Integer.parseInt(amount);
    }
}

text += "</html>";
mini.setText(text);
            balancelabel.setText("Your Current Account Balance is Rs " + balance);
        } catch (Exception e) {
            System.out.println(e);
        }

        setSize(400, 600);
        setLocation(30, 20);
        getContentPane().setBackground(Color.WHITE);
        setUndecorated(true);
        setVisible(true);
    }
    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
}
