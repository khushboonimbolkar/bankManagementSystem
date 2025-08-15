package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.ResourceBundle;

public class Deposite extends JFrame implements ActionListener {
    JButton b1,b2;
    TextField textfield1;
    String pin;
    //create constructer
    Deposite(String pin) {
        this.pin=pin;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        JLabel l1=new JLabel("ENTER AMOUNT YOU WANT TO DEPOSITE");
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(460,180,400,35);
        l1.setForeground(Color.white);
        //label ko image ke upr show krna h
        l3.add(l1);

        textfield1=new TextField();
        textfield1.setBounds(460,230,320,25);
        textfield1.setBackground(new Color(65,125,128));
        textfield1.setForeground(Color.white);
        textfield1.setFont(new Font("System",Font.BOLD,16));
        l3.add(textfield1);

         b1=new JButton("Deposit : ");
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


        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setUndecorated(true);
        setVisible(true);


    }
    public static void main(String[] args) {


        //create object.
       new Deposite("pin");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = textfield1.getText();
            Date date = new Date();
            if (e.getSource()==b1){
                if(textfield1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter the amount you want to deposite : ");
                }else{
                    Connect c1=new Connect();
                    c1.statement.executeUpdate("INSERT INTO bank VALUES('" + pin + "','" + date + "','Deposite','" + amount + "')");
//                    c1.statement.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposite','"+amount+"')");
                   JOptionPane.showMessageDialog(null,"Rs. "+amount+" Deposited Successfully");
                   setVisible(false);
                   new main_Class(pin);
                }
            }else if(e.getSource()==b2){
                setVisible(false);
                new main_Class(pin);
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
