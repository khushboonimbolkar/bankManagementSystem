package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class SignUp3 extends JFrame implements ActionListener {
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6;
    JButton submit,cancel;
    String formno;
    SignUp3( String formno){
      this.formno=formno;
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image);

        JLabel l1=new JLabel("Page 3 : ");
        l1.setFont(new Font("Times New Roman",Font.BOLD,20));
        l1.setBounds(280,40,400,40);
        add(l1);

        JLabel l2=new JLabel("Account Details : ");
        l2.setFont(new Font("Railway",Font.BOLD,22));
        l2.setBounds(280,70,400,40);
        add(l2);

        JLabel l3=new JLabel("Password : ");
        l3.setFont(new Font("Railway",Font.BOLD,22));
        l3.setBounds(100,140,200,30);
        add(l3);

      r1=new JRadioButton("Saving Account : ");
      r1.setFont(new Font("Times New Roman",Font.BOLD,20));
      r1.setBounds(100,180,200,30);
      r1.setBackground(new Color(215,252,252));
      add(r1);

      r2=new JRadioButton("Fix Deposite Account : ");
      r2.setFont(new Font("Times New Roman",Font.BOLD,20));
      r2.setBounds(350,180,500,30);
      r2.setBackground(new Color(215,252,252));
      add(r2);

      r3=new JRadioButton("Current Account : ");
      r3.setFont(new Font("Times New Roman",Font.BOLD,20));
      r3.setBounds(100,220,250,30);
      r3.setBackground(new Color(215,252,252));
      add(r3);


      r4=new JRadioButton("Recurring Deposite Account :");
      r4.setFont(new Font("Times New Roman",Font.BOLD,20));
      r4.setBounds(350,220,1000,30);
      r4.setBackground(new Color(215,252,252));
      add(r4);

      ButtonGroup buttonGroup=new ButtonGroup();
      buttonGroup.add(r4);
      buttonGroup.add(r3);
      buttonGroup.add(r2);
      buttonGroup.add(r1);

      JLabel l4=new JLabel("Card Number : ");
      l4.setFont(new Font("Railway",Font.BOLD,18 ));
      l4.setBounds(100,300,200,30);
      add((l4));

      JLabel l5=new JLabel("(Your 16 digit card Number )");
      l5.setFont(new Font("Railway",Font.BOLD,12));
      l5.setBounds(100,330,200,20);
      add(l5);

      JLabel l6=new JLabel("XXXX-XXXX-XXXX-4841");
      l6.setFont(new Font("Railway",Font.BOLD,18));
      l6.setBounds(330,300,250,30);
      add(l6);

      JLabel l7=new JLabel("(It would appear on ATM Card Book and Statement : )");
      l7.setFont(new Font("Railway",Font.BOLD,12));
      l7.setBounds(330,330,500,20);
      add(l7);

      JLabel l8=new JLabel("PIN : ");
      l8.setFont(new Font("Railway",Font.BOLD,20));
      l8.setBounds(100,370,200,30);
      add(l8);

      JLabel l9=new JLabel("XXXX");
      l9.setFont(new Font("Railway",Font.BOLD,20));
      l9.setBounds(330,370,250,30);
      add(l9);

      JLabel l10=new JLabel("(4-digite Password )");
      l10.setFont(new Font("Railway",Font.BOLD,18));
      l10.setBounds(100,400,200,30);
      add(l10);

      JLabel l11=new JLabel("Service Required : ");
      l11.setFont(new Font("Railway",Font.BOLD,18));
      l11.setBounds(100,450,250,30);
      add(l11);

      c1=new JCheckBox("ATM Card ");
      c1.setBackground(new Color(215,252,252));
      c1.setFont(new Font("Railway",Font.BOLD,18));
      c1.setBounds(100,500,200,30);
      add(c1);

      c2=new JCheckBox("Internet Banking");
      c2.setBackground(new Color(215,252,252));
      c2.setFont(new Font("Railway",Font.BOLD,18));
      c2.setBounds(350,500,200,30);
      add(c2);

      c3=new JCheckBox("Mobile Banking : ");
      c3.setBackground(new Color(215,252,252));
      c3.setFont(new Font("Railway",Font.BOLD,18));
      c3.setBounds(100,550,200,30);
      add(c3);

      c4=new JCheckBox("Email ALerts : ");
      c4.setBackground(new Color(215,252,252));
      c4.setFont(new Font("Railway",Font.BOLD,18));
      c4.setBounds(350,550,200,30);
      add(c4);

      c5=new JCheckBox("Cheque Book");
      c5.setBackground(new Color(215,252,252));
      c5.setFont(new Font("Railway",Font.BOLD,16));
      c5.setBounds(100,600,200,30);
      add(c5);

      c6=new JCheckBox("E-Statement : ");
      c6.setBackground(new Color(215,252,252));
      c6.setFont(new Font("Railway",Font.BOLD,16));
      c6.setBounds(350,600,200,30);
      add(c6);

      JCheckBox c7=new JCheckBox("I here by decleares that the above etered details correct to the best of my knowledge. "+true);
      c7.setBackground(new Color(215,252,252));
      c7.setFont(new Font("Railway",Font.BOLD,18));
      c7.setBounds(100,650,600,30);
      c7.setSelected(true);
      add(c7);


      JLabel l12=new JLabel("Form No : ");
      l12.setFont(new Font("Railway",Font.BOLD,14));
      l12.setBounds(700,10,70,30);
      add(l12);

      JLabel l13=new JLabel(formno);
      l13.setFont(new Font("Railway",Font.BOLD,14));
      l13.setBounds(760,10,60,30);
      add(l13);


        submit=new JButton("Submit");
        submit.setBackground(Color.black);
        submit.setFont(new Font("Railway",Font.BOLD,14));
        submit.setBounds(250,720,100,30);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel=new JButton("Cancel");
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.WHITE);
        cancel.setFont(new Font("Railway",Font.BOLD,14));
        cancel.setBounds(420,720,100,30);
        cancel.addActionListener(this);
        add(cancel);


        setSize(850,800);
        getContentPane().setBackground(new Color(215,252,252));
        setLayout(null);
        setUndecorated(true);
       // setLocation(400,20);
        setVisible(true);
        
    }



    public static void main(String args[]){
        new SignUp3("");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource() == cancel) {
        setVisible(false);
        return;
      }
      if (e.getSource() == submit) {
        String aType = null;
        if (r1.isSelected()) {
          aType = "Saving Account";
        } else if (r2.isSelected()) {
          aType = "Fixed Deposite Account";
        } else if (r3.isSelected()) {
          aType = "current Account";
        } else if (r4.isSelected()) {
          aType = "Recurring Deposite Account";
        }

        //This line generage the account number.
        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 1409963000000000L;
        String cardno = " " + Math.abs(first7);
        long first3 = (ran.nextLong() % 9000L) + 1000L;
        String pin = "" + Math.abs(first3);
        String fac = "";
        if (c1.isSelected()) {
          fac += "ATM Card";
        } else if (c2.isSelected()) {
          fac += "InternetBanking";
        } else if (c3.isSelected()) {
          fac += "Mobile Banking";
        } else if (c4.isSelected()) {
          fac += "Email Alerts";
        } else if (c5.isSelected()) {
          fac += "Cheque Book";
        } else if (c6.isSelected()) {
          fac += "E-Statement";
        }
        try {
            if (aType == null || aType.trim().isEmpty()) {
              JOptionPane.showMessageDialog(null, "Please select an account Type. ");
              return;
            }
            Connect c1 = new Connect();
            String q1 = "insert into signupthree values('" + formno + "','" + aType + "','" + cardno + "','" + pin + "','" + fac + "')";
            String q2 = "insert into login values('" + formno + "','" + cardno + "','" + pin + "')";
            c1.statement.executeUpdate(q1);
            c1.statement.executeUpdate(q2);
            JOptionPane.showMessageDialog(null, "Card Number : " + cardno + "\n" + pin);
            setVisible(false);
            new Deposite(pin);
        } catch (Exception ex) {
          ex.printStackTrace();
        }
      }
    }

}
