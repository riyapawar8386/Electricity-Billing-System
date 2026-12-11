package Electricity.billing.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.util.Random;
public class newCustomer extends JFrame implements ActionListener {
    JLabel heading, customername,metertext, meterNum , address,city, state,email,phone;
    TextField nameText, addresstext, cityText,stateText,emailText,phoneText;
    JButton next,cancle;
    newCustomer(){

        super("New Customer");
        setSize(700, 500);
        setLocation(300,100);

        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(252,186,3));
        add(panel);

        heading = new JLabel("New Customer");
        heading.setBounds(180,10,200,20);
        heading.setFont(new Font("Tahona",Font.BOLD,20));
        panel.add(heading);

        customername = new JLabel("Customer Name");
        customername.setBounds(50,80,100,20);
        panel.add(customername);

        nameText = new TextField();
        nameText.setBounds(180, 80, 150, 20);
        panel.add(nameText);

        meterNum = new JLabel("Meter Number");
        meterNum.setBounds(50,120,100,20);
        panel.add(meterNum);

        metertext=new JLabel("");
        metertext.setBounds(180,120,150,20);
        panel.add(metertext);

        Random ran= new Random();
        long number =ran.nextLong()%1000000;
        metertext.setText(""+ Math.abs(number));

        address = new JLabel("Address");
        address.setBounds(50,160,100,20);
        panel.add(address);

        addresstext=new TextField();
        addresstext.setBounds(180,160,150,20);
        panel.add(addresstext);

        city = new JLabel("City");
        city.setBounds(50,200,100,20);
        panel.add(city);

        cityText=new TextField();
        cityText.setBounds(180,200,150,20);
        panel.add(cityText);

        state = new JLabel("State");
        state.setBounds(50,240,100,20);
        panel.add(state);

        stateText=new TextField();
        stateText.setBounds(180,240,150,20);
        panel.add(stateText);

        email = new JLabel("Email");
        email.setBounds(50,280,100,20);
        panel.add(email);

        emailText=new TextField();
        emailText.setBounds(180,280,150,20);
        panel.add(emailText);

        phone = new JLabel("Phone");
        phone.setBounds(50,320,100,20);
        panel.add(phone);

        phoneText=new TextField();
        phoneText.setBounds(180,320,150,20);
        panel.add(phoneText);


        next=new JButton("Next");
        next.setBounds(120,390,100,25);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.addActionListener(this);
        panel.add(next);

        cancle=new JButton("Cancle");
        cancle.setBounds(230,390,100,25);
        cancle.setBackground(Color.BLACK);
        cancle.setForeground(Color.white);
        cancle.addActionListener(this);
        panel.add(cancle);

        setLayout(new BorderLayout());
        add(panel,"Center");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/boy.png"));
        Image i2=i1.getImage().getScaledInstance(230,200,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel imglabel=new JLabel(i3);
        add(imglabel,"West");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==next){
            String sname = nameText.getText();
            String smeter= metertext.getText();
            String saddress=addresstext.getText();
            String scity=cityText.getText();
            String sstate = stateText.getText();
            String eemail=emailText.getText();
            String sphone=phoneText.getText();



            String query_customer ="insert into new_customer values('"+sname+"','"+smeter+"','"+saddress+"','"+scity+"','"+sstate+"','"+eemail+"','"+sphone+"')";
            String query_signup = "insert into signup values('" + smeter + "','','" + sname + "','','')";

            try{
                database c=new database();
                c.statement.executeUpdate(query_customer);
                c.statement.executeUpdate(query_signup);

                JOptionPane.showMessageDialog(null, "Customer details added successfully");
                setVisible(false);
                new meterInfo(smeter);
            } catch (Exception E) {
               E.printStackTrace();
            }
            
        }else{
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new newCustomer();
    }
}
