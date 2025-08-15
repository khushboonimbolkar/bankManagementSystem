package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class miniStatement extends JFrame implements ActionListener {
    JButton button;
String pin;
    //create constructer
    miniStatement(String pin){
        this.pin=pin;
        int balance=0;
        JLabel l1=new JLabel();
        l1.setBounds(20,140,400,400);
        add(l1);

        JLabel l2=new JLabel("Teach Coder Bank : ");
        l2.setBounds(130,20,200,20);
        l2.setFont(new Font("System",Font.BOLD,15));
        add(l2);

        JLabel l3=new JLabel();
        l3.setBounds(20,80,300,20);
        add(l3);

        JLabel l4=new JLabel();
        l4.setBounds(20,400,300,20);
        add(l4);



        try{
            Connect c1=new Connect();
            ResultSet resultSet=c1.statement.executeQuery("SELECT * FROM login WHERE pin = '"+pin+"'");
            while(resultSet.next()){
                StringBuilder statementHtml = new StringBuilder("<html><style>table{font-family:monospace;} td{padding: 5px;}</style>");
                statementHtml.append("<table>");

                while(resultSet.next()){
                    String date = resultSet.getString("date");
                    String type = resultSet.getString("type");
                    String amount = resultSet.getString("amount");

                    statementHtml.append("<tr>")
                            .append("<td>").append(date).append("</td>")
                            .append("<td>").append(type).append("</td>")
                            .append("<td>").append("₹").append(amount).append("</td>")
                            .append("</tr>");

                    if(type.equals("Deposite")){
                        balance += Integer.parseInt(amount);
                    } else {
                        balance -= Integer.parseInt(amount);
                    }
                }

                statementHtml.append("</table></html>");
                l1.setText(statementHtml.toString());
                //l3.setText("cardno : " + resultSet.getString("cardno").substring(0, 4) + "XXXXXXXXXXXX" + resultSet.getString("cardno").substring(12));

            }

        }catch(Exception ex){
            ex.printStackTrace();

        }

        try {
            Connect c1 = new Connect();

            // Set card number
            ResultSet rsLogin = c1.statement.executeQuery("SELECT * FROM login WHERE pin = '"+pin+"'");
            while(rsLogin.next()) {
                l3.setText("Card No: " + rsLogin.getString("cardno").substring(0, 4) + "XXXXXXXXXXXX" + rsLogin.getString("cardno").substring(12));
            }

            // Prepare mini statement
            ResultSet rsBank = c1.statement.executeQuery("SELECT * FROM bank WHERE pin = '"+pin+"'");
            StringBuilder statementHtml = new StringBuilder("<html><style>table{font-family:monospace;} td{padding: 5px;}</style>");
            statementHtml.append("<table border='1'>");
            statementHtml.append("<tr><th>Date</th><th>Type</th><th>Amount</th></tr>");

            while(rsBank.next()) {
                String date = rsBank.getString("date");
                String type = rsBank.getString("type");
                String amount = rsBank.getString("amount");

                statementHtml.append("<tr>")
                        .append("<td>").append(date).append("</td>")
                        .append("<td>").append(type).append("</td>")
                        .append("<td>").append("₹").append(amount).append("</td>")
                        .append("</tr>");

                if(type.equals("Deposite")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }

            statementHtml.append("</table></html>");
            l1.setText(statementHtml.toString());
            l4.setText("Your Current balance is Rs. " + balance);

        } catch(Exception e) {
            e.printStackTrace();
        }


        //sabhi type of Amount.
//        try{
//            //int balance=0;
//            Connect c1=new Connect();
//            ResultSet resultSet=c1.statement.executeQuery("SELECT * FROM bank WHERE pin = '"+pin+"'");
//            while(resultSet.next()){
//                l1.setText(l1.getText()+"<html>"+resultSet.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+resultSet.getString("amount")+"<br><br><br><br><html>");
//                if(resultSet.getString("type").equals("Deposite")){
//                    balance+=Integer.parseInt(resultSet.getString("amount"));
//                }else{
//                    balance-=Integer.parseInt(resultSet.getString("amount"));
//                }
//            }
//          l4.setText("Your Current balance is Rs. "+balance);
//        }catch (Exception e){
//            e.printStackTrace();
//        }

        button=new JButton("EXIT");
        button.setBounds(20,500,100,25);
        button.addActionListener(this);
        button.setForeground(Color.white);
        button.setBackground(Color.black);
        add(button);









        setLayout(null);
        setUndecorated(true);
        getContentPane().setBackground(new Color(255,192,203));
        setSize(400,600);
        setLocation(5,5);
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);


    }

    public static void main(String[] args) {
        //create object
        new miniStatement("");
    }

}
