package zip;


// package declaration removed to match expected default package
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import javax.swing.*;
// removed import of signupthree; a minimal fallback class is provided below

public class signuptwo extends JFrame implements ActionListener {

    JComboBox<String> religionTextField;
    JComboBox<String> categoryTextField;
    JComboBox<String> incomeTextField;
    JComboBox<String> educationTextField;
    JComboBox<String> occupationTextField;

    JTextField qualificationTextField;
    JTextField panNumberTextField;
    JTextField aadharNumberTextField;

    JRadioButton seniorYesRadio;
    JRadioButton seniorNoRadio;
    JRadioButton existingYesRadio;
    JRadioButton existingNoRadio;

    JButton nextButton;

    String formno;

    public signuptwo(String formno) {

        this.formno = formno;

        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Page 2 : Additional Details");
        heading.setBounds(250,40,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,22));
        add(heading);
        JLabel religion = new JLabel("Religion");
religion.setBounds(100,120,150,30);
religion.setFont(new Font("Raleway",Font.BOLD,18));
add(religion);

religionTextField = new JComboBox<>(new String[]{
"Hindu","Muslim","Christian","Sikh","Other"
});
religionTextField.setBounds(300,120,300,30);
add(religionTextField);
JLabel category = new JLabel("Category");
category.setBounds(100,170,150,30);
category.setFont(new Font("Raleway",Font.BOLD,18));
add(category);

categoryTextField = new JComboBox<>(new String[]{
"General","OBC","SC","ST","Other"
});
categoryTextField.setBounds(300,170,300,30);
add(categoryTextField);
JLabel income = new JLabel("Income");
income.setBounds(100,220,150,30);
income.setFont(new Font("Raleway",Font.BOLD,18));
add(income);

incomeTextField = new JComboBox<>(new String[]{
    "Null",
    "< 1,50,000",
    "< 2,50,000",
    "< 5,00,000",
    "> 5,00,000"
});
incomeTextField.setBounds(300,220,300,30);
add(incomeTextField);

// Education
JLabel education = new JLabel("Education");
education.setBounds(100,270,150,30);
education.setFont(new Font("Raleway",Font.BOLD,18));
add(education);

educationTextField = new JComboBox<>(new String[]{
    "Non-Graduate",
    "Graduate",
    "Post-Graduate",
    "Doctorate",
    "Other"
});
educationTextField.setBounds(300,270,300,30);
add(educationTextField);

// Qualification
JLabel qualification = new JLabel("Qualification");
qualification.setBounds(100,320,150,30);
qualification.setFont(new Font("Raleway",Font.BOLD,18));
add(qualification);

qualificationTextField = new JTextField();
qualificationTextField.setBounds(300,320,300,30);
add(qualificationTextField);

// PAN Number
JLabel pan = new JLabel("PAN Number");
pan.setBounds(100,370,150,30);
pan.setFont(new Font("Raleway",Font.BOLD,18));
add(pan);

panNumberTextField = new JTextField();
panNumberTextField.setBounds(300,370,300,30);
add(panNumberTextField);

// Occupation
JLabel occupation = new JLabel("Occupation");
occupation.setBounds(100,420,150,30);
occupation.setFont(new Font("Raleway",Font.BOLD,18));
add(occupation);

occupationTextField = new JComboBox<>(new String[]{
    "Salaried",
    "Self-Employed",
    "Business",
    "Student",
    "Retired",
    "Other"
});
occupationTextField.setBounds(300,420,300,30);
add(occupationTextField);

// Aadhar Number
JLabel aadhar = new JLabel("Aadhar Number");
aadhar.setBounds(100,470,170,30);
aadhar.setFont(new Font("Raleway",Font.BOLD,18));
add(aadhar);

aadharNumberTextField = new JTextField();
aadharNumberTextField.setBounds(300,470,300,30);
add(aadharNumberTextField);

// Senior Citizen
JLabel senior = new JLabel("Senior Citizen");
senior.setBounds(100,520,170,30);
senior.setFont(new Font("Raleway",Font.BOLD,18));
add(senior);

seniorYesRadio = new JRadioButton("Yes");
seniorYesRadio.setBounds(300,520,70,30);
seniorYesRadio.setBackground(Color.WHITE);
add(seniorYesRadio);

seniorNoRadio = new JRadioButton("No");
seniorNoRadio.setBounds(380,520,70,30);
seniorNoRadio.setBackground(Color.WHITE);
add(seniorNoRadio);

ButtonGroup bg1 = new ButtonGroup();
bg1.add(seniorYesRadio);
bg1.add(seniorNoRadio);

// Existing Customer
JLabel existing = new JLabel("Existing Account");
existing.setBounds(100,570,170,30);
existing.setFont(new Font("Raleway",Font.BOLD,18));
add(existing);

existingYesRadio = new JRadioButton("Yes");
existingYesRadio.setBounds(300,570,70,30);
existingYesRadio.setBackground(Color.WHITE);
add(existingYesRadio);

existingNoRadio = new JRadioButton("No");
existingNoRadio.setBounds(380,570,70,30);
existingNoRadio.setBackground(Color.WHITE);
add(existingNoRadio);

ButtonGroup bg2 = new ButtonGroup();
bg2.add(existingYesRadio);
bg2.add(existingNoRadio);

// Next Button
nextButton = new JButton("Next");
nextButton.setBounds(620,650,100,35);
nextButton.setBackground(Color.BLACK);
nextButton.setForeground(Color.WHITE);
nextButton.addActionListener(this);
add(nextButton);

setSize(850,750);
setLocation(350,10);
setVisible(true);
}
// Minimal fallback implementation to resolve reference to signupthree


public void actionPerformed(ActionEvent ae){

    String religion = (String) religionTextField.getSelectedItem();
    String category = (String) categoryTextField.getSelectedItem();
    String income = (String) incomeTextField.getSelectedItem();
    String education = (String) educationTextField.getSelectedItem();
    String qualification = qualificationTextField.getText();
    String pan = panNumberTextField.getText();
    String occupation = (String) occupationTextField.getSelectedItem();
    String aadhar = aadharNumberTextField.getText();

    String senior = "";
    if(seniorYesRadio.isSelected()){
        senior = "Yes";
    }else{
        senior = "No";
    }

    String existing = "";
    if(existingYesRadio.isSelected()){
        existing = "Yes";
    }else{
        existing = "No";
    }

    try{

        Conn c = new Conn();

       String query = "INSERT INTO signuptwo (formno, religion, category, income, education, qualification, pan_number, occupation, aadhar_number, senior_citizen, existing_customer) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = c.c.prepareStatement(query);

        ps.setString(1, formno);
        ps.setString(2, religion);
        ps.setString(3, category);
        ps.setString(4, income);
        ps.setString(5, education);
        ps.setString(6, qualification);
        ps.setString(7, pan);
        ps.setString(8, occupation);
        ps.setString(9, aadhar);
        ps.setString(10, senior);
        ps.setString(11, existing);

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null,"Data Saved");

        setVisible(false);
      new SignupThreee(formno).setVisible(true);


    }catch(Exception e){
        e.printStackTrace();
        JOptionPane.showMessageDialog(null,e.getMessage());
    }
}
public static void main(String[] args){
    signuptwo frame = new signuptwo("");
    frame.setVisible(true);
    
}
}
