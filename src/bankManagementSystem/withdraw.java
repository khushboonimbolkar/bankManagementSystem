package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;


public class withdraw extends JFrame implements ActionListener {
    JButton b1,b2;
    TextField textfield1;
    String pin;
    withdraw(String pin){
        this.pin=pin;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel l1=new JLabel("MAXIMUM WITHDRAWAL IS Rs .10,000");
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(460,180,400,35);
        l1.setForeground(Color.white);
        //label ko image ke upr show krna h
        l3.add(l1);

        JLabel l2=new JLabel("PLEASE ENTER YOUR AMOUNT");
        l2.setFont(new Font("System",Font.BOLD,16));
        l2.setBounds(460,220,400,35);
        l2.setForeground(Color.white);
        //label ko image ke upr show krna h
        l3.add(l2);

        textfield1=new TextField();
        textfield1.setBounds(460,260,320,25);
        textfield1.setBackground(new Color(65,125,128));
        textfield1.setForeground(Color.white);
        textfield1.setFont(new Font("System",Font.BOLD,16));
        l3.add(textfield1);

        b1=new JButton("WITHDRAW : ");
        b1.setBackground(new Color(65,125,128));
        b1.setBounds(700,362,150,35);
        b1.setForeground(Color.white);
        b1.setFont(new Font("System",Font.BOLD,16));
        b1.addActionListener(this);
        l3.add(b1);

        b2=new JButton("Back : ");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.setBounds(700,410,150,35);
        b2.setFont(new Font("System",Font.BOLD,16));
        b2.addActionListener(this);
        l3.add(b2);

        setUndecorated(true);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        //setUndecorated(true);
        setVisible(true);
    }

    public static void main(String[] args) {
        new withdraw("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1) {
            try {
                //real deposite amount ko nikalenge.
                String amount = textfield1.getText();
                Date date = new Date();
                if (textfield1.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount You want to withdraw");
                } else {
                    Connect c1 = new Connect();
                    ResultSet resultSet = c1.statement.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposite")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }
                    //balance kam hua or withdraw jyda krna cahh rha h notification insuficient balance.
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficent Balance : " + balance);
                    }
                   else if(balance>=Integer.parseInt(amount)){
                        c1.statement.executeUpdate("INSERT INTO bank VALUES('" + pin + "','" + date + "','Withdrawl','" + amount + "') ");
                        JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");
                        setVisible(false);
                        new main_Class(pin);
                    }
                }
            } catch (Exception E) {
                E.printStackTrace();

            }
        } else if (e.getSource()==b2){
            setVisible(false);
            new main_Class(pin);
        }


    }
}
