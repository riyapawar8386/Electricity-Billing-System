package Electricity.billing.System;

import com.mysql.cj.xdevapi.DeleteStatement;

import javax.print.attribute.standard.JobKOctets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class meterInfo extends JFrame implements ActionListener {
    Choice meterLocCho, meterTypecho,phasecodeCho,billtypeCho;
    JLabel meterNumbertext ;
JButton submit;

String meternumber;
    meterInfo(String meternumber){
        super("Meter Info");
        this.meternumber=meternumber;


        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(252, 186, 3));
        add(panel);

        JLabel heading=new JLabel("Meter Information");
        heading.setBounds(180,10,200,20);
        heading.setFont(new Font("Tahona",Font.BOLD,20));
        panel.add(heading);

        JLabel meterNumber=new JLabel("Meter Number");
        meterNumber.setBounds(50, 80, 100, 20);
        panel.add(meterNumber);

         meterNumbertext=new JLabel(meternumber);
        meterNumbertext.setBounds(180, 80, 150, 20);
        panel.add(meterNumbertext);

        JLabel meterLoc=new JLabel("Meter Location");
        meterLoc.setBounds(50, 120, 100, 20);
        panel.add(meterLoc);


        meterLocCho =new Choice();
        meterLocCho.add("Outside");
        meterLocCho.add("Inside");
        meterLocCho.setBounds(180, 120, 150, 20);
        panel.add(meterLocCho);

        JLabel meterLType=new JLabel("Meter Type");
        meterLType.setBounds(50, 160, 100, 20);
        panel.add(meterLType);

        meterTypecho =new Choice();
        meterTypecho.add("Electric Meter");
        meterTypecho.add("Solar Meter");
        meterTypecho.add("Smart Meter");
        meterTypecho.setBounds(180, 160, 150, 20);
        panel.add(meterTypecho);

        JLabel phaseCode=new JLabel("Phase Code");
        phaseCode.setBounds(50, 200, 100, 20);
        panel.add(phaseCode);

        phasecodeCho =new Choice();
        phasecodeCho.add("011");
        phasecodeCho.add("022");
        phasecodeCho.add("033");
        phasecodeCho.add("044");
        phasecodeCho.add("055");
        phasecodeCho.add("066");
        phasecodeCho.add("077");
        phasecodeCho.add("088");
        phasecodeCho.add("099");
        phasecodeCho.setBounds(180, 200, 150, 20);
        panel.add(phasecodeCho);

        JLabel billtype=new JLabel("Bill Type");
        billtype.setBounds(50, 240, 100, 20);
        panel.add(billtype);

        billtypeCho =new Choice();
        billtypeCho.add("Normal");
        billtypeCho.add("Industrial");
        billtypeCho.setBounds(180, 240, 150, 20);
        panel.add(billtypeCho);

        JLabel day=new JLabel("30 Days Billing Time...");
        day.setBounds(50, 280, 100, 20);
        panel.add(day);

        JLabel note=new JLabel("Note:-");
        note.setBounds(50, 320, 100, 20);
        panel.add(note);

        JLabel note1=new JLabel("By default bill is calculated for 30 days only");
        note1.setBounds(50, 340, 300, 20);
        panel.add(note1);

        submit=new JButton("Submit");
        submit.setBounds(220, 390, 100, 25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        panel.add(submit);

        setLayout(new BorderLayout());
        add(panel,"Center");

        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icon/details.png"));
        Image i2=i1.getImage().getScaledInstance(230,200,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel imglabel=new JLabel(i3);
        add(imglabel,"East");


        setSize(700, 500);
        setLocation(300,100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==submit){
            String smeterNum=meternumber;
            String smeterLoc=meterLocCho.getSelectedItem();
            String smeterType=meterTypecho.getSelectedItem();
            String sphaseCode=phasecodeCho.getSelectedItem();
            String sbillType=billtypeCho.getSelectedItem();
            String sdays="30";


            String query_meterinfo = "insert into meter_info values('" + smeterNum + "','" + smeterLoc + "','" + smeterType + "','" + sphaseCode + "','" + sbillType + "','" + sdays + "')";
            try{
                database c=new database();
                c.statement.executeUpdate(query_meterinfo);

                JOptionPane.showMessageDialog(null, "Meter Information Submitted Successfully");
                setVisible(false);
            } catch (Exception E) {
                E.printStackTrace();
        }
            }else{
                setVisible(false);
            }
    }

    public static void main(String[] args)
    {
        new meterInfo("");
    }
}
