// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package zip;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.util.Random;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

class Signup extends JFrame implements ActionListener {
   JTextField nameTextField;
   JTextField fnameTextField;
   JTextField dobTextField;
   JTextField emailTextField;
   JTextField phoneTextField;
   JTextField addressTextField;
   JTextField cityTextField;
   JTextField stateTextField;
   JTextField pinTextField;
   JButton nextButton;
   JRadioButton maleRadioButton;
   JRadioButton femaleRadioButton;
   JRadioButton marriedRadioButton;
   JRadioButton unmarriedRadioButton;
   JRadioButton otherRadioButton;
   String formno;

   public Signup() {
      this.setLayout((LayoutManager)null);
      this.setTitle("NEW ACCOUNT APPLICATION FORM PAGE 1");
      Random var1 = new Random();
      long var2 = Math.abs(var1.nextLong() % 9000L) + 1000L;
      formno = String.valueOf(var2);
      JLabel var4 = new JLabel("APPLICATION FORM NUMBER " + formno);
      var4.setFont(new Font("Raleway", 1, 60));
      var4.setBounds(140, 30, 600, 40);
      this.add(var4);
      JLabel var5 = new JLabel("Page 1: Additional Details");
      var5.setBounds(290, 80, 400, 40);
      this.add(var5);
      JLabel var6 = new JLabel("Name:");
      var6.setFont(new Font("Raleway", 1, 20));
      var6.setBounds(100, 140, 100, 30);
      this.add(var6);
      this.nameTextField = new JTextField();
      this.nameTextField.setBounds(300, 140, 400, 30);
      this.nameTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.nameTextField);
      JLabel var7 = new JLabel("Father's Name:");
      var7.setFont(new Font("Raleway", 1, 20));
      var7.setBounds(100, 190, 200, 30);
      this.add(var7);
      this.fnameTextField = new JTextField();
      this.fnameTextField.setBounds(300, 190, 400, 30);
      this.fnameTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.fnameTextField);
      JLabel var8 = new JLabel("Date of Birth:");
      var8.setFont(new Font("Raleway", 1, 20));
      var8.setBounds(100, 240, 200, 30);
      this.add(var8);
      this.dobTextField = new JTextField();
      this.dobTextField.setForeground(new Color(105, 105, 105));
      this.dobTextField.setBounds(300, 240, 400, 30);
      this.dobTextField.setFont(new Font("Arial", 1, 14));
      this.dobTextField.setText("MM/DD/YYYY");
      this.add(this.dobTextField);
      JLabel var9 = new JLabel("Gender:");
      var9.setFont(new Font("Raleway", 1, 20));
      var9.setBounds(100, 290, 100, 30);
      this.add(var9);
      this.maleRadioButton = new JRadioButton("Male");
      this.maleRadioButton.setBounds(300, 290, 100, 30);
      this.add(this.maleRadioButton);
      this.femaleRadioButton = new JRadioButton("Female");
      this.femaleRadioButton.setBounds(400, 290, 100, 30);
      this.add(this.femaleRadioButton);
      ButtonGroup var10 = new ButtonGroup();
      var10.add(this.maleRadioButton);
      var10.add(this.femaleRadioButton);
      JLabel var11 = new JLabel("Email Address:");
      var11.setFont(new Font("Raleway", 1, 20));
      var11.setBounds(100, 340, 200, 30);
      this.add(var11);
      this.emailTextField = new JTextField();
      this.emailTextField.setBounds(300, 340, 400, 30);
      this.emailTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.emailTextField);
      JLabel var12 = new JLabel("Phone Number:");
      var12.setFont(new Font("Raleway", 1, 20));
      var12.setBounds(100, 390, 200, 30);
      this.add(var12);
      this.phoneTextField = new JTextField();
      this.phoneTextField.setBounds(300, 390, 400, 30);
      this.phoneTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.phoneTextField);
      JLabel var13 = new JLabel("Marital Status:");
      var13.setFont(new Font("Raleway", 1, 20));
      var13.setBounds(100, 440, 200, 30);
      this.add(var13);
      this.marriedRadioButton = new JRadioButton("Married");
      this.marriedRadioButton.setBounds(300, 440, 100, 30);
      this.add(this.marriedRadioButton);
      this.unmarriedRadioButton = new JRadioButton("Unmarried");
      this.unmarriedRadioButton.setBounds(400, 440, 100, 30);
      this.add(this.unmarriedRadioButton);
      this.otherRadioButton = new JRadioButton("Other");
      this.otherRadioButton.setBounds(500, 440, 100, 30);
      this.add(this.otherRadioButton);
      ButtonGroup var14 = new ButtonGroup();
      var14.add(this.marriedRadioButton);
      var14.add(this.unmarriedRadioButton);
      var14.add(this.otherRadioButton);
      JLabel var15 = new JLabel("Address:");
      var15.setFont(new Font("Raleway", 1, 20));
      var15.setBounds(100, 490, 200, 30);
      this.add(var15);
      this.addressTextField = new JTextField();
      this.addressTextField.setBounds(300, 490, 400, 30);
      this.addressTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.addressTextField);
      JLabel var16 = new JLabel("City:");
      var16.setFont(new Font("Raleway", 1, 20));
      var16.setBounds(100, 540, 200, 30);
      this.add(var16);
      this.cityTextField = new JTextField();
      this.cityTextField.setBounds(300, 540, 400, 30);
      this.cityTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.cityTextField);
      JLabel var17 = new JLabel("State:");
      var17.setFont(new Font("Raleway", 1, 20));
      var17.setBounds(100, 590, 200, 30);
      this.add(var17);
      this.stateTextField = new JTextField();
      this.stateTextField.setBounds(300, 590, 400, 30);
      this.stateTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.stateTextField);
      JLabel var18 = new JLabel("Pin Code:");
      var18.setFont(new Font("Raleway", 1, 20));
      var18.setBounds(100, 640, 200, 30);
      this.add(var18);
      this.pinTextField = new JTextField();
      this.pinTextField.setBounds(300, 640, 400, 30);
      this.pinTextField.setFont(new Font("Arial", 1, 14));
      this.add(this.pinTextField);
      this.nextButton = new JButton("Next");
      this.nextButton.setBounds(620, 700, 80, 30);
      this.nextButton.setBackground(Color.BLACK);
      this.nextButton.setForeground(Color.WHITE);
      this.nextButton.setFont(new Font("Raleway", 1, 14));
      this.add(this.nextButton);
      this.nextButton.addActionListener(this);
      this.getContentPane().setBackground(Color.WHITE);
      this.setSize(850, 800);
      this.setLocation(300, 10);
      this.setVisible(true);
   }

   public void actionPerformed(ActionEvent var1) {
      String var2 = this.nameTextField.getText();
      String var3 = this.fnameTextField.getText();
      String var4 = this.dobTextField.getText();
      String var5 = null;
      if (this.maleRadioButton.isSelected()) {
         var5 = "Male";
      } else if (this.femaleRadioButton.isSelected()) {
         var5 = "Female";
      }

      String var6 = this.emailTextField.getText();
      String var7 = this.phoneTextField.getText();
      String var8 = null;
      if (this.marriedRadioButton.isSelected()) {
         var8 = "Married";
      } else if (this.unmarriedRadioButton.isSelected()) {
         var8 = "Unmarried";
      } else if (this.otherRadioButton.isSelected()) {
         var8 = "Other";
      }

      String var9 = this.addressTextField.getText();
      String var10 = this.cityTextField.getText();
      String var11 = this.stateTextField.getText();
      String var12 = this.pinTextField.getText();

      try {
         if (var2.equals("")) {
            JOptionPane.showMessageDialog((Component)null, "Name is required");
            return;
         }

         if (var3.equals("")) {
            JOptionPane.showMessageDialog((Component)null, "Father's Name is required");
            return;
         }

         if (var4.equals("") || !var4.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog((Component)null, "Valid Date of Birth is required (MM/DD/YYYY)");
            return;
         }

         String var13 = "INSERT INTO signup (name, father_name, dob, gender, email, phone_number, marital_status, `address`, city, state, pincoade) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

         try {
            Conn var14 = new Conn();
            PreparedStatement var15 = var14.c.prepareStatement(var13);
            var15.setString(1, var2);
            var15.setString(2, var3);
            var15.setString(3, var4);
            var15.setString(4, var5);
            var15.setString(5, var6);
            var15.setString(6, var7);
            var15.setString(7, var8);
            var15.setString(8, var9);
            var15.setString(9, var10);
            var15.setString(10, var11);
            var15.setString(11, var12);
            var15.executeUpdate();
            var15.close();
            JOptionPane.showMessageDialog((Component)null, "Data saved");
            setVisible(false);
            new signuptwo(formno).setVisible(true);

         } catch (Exception var16) {
            var16.printStackTrace();
            JOptionPane.showMessageDialog((Component)null, "Error saving data: " + var16.getMessage());
         }
      } catch (Exception var17) {
         var17.printStackTrace();
      }
   }

   public static void main(String[] args) {
      new Signup();
   }
}
