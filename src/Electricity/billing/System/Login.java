package Electricity.billing.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField userText , passwordText;
    Choice loginChoice;
    JButton loginButton , CancelButton , SignupButton;

    Login(){
        super("Login"); //use for heading name it will be the first statement.

        getContentPane().setBackground(Color.black);

        JLabel username = new JLabel("UserName");
        username.setBounds(300,60,100,20);
        username.setForeground(Color.WHITE);
        add(username);

         userText = new JTextField();
        userText.setBounds(400,60,150,20);
        add(userText);

        JLabel password = new JLabel("Password");
        password.setBounds(300, 100, 100, 20);
        password.setForeground(Color.WHITE);
        add(password);

         passwordText = new JTextField();
        passwordText.setBounds(400,100,150,20);
        add(passwordText);

        JLabel loggin = new JLabel("Loggin In As");
        loggin.setBounds(300, 140, 100, 20);
        loggin.setForeground(Color.WHITE);
        add(loggin);

        loginChoice =new Choice();
        loginChoice.add("Admin");
        loginChoice.add("Customer");
        loginChoice.setBounds(400, 140, 150, 20);
        add(loginChoice);

        loginButton =new JButton("Login");
        loginButton.setBounds(330,180,100,20);
        loginButton.addActionListener(this);
        add(loginButton);

        CancelButton =new JButton("Cancel");
        CancelButton.setBounds(460, 180, 100, 20);
        CancelButton.addActionListener(this);
        add(CancelButton);

        SignupButton =new JButton("SignUp");
        SignupButton.setBounds(400, 215, 100, 20);
        SignupButton.addActionListener(this);
        add(SignupButton);

        ImageIcon profileOne = new ImageIcon(ClassLoader.getSystemResource("icon/profile.png"));
        Image profileTwo = profileOne.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon fprofileOne = new ImageIcon(profileTwo);
        JLabel profileLabel = new JLabel(fprofileOne);
        profileLabel.setBounds(5,5,250,250);
        add(profileLabel);

        setSize(640, 300);
        setLocation(300,200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==loginButton){
        String susername=userText.getText();
        String spassword=passwordText.getText();
        String suser=loginChoice.getSelectedItem();

        try{
            database c =new database();
            String query = "select * from signup where username = '" + susername + "' and password = '" + spassword + "' and usertype = '" + suser + "'";
            ResultSet resultSet =c.statement.executeQuery(query);

            if(resultSet.next()){
                String meter=resultSet.getString("meter_no");
                setVisible(false);
                new main_class(suser,meter);
            }else {
                JOptionPane.showMessageDialog(null,"Invalid Login");
            }
        } catch (Exception ex) {

        }

        } else if (e.getSource()==CancelButton) {
            setVisible(false);
        } else if (e.getSource()==SignupButton) {
            setVisible(false);
            new Signup();
        }
    }

    public static void main(String[] args) {

        new Login();
    }
}
