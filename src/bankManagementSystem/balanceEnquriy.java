package bankManagementSystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class balanceEnquriy extends JFrame implements ActionListener {
    JLabel l2;
    JButton b1;
    String pin;
    //create constructer
    balanceEnquriy(String pin){
        this.pin=pin;
        int balance=0;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\atm2.png"));
        Image i2=i1.getImage().getScaledInstance(1550,830, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel l3=new JLabel(i3);
        l3.setBounds(0,0,1550,830);
        add(l3);

        //label for balance
        l2=new JLabel("Balance");
        l2.setBounds(430,180,400,35);
        l2.setForeground(Color.white);
        l2.setFont(new Font("System",Font.BOLD,16));
        l3.add(l2);



        b1=new JButton("BACK");
        b1.setBounds(700,406,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        l3.add(b1);


        try{
            Connect c1=new Connect();
            ResultSet resultSet=c1.statement.executeQuery("SELECT * FROM bank WHERE pin = '"+pin+"'");
            while(resultSet.next()){
                if(resultSet.getString("type").equals("Deposite")){
                    balance+=Integer.parseInt(resultSet.getString("amount"));
                }else{
                    balance-=Integer.parseInt(resultSet.getString("amount"));
                }
            }
            System.out.println("Calculated Balnce Rs. "+balance);
        }catch(Exception e){
            e.printStackTrace();
        }

        l2.setText("Your current balance is Rs."+balance);

        setUndecorated(true);
        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        //setUndecorated(true);
        setVisible(true);
    }
    public static void main(String[] args) {
    new balanceEnquriy("pin");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_Class(pin);

    }
}
