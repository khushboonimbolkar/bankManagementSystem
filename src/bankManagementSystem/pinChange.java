package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class pinChange extends JFrame implements ActionListener {
JButton b1,b2;
JPasswordField p1,p2;
String pin;
    //create constructer.
    pinChange(String pin){
        this.pin=pin;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label1=new JLabel(i3);
        label1.setBounds(0,0,1550,830);
        add(label1);


        JLabel l1=new JLabel("CHANGE YOUR PIN : ");
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(430,180,400,35);
        l1.setForeground(Color.white);
        //label ko image ke upr show krna h
        label1.add(l1);


        JLabel l2=new JLabel("NEW PIN : ");
        l2.setFont(new Font("System",Font.BOLD,16));
        l2.setBounds(430,220,150,35);
        l2.setForeground(Color.white);
        //label ko image ke upr show krna h
        label1.add(l2);


        p1=new JPasswordField();
        p1.setBounds(620,220,180,25);
        p1.setBackground(new Color(65,125,128));
        p1.setForeground(Color.white);
        p1.setFont(new Font("System",Font.BOLD,22));
        label1.add(p1);


        JLabel l3=new JLabel("RE-ENTER NEW PIN : ");
        l3.setFont(new Font("System",Font.BOLD,16));
        l3.setBounds(430,250,400,35);
        l3.setForeground(Color.white);
        //label ko image ke upr show krna h
        label1.add(l3);

        p2=new JPasswordField();
        p2.setBounds(620,250,180,25);
        p2.setBackground(new Color(65,125,128));
        p2.setForeground(Color.white);
        p2.setFont(new Font("System",Font.BOLD,22));
        label1.add(p2);

        b1=new JButton("Change : ");
        b1.setBackground(new Color(65,125,128));
        b1.setBounds(700,362,150,35);
        b1.setForeground(Color.white);
        b1.setFont(new Font("System",Font.BOLD,16));
        b1.addActionListener(this);
        label1.add(b1);

        b2=new JButton("Back : ");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.setBounds(700,410,150,35);
        b2.setFont(new Font("System",Font.BOLD,16));
        b2.addActionListener(this);
        label1.add(b2);


        setUndecorated(true);
        setSize(1550,1080);
        setLayout(null);
        setLocation(0,0);
        setVisible(true);
    }
    public static void main(String[] args) {
        //create object.
        new pinChange("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            //pin1 & pin2 ko get and store in String.
            String pin1=p1.getText();
            String pin2=p2.getText();

            if(e.getSource()==b1){
                //pin1 or pin2 textfield not null.
                if(p1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Enter new Pin : ");
                    return;
                }
                if(p2.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Re-Enter new Pin : ");
                    return;
                }
                if(!pin1.equals(pin2)){
                    JOptionPane.showMessageDialog(null,"Enter PIN does not match : ");
                    return;
                }
                    //create connection
                    Connect c1=new Connect();
                //Three tables bank login and signupthree me pin ko change krna h.
                    String q1="UPDATE bank SET pin =  '"+pin1+"'WHERE pin ='"+pin+"'";
                    //Query q1 update in table bank.
                    String q2="UPDATE login SET pin =  '"+pin1+"'WHERE pin ='"+pin+"'";
                    //Query q2 update in table login
                    String q3="UPDATE signupthree SET pin =  '"+pin1+"'WHERE pin ='"+pin+"'";
                    //Query q3 update in table signupThree
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    c1.statement.executeUpdate(q3);
                    JOptionPane.showMessageDialog(null,"Pin Changed Successfully");
                    setVisible(false);
                    //yaha se new Pin hamari return hogi.
                    new main_Class(pin);
            }else if(e.getSource()==b2){
                setVisible(false);
                new main_Class(pin);

            }
        }catch (Exception ex){
        ex.printStackTrace();
        }
    }

}
