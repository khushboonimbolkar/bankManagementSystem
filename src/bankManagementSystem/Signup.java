package bankManagementSystem;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import java.util.jar.JarEntry;

public class Signup extends JFrame implements ActionListener {
    JRadioButton r1,r2,m1,m2;
    JButton next;
    JLabel label1,label2,label3,labelName,labelFName,labelDOB,labelGender,labelEmail,labelMS,labelAddress,labelCity,labelPin,labelState;
    JTextField textName,textFName,textEmail,textMS,textAddress,textCity,textPin,textState;
    JDateChooser dateChooser;

    Random ran=new Random();
    Long first4=(ran.nextLong()%9000L)*1000L;
    //jo four digit ka number store hoga String first me.
    String first=" "+Math.abs(first4);
    //Create constructer.
    Signup(){
        super("APPLICATION FORM : ");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\bank.png"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image);

         label1=new JLabel("APPLICATION FORM : "+first);
         label1.setBounds(160,20,600,40);
         label1.setFont(new Font("Railway",Font.BOLD,38));
         add(label1);

         label2=new JLabel("Page 1");
         label2.setFont(new Font("Railway",Font.BOLD,32));
         label2.setBounds(330,70,600,50);
         add(label2);

         label3=new JLabel("Personal Details ");
         label3.setFont(new Font("Railway",Font.BOLD,25));
         label3.setBounds(330,110,600,30);
         add(label3);

         labelName=new JLabel("Name");
         labelName.setFont(new Font("Railway",Font.BOLD,20));
         labelName.setBounds(100,190,100,30);
         add(labelName);

         textName =new JTextField();
         textName.setFont(new Font("Railway",Font.BOLD,14));
         textName.setBounds(300,190,400,30);
         add(textName);

         labelFName=new JLabel("Father's Name : ");
         labelFName.setFont(new Font("Railway",Font.BOLD,20));
         labelFName.setBounds(100,240,200,30);
         add(labelFName);

         textFName=new JTextField();
         textFName.setFont(new Font("Railway",Font.BOLD,14));
         textFName.setBounds(300,240,400,30);
         add(textFName);

        labelDOB=new JLabel("Date of Birth : ");
        labelDOB.setFont(new Font("Railway",Font.BOLD,20));
        labelDOB.setBounds(100,340,200,30);
        add(labelDOB);

        dateChooser=new JDateChooser();
        dateChooser.setForeground(Color.black);
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);

        labelGender=new JLabel("Gender : ");
        labelGender.setFont(new Font("Railway",Font.BOLD,20));
        labelGender.setBounds(100,290,200,30);
        add(labelGender);

        r1=new JRadioButton("Male" );
        r1.setFont(new Font("Railway",Font.BOLD,20));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,290,100,30);
        add(r1);

        r2=new JRadioButton("Female");
        r2.setFont(new Font("Railway",Font.BOLD,20));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(450,290,100,30);
        add(r2);

        //dono me se koi ek button he select hogi.
        ButtonGroup buttonGroup=new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        labelEmail=new JLabel("Email Address : ");
        labelEmail.setFont(new Font("Railway",Font.BOLD,20));
        labelEmail.setBounds(100,390,200,30);
        add(labelEmail);

        textEmail=new JTextField();
        textEmail.setFont(new Font("Railway",Font.BOLD,14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);

        labelMS=new JLabel("Marital Status : ");
        labelMS.setFont(new Font("Railway",Font.BOLD,20));
        labelMS.setBounds(100,440,200,30);
        add(labelMS);

        m1=new JRadioButton("Married" );
        m1.setFont(new Font("Railway",Font.BOLD,20));
        m1.setBackground(new Color(222,255,228));
        m1.setBounds(300,440,100,30);
        add(m1);

        m2=new JRadioButton("Un_Married");
        m2.setFont(new Font("Railway",Font.BOLD,20));
        m2.setBackground(new Color(222,255,228));
        m2.setBounds(450,440,300,30);
        add(m2);

        //dono me se koi ek button he select hogi.
        ButtonGroup buttonGroupm=new ButtonGroup();
        buttonGroupm.add(m1);
        buttonGroupm.add(m2);

        labelAddress=new JLabel("Address : ");
        labelAddress.setFont(new Font("Railway",Font.BOLD,20));
        labelAddress.setBounds(100,490,200,30);
        add(labelAddress);

        textAddress=new JTextField();
        textAddress.setFont(new Font("Railway",Font.BOLD,14));
        textAddress.setBounds(300,490,400,30);
        add(textAddress);

        labelCity=new JLabel("City : ");
        labelCity.setFont(new Font("Railway",Font.BOLD,20));
        labelCity.setBounds(100,540,200,30);
        add(labelCity);

        textCity=new JTextField();
        textCity.setFont(new Font("Railway",Font.BOLD,14));
        textCity.setBounds(300,540,400,30);
        add(textCity);

        labelPin=new JLabel("Pin Code : ");
        labelPin.setFont(new Font("Railway",Font.BOLD,20));
        labelPin.setBounds(100,590,200,30);
        add(labelPin);

        textPin=new JTextField();
        textPin.setFont(new Font("Railway",Font.BOLD,14));
        textPin.setBounds(300,590,400,30);
        add(textPin);

        labelState=new JLabel("State : ");
        labelState.setFont(new Font("Railway",Font.BOLD,20));
        labelState.setBounds(100,640,200,30);
        add(labelState);

        textState=new JTextField();
        textState.setFont(new Font("Railway",Font.BOLD,14));
        textState.setBounds(300,640,400,30);
        add(textState);

        next=new JButton("Next  : ");
        next.setFont(new Font("Railway",Font.BOLD,20));
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setBounds(620,710,100,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(222,255,228));
        setSize(850,800);
        setLocation(360,5);
        setLayout(null);
        setUndecorated(true);
        //setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno=first;
        String name=textName.getText();
        String fname=textFName.getText();
        String dob=((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(r1.isSelected()) {
            gender = "Male";
        }else if(r2.isSelected()){
            gender="Female";
        }
        String email=textEmail.getText();
        String marrital=null;
        if(m1.isSelected()){
            marrital="Married";
        }else if(m2.isSelected()){
            marrital="Un_Married";
        }
        String address=textAddress.getText();
        String city=textCity.getText();
        String pincode=textPin.getText();
        String state=textState.getText();
        try{
            if(textName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Please enter your name");
            }else{
                Connect c1=new Connect();
                String q="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marrital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                c1.statement.executeUpdate(q);
                new Signup2(formno);
                setVisible(false);
            }

        }catch(Exception ex){
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Signup();

    }
}
