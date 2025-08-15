package bankManagementSystem;

import com.mysql.cj.jdbc.result.ResultSetImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.*;
import java.util.concurrent.Callable;

public class Login extends JFrame implements ActionListener {
    JLabel label1 ,label2,label3;
    JTextField textField1,textField2,textField3;
    JPasswordField passwordField;
    JButton button1,button2,button3;
    //Constructer
    Login(){
        super("Bank_Managment_System");

        //This is for first image of bankManagement System.
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(350,10,100,100);
        add(image);


        //This is for  card Image
        ImageIcon ii1=new ImageIcon(ClassLoader.getSystemResource("Icons\\card.png"));
        Image ii2=ii1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
       ImageIcon ii3=new ImageIcon(ii2);
        JLabel image1=new JLabel(ii3);
        image1.setBounds(630,350,100,100);
        add(image1);


        //WELCOME TO ATM
        label1=new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.white);
        label1.setFont(new Font("AvantGrade",Font.BOLD,38));
        label1.setBounds(230,125,450,40);
        add(label1);


        //Card No
        label2=new JLabel("Card No : ");
        label2.setFont(new Font("Railway",Font.BOLD,28));
        label2.setForeground(Color.white);
        label2.setBounds(150,190,375,30);
        add(label2);

        //textFild for cardnumber
        textField1=new JTextField(15);
        textField1.setBounds(325,190,230,30);
        textField1.setFont(new Font("Arial",Font.BOLD,14));
        add(textField1);

        //Password
        label3=new JLabel("PIN : ");
        label3.setFont(new Font("Railway",Font.BOLD,28));
        label3.setForeground(Color.white);
        label3.setBounds(150,250,375,30);
        add(label3);

        //password field for pin.
        passwordField=new JPasswordField(15);
        passwordField.setFont(new Font("Arial",Font.BOLD,14));
        passwordField.setBounds(325,250,230,30);
        add(passwordField);

        button1=new JButton("SIGN IN : ");
        button1.setFont(new Font("Arial",Font.BOLD,14));
        button1.setForeground(Color.white);
        button1.setBackground(Color.black);
        button1.setBounds(300,300,100,30);
        button1.addActionListener(this);
        add(button1);


        button2=new JButton("CLEAR : ");
        button2.setFont(new Font("Arial",Font.BOLD,14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.black);
        button2.setBounds(430,300,100,30);
        button2.addActionListener(this);
        add(button2);


        button3=new JButton("SIGN UP : ");
        button3.setFont(new Font("Arial",Font.BOLD,14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.black);
        button3.setBounds(300,350,230,30);
        button3.addActionListener(this);
        add(button3);


        //Ths image for backGround color.
        ImageIcon iii1=new ImageIcon(ClassLoader.getSystemResource("Icons\\backbg.png"));
        Image iii2=iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3=new ImageIcon(iii2);
        JLabel image2=new JLabel(iii3);
        image2.setBounds(0,0,850,480);
        add(image2);


        setLayout(null);
        setSize(850,480);
        setLocation(450,200);
        setUndecorated(true);
        setVisible(true);
    }

    //for click event
    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            if(e.getSource()==button1){
            //Login button ka kaam
                String cardno=textField1.getText().trim();
                String pin= passwordField.getText().trim();

                //Debuge prints.
                System.out.println("Entered Card No : "+cardno.trim());
                System.out.println("Entered PIN : "+pin.trim());
                //get the values from data table
                Connect c1=new Connect();
                System.out.println("Connected to DB: " + c1.connection.getMetaData().getURL());

                String q="SELECT * FROM login WHERE cardno = ?";
                PreparedStatement p1=c1.connection.prepareStatement(q);
                p1.setString(1,cardno.trim());
                ResultSet cardResult=p1.executeQuery();

                if(!cardResult.next()){
                    JOptionPane.showMessageDialog(null,"Invaid Card No. Please check and try Again");
                }else{

                    String q2 = "SELECT * FROM login WHERE cardno = ? AND pin = ?";
                    PreparedStatement p2 = c1.connection.prepareStatement(q2);
                    p2.setString(1, cardno.trim());
                    p2.setString(2, pin.trim());
                    ResultSet pinResult = p2.executeQuery();

                    if (pinResult.next()) {
                        // Correct card and PIN
                        setVisible(false);
                        new main_Class(pin);
                    } else {
                        // PIN incorrect
                        JOptionPane.showMessageDialog(null, "Incorrect PIN. Please try again.");
                    }
                }
            }else if(e.getSource()==button2){
            //this button for clear the text from text field passward field.
                textField1.setText("");
                passwordField.setText("");

            }else if(e.getSource()==button3){
             new Signup();
             setVisible(false);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        //create Object
       new  Login();
    }
}
