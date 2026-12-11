package Electricity.billing.System;

import java.sql.*;

public class database {
    Connection connection;
    Statement statement;
    database(){
        try {
            connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/bill_system","root","@1234riya");
            statement = connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
}
}
}