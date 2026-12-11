package Electricity.billing.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class view_information extends JFrame implements ActionListener{
    String view;
    JButton cancle;
    view_information(String view){
        this.view=view;
        setBounds(210,10,850,650);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("View Customer Information");
        heading.setBounds(250,0,500,40);
        heading.setFont(new Font("serif", Font.BOLD, 20));
        add(heading);

        JLabel namelabel = new JLabel("Name");
        namelabel.setBounds(70,80,100,20);
        add(namelabel);

        JLabel namelabeltext = new JLabel("");
        namelabeltext.setBounds(200,80,100,20);
        add(namelabeltext);


        JLabel meterno = new JLabel("Meter Number");
        meterno.setBounds(70,140,100,20);
        add(meterno);

        JLabel metertext = new JLabel("");
        metertext.setBounds(200,140,100,20);
        add(metertext);

        JLabel address = new JLabel("Address");
        address.setBounds(70,200,100,20);
        add(address);

        JLabel addresstext = new JLabel("");
        addresstext.setBounds(200,200,100,20);
        add(addresstext);

        JLabel city = new JLabel("City");
        city.setBounds(70,260,100,20);
        add(city);

        JLabel citytext = new JLabel("");
        citytext.setBounds(200,260,100,20);
        add(citytext);


        JLabel state = new JLabel("State");
        state.setBounds(500,80,100,20);
        add(state);

        JLabel statetext = new JLabel("");
        statetext.setBounds(600,80,150,20);
        add(statetext);

        JLabel email = new JLabel("Email");
        email.setBounds(500,140,100,20);
        add(email);

        JLabel emailtext = new JLabel("");
        emailtext.setBounds(600,140,150,20);
        add(emailtext);

        JLabel phone = new JLabel("Phone");
        phone.setBounds(500,200,100,20);
        add(phone);

        JLabel phonetext = new JLabel("");
        phonetext.setBounds(600,200,150,20);
        add(phonetext);

        try{
            database c= new database();
            ResultSet resultSet=c.statement.executeQuery("select * from new_customer where meter_no ='"+view+"'");
            if (resultSet.next()){
                namelabeltext.setText(resultSet.getString("name"));
                metertext.setText(resultSet.getString("meter_no"));
                 addresstext.setText(resultSet.getString("address"));
                 citytext.setText(resultSet.getString("city"));
                 statetext.setText(resultSet.getString("state"));
                 emailtext.setText(resultSet.getString("email"));
                 phonetext.setText(resultSet.getString("phone_no"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        cancle=new JButton("Cancle");
        cancle.setBackground(new Color(24,118,242));
        cancle.setForeground(Color.WHITE);
        cancle.setBounds(220, 350, 120, 25);
        cancle.addActionListener(this);
        add(cancle);

        ImageIcon a1 = new ImageIcon(ClassLoader.getSystemResource("icon/viewInfo.png"));
        Image a2 = a1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(a2);
        JLabel img = new JLabel(i3);
        img.setBounds(100,320,600,300);
        add(img);





        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if (e.getSource()==cancle){
        setVisible(false);
    }
    }

    public static void main(String[] args) {
        new view_information("");
    }
}
