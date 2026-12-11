package Electricity.billing.System;
import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {


    Splash(){
        ImageIcon imageIcon;
        imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Splash.png"));
        Image imageOne = imageIcon.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon imageIcon2 = new ImageIcon(imageOne);
        JLabel imageLabel = new JLabel(imageIcon2);
        add(imageLabel);


//        frame
        setSize(600, 400); //use for set the h and w of frame
        setLocation(330,150); //the location of frame
        setVisible(true); //used for visualize the frame

        try{
            Thread.sleep(3000);
            setVisible(false);

            new Login();
        }catch(Exception e){
            e.printStackTrace();

        }

    }
    public static void main(String[] args) {
        new Splash();
    }
}
