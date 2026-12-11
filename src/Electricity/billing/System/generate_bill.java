package Electricity.billing.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class generate_bill extends JFrame implements ActionListener {
    Choice searchMonthCho,searchYearCho;
    String meter;
    JButton Bill;

    JTextArea area;
    generate_bill(String meter){
        this.meter=meter;
        setSize(500, 650);
        setLocation(400, 10);
        setLayout(new BorderLayout());
        JPanel panel=new JPanel();

        JLabel heading = new JLabel("Generate Bill");

        JLabel meter_no=new JLabel(meter);
        searchMonthCho =new Choice();
        searchMonthCho.add("January");
        searchMonthCho.add("February");
        searchMonthCho.add("March");
        searchMonthCho.add("April");
        searchMonthCho.add("May");
        searchMonthCho.add("June");
        searchMonthCho.add("July");
        searchMonthCho.add("August");
        searchMonthCho.add("September");
        searchMonthCho.add("October");
        searchMonthCho.add("November");
        searchMonthCho.add("December");
        add(searchMonthCho);

        JLabel year=new JLabel("");
        searchYearCho =new Choice();
        searchYearCho.add("2020");
        searchYearCho.add("2021");
        searchYearCho.add("2022");
        searchYearCho.add("2023");
        searchYearCho.add("2024");
        searchYearCho.add("2025");
        searchYearCho.add("2026");
        searchYearCho.add("2027");
        searchYearCho.add("2028");
        searchYearCho.add("2029");
        searchYearCho.add("2030");
        searchYearCho.add("2031");
        searchYearCho.add("2032");
        searchYearCho.add("2033");
        searchYearCho.add("2034");
        searchYearCho.add("2035");
        searchYearCho.add("2036");
        add(searchYearCho);

        area=new JTextArea(15,15);
        area.setText("\n \n \t --------------- Click on the ---------------\n \t --------------- Generate Bill");
        area.setFont(new Font("Sanserif", Font.ITALIC, 15));
        JScrollPane pane=new JScrollPane(area);

        Bill = new JButton("Generate Bill");
        Bill.addActionListener(this);

        add(pane);

        panel.add(heading);
        panel.add(meter_no);
        panel.add(searchMonthCho);
        panel.add(searchYearCho);
        add(panel, "North");
        add(Bill,"South");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try{
            database c=new database();
            String smonth=searchMonthCho.getSelectedItem();
            String syear=searchYearCho.getSelectedItem();
            area.setText("Power Limited \n Electricity Bill For Month of "+smonth+" "+syear+" \n\n\n");
            ResultSet resultSet = c.statement.executeQuery("select * from new_customer where meter_no='" + meter + "'");


            if (resultSet.next()){
                area.append("\n    Customer Name        : "+resultSet.getString("name"));
                area.append("\n    Customer Meter Number: "+resultSet.getString("meter_no"));
                area.append("\n    Customer Address     : "+resultSet.getString("address"));
                area.append("\n    Customer City        : "+resultSet.getString("city"));
                area.append("\n    Customer State       : "+resultSet.getString("state"));
                area.append("\n    Customer Email       : "+resultSet.getString("email"));
                area.append("\n    Customer Phone Number       : "+resultSet.getString("phone_no"));

            }

            resultSet = c.statement.executeQuery("select * from meter_info where meter_number ='"+meter+"'");
            if (resultSet.next()){
                area.append("\n    Customer Meter Location        : "+resultSet.getString("meter_location"));
                area.append("\n    Customer Meter Type: "+resultSet.getString("meter_type"));
                area.append("\n    Customer Phase Code   : "+resultSet.getString("phase_code"));
                area.append("\n    Customer Bill Type        : "+resultSet.getString("bill_type"));
                area.append("\n    Customer Days      : "+resultSet.getString("Days"));


            }
            resultSet = c.statement.executeQuery("select * from tax");
            if (resultSet.next()){
                area.append("\n    Cost Per Unit        : "+resultSet.getString("cost_per_unit"));
                area.append("\n   Meter Rent: "+resultSet.getString("meter_rent"));
                area.append("\n   Service Charge   : "+resultSet.getString("service_charge"));
                area.append("\n   Service Tax        : "+resultSet.getString("service_tax"));
                area.append("\n   Swacch Bharat Acss     : "+resultSet.getString("swacch_bharat_acss"));
                area.append("\n   Fixed Tax     : "+resultSet.getString("fixed_tax"));

            }
            resultSet = c.statement.executeQuery("select * from bill where meter_no = '"+meter+"' and month = '"+searchMonthCho.getSelectedItem()+"'");
            if (resultSet.next()) {
                area.append("\n    Current Month       : " + resultSet.getString("month"));
                area.append("\n   Units Consumed: " + resultSet.getString("unit"));
                area.append("\n   Total Charges   : " + resultSet.getString("total_bill"));
                area.append("\n Total Payable: "+resultSet.getString("total_bill"));
            }
        } catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {
         new generate_bill("");
    }
}
