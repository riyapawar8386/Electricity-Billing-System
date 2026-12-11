package Electricity.billing.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.util.jar.JarFile;

public class calculate_bill extends JFrame implements ActionListener {
    Choice meternumCho,monthCho;
    JLabel nametext, addresstext;
    TextField unittext;
    JButton submit,cancle;

calculate_bill(){
    super("Calculate Bill");
    JPanel panel=new JPanel();
    panel.setLayout(null);
    panel.setBackground(new Color(214, 195, 247));
    add(panel);

    JLabel heading=new JLabel("Calculate Electricity Bill");
    heading.setBounds(70,10,300,20);
    heading.setFont(new Font("Tohana",Font.BOLD,20));
    panel.add(heading);

    JLabel meterNum=new JLabel("Metre Number");
    meterNum.setBounds(50,80,100,20);
    panel.add(meterNum);

    meternumCho=new Choice();
    try{
        database c=new database();
        ResultSet resultSet=c.statement.executeQuery("select * from new_customer");
        while (resultSet.next()){
            meternumCho.add(resultSet.getString("meter_no"));

        }
    } catch (Exception E) {
        E.printStackTrace();
    }
    meternumCho.setBounds(180, 80, 100, 20);
    panel.add(meternumCho);

    JLabel name=new JLabel("Name");
    name.setBounds(50,120,100,20);
    panel.add(name);

    nametext = new JLabel("");
    nametext.setBounds(180,120,150,20);
    panel.add(nametext);

    JLabel address=new JLabel("Address");
    address.setBounds(50,160,100,20);
    panel.add(address);

    addresstext=new JLabel("");
    addresstext.setBounds(180,160,50,20);
    panel.add(addresstext);


    meternumCho.addItemListener(new ItemListener() {
        @Override
        public void itemStateChanged(ItemEvent e) {
            try{
                database c=new database();
                ResultSet resultSet=c.statement.executeQuery("select * from new_customer where meter_no='"+meternumCho.getSelectedItem()+"'");
                while (resultSet.next()){
                    nametext.setText(resultSet.getString("name"));
                    addresstext.setText(resultSet.getString("address"));

                }
            } catch (Exception E) {
                E.printStackTrace();
            }
        }
    });


    JLabel unitconsumed = new JLabel("Unit Consumed");
    unitconsumed.setBounds(50, 200, 100, 20);
    panel.add(unitconsumed);

    unittext=new TextField();
    unittext.setBounds(180,200,150,20);
    panel.add(unittext);

    JLabel month=new JLabel("Month");
    month.setBounds(50, 240, 100, 20);
    panel.add(month);


    monthCho =new Choice();
    monthCho.add("January");
    monthCho.add("February");
    monthCho.add("March");
    monthCho.add("April");
   monthCho.add("May");
    monthCho.add("June");
    monthCho.add("July");
    monthCho.add("August");
    monthCho.add("September");
    monthCho.add("October");
    monthCho.add("November");
    monthCho.add("December");
    monthCho.setBounds(180,240,150,20);
    panel.add(monthCho);

    submit=new JButton("Submit");
    submit.setBounds(80,300,100,25);
    submit.setBackground(Color.BLACK);
    submit.setForeground(Color.WHITE);
    submit.addActionListener(this);
    panel.add(submit);

     cancle=new JButton("Cancel");
    cancle.setBounds(220,300,100,25);
    cancle.setBackground(Color.BLACK);
    cancle.setForeground(Color.WHITE);
    cancle.addActionListener(this);
    panel.add(cancle);


    setLayout(new BorderLayout());
    add(panel,"Center");
    ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/calculatorbill.png"));
    Image image=imageIcon.getImage().getScaledInstance(250,200,Image.SCALE_DEFAULT);
    ImageIcon imageIcon1=new ImageIcon(image);
    JLabel imagelabel=new JLabel(imageIcon1);
    add(imagelabel,"East");


    setSize(650,400);
    setLocation(300,150);
    setVisible(true);

}

    @Override
    public void actionPerformed(ActionEvent e) {
if(e.getSource()==submit){
String smeterno=meternumCho.getSelectedItem();
String sunit=unittext.getText();
String smonth=monthCho.getSelectedItem();

int totalbill=0;
int units=Integer.parseInt(sunit);
String query_tax="select * from tax";
try{
    database c= new database();
    ResultSet resultSet=c.statement.executeQuery(query_tax);
    while(resultSet.next()){
        totalbill += units * Integer.parseInt(resultSet.getString("cost_per_unit"));
        totalbill += Integer.parseInt(resultSet.getString("meter_rent"));
        totalbill += Integer.parseInt(resultSet.getString("service_charge"));
        totalbill += Integer.parseInt(resultSet.getString("swacch_bharat"));
        totalbill += Integer.parseInt(resultSet.getString("fixed_tax"));


    }
} catch (Exception E) {
    E.printStackTrace();
}
    String query_tatal_bill = "insert into bill values('" + smeterno + "','" + smonth + "','" + sunit + "','" + totalbill + "','Not Paid')";


try{
    database c= new database();
    c.statement.executeUpdate(query_tatal_bill);

    JOptionPane.showMessageDialog(null, "Customer Bill Updated Successfully");
    setVisible(false);
} catch (Exception E) {
    E.printStackTrace();
}

}else {
    setVisible(false);
}
    }
    public static void main(String[] args) {
      new  calculate_bill();
    }
}
