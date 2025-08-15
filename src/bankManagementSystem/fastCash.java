package bankManagementSystem;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;


public class fastCash extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;
    //create constructer
    fastCash(String pin){

        this.pin=pin;
        //attach Image
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel l1=new JLabel(i3);
        l1.setBounds(0,0,1550,830);
        add(l1);


        JLabel label=new JLabel("SELECT WITHDRAWL AMOUNT : ");
        label.setBounds(440,180,700,35);
        label.setForeground(Color.white);
        label.setFont(new Font("System",Font.BOLD,23));
        l1.add(label);


        b1=new JButton("Rs. 100");
        b1.setForeground(Color.white);
        b1.setBackground(new Color(65,125,128));
        b1.setBounds(410,274,150,35);
        b1.addActionListener(this);
        l1.add(b1);


        b2=new JButton("Rs. 500");
        b2.setBounds(700,274,150,35);
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.addActionListener(this);
        l1.add(b2);


        b3=new JButton("Rs. 1000");
        b3.setForeground(Color.white);
        b3.setBackground(new Color(65,125,128));
        b3.setBounds(410,318,150,35);
        b3.addActionListener(this);
        l1.add(b3);


        b4=new JButton("Rs. 2000");
        b4.setForeground(Color.white);
        b4.setBackground(new Color(65,125,128));
        b4.setBounds(700,318,150,35);
        b4.addActionListener(this);
        l1.add(b4);


        b5=new JButton("Rs. 5000");
        b5.setForeground(Color.white);
        b5.setBackground(new Color(65,125,128));
        b5.setBounds(410,362,150,35);
        b5.addActionListener(this);
        l1.add(b5);


        b6=new JButton("Rs. 10000");
        b6.setForeground(Color.white);
        b6.setBackground(new Color(65,125,128));
        b6.setBounds(700,362,150,35);
        b6.addActionListener(this);
        l1.add(b6);

        b7=new JButton("EXIT");
        b7.setForeground(Color.white);
        b7.setBackground(new Color(65,125,128));
        b7.setBounds(700,406,150,35);
        b7.addActionListener(this);
        l1.add(b7);

        setUndecorated(true);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        //setUndecorated(true);
        setVisible(true);
    }
    public static void main(String[] args) {
     new fastCash("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b7){
            setVisible(false);
            new main_Class(pin);
        }else{
            //Rs._ ko remove krna using subString
            String amount=((JButton)e.getSource()).getText().substring(4);
           //create conncetion
            Connect c1=new Connect();
            Date date=new Date();
            try{
                ResultSet rs=c1.statement.executeQuery("SELECT * FROM bank WHERE pin = '"+pin+"'");
               int balance=0;
               while(rs.next()){
                   if(rs.getString("type").equals("Deposite")){
                       balance+=Integer.parseInt(rs.getString("amount"));

                   }else{
                       balance-=Integer.parseInt(rs.getString("amount"));
                   }
               }
               String num="17";
               if(e.getSource()!=b7 && balance<Integer.parseInt(amount)){
                   JOptionPane.showMessageDialog(null,"Insufficent Balance ");
                   return;
               }
               c1.statement.executeUpdate("INSERT INTO bank VALUES ('"+pin+"','"+date+"','withdrawl','"+amount+"')");
               JOptionPane.showMessageDialog(null,"RS . "+amount+" Debited Successfully");
            } catch (SQLException ex) {
               ex.printStackTrace();
            }
            setVisible(false);
            new main_Class(pin);


        }

    }
}
