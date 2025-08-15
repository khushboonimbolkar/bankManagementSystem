package bankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Arrays;

public class Signup2 extends JFrame implements ActionListener {
    JComboBox comboBox1,comboBox2,comboBox3,comboBox4,comboBox5;
    JTextField textPan,textAdhar;
    String formno;
    JButton next;
    JRadioButton r1,r2,e1,e2;
    //create constructer.
    Signup2(String formno){

        super("Application form 2 * ");

         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("Icons\\bank.png"));
         Image i2=i1.getImage().getScaledInstance(100,100, Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         JLabel image=new JLabel(i3);
         image.setBounds(150,5,100,100);
         add(image);

         this.formno=formno;
         JLabel l1=new JLabel("Page 2 :-");
         l1.setFont(new Font("Railway",Font.BOLD,22));
         l1.setBounds(300,30,600,40);
         add(l1);

         JLabel l2=new JLabel("Additional Details :");
         l2.setFont(new Font("Railway",Font.BOLD,22));
         l2.setBounds(300,60,600,40);
         add(l2);

         JLabel l3=new JLabel("Religion : ");
         l3.setFont(new Font("Railway",Font.BOLD,18));
         l3.setBounds(100,120,600,40);
         add(l3);

         String religion[]={"Hindu","Muslim","Sikha","Christion","Other"};
         comboBox1=new JComboBox(religion);
         comboBox1.setBackground(new Color(252, 208, 76));
         comboBox1.setFont(new Font("Railway",Font.BOLD,14));
         comboBox1.setBounds(350,120,320,30);
         add(comboBox1);

         JLabel l4=new JLabel("Gender : ");
         l4.setFont(new Font("Railway",Font.BOLD,18));
         l4.setBounds(100,170,600,40);
         add(l4);

        String Category[]={"Genral","SC","OBC","ST","Other"};
        comboBox2=new JComboBox(Category);
        comboBox2.setBackground(new Color(252, 208, 76));
        comboBox2.setFont(new Font("Railway",Font.BOLD,14));
        comboBox2.setBounds(350,170,320,30);
        add(comboBox2);

        JLabel l5=new JLabel("Income : ");
        l5.setFont(new Font("Railway",Font.BOLD,18));
        l5.setBounds(100,220,600,40);
        add(l5);

        String income[]={"null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"};
        comboBox3=new JComboBox(income);
        comboBox3.setBackground(new Color(252,208,76));
        comboBox3.setBounds(350,220,320,30);
        comboBox3.setFont(new Font("Railway",Font.BOLD,14));
        add(comboBox3);

        JLabel l6=new JLabel("Education");
        l6.setFont(new Font("Railway",Font.BOLD,18));
        l6.setBounds(100,280,600,40);
        add(l6);

        String Education[]={"Non Graduate","Graduate","Post Graduation","Docterate","Other"};
        comboBox4=new JComboBox(Education);
        comboBox4.setBackground(new Color(252,208,76));
        comboBox4.setFont(new Font("Railway",Font.BOLD,14));
        comboBox4.setBounds(350,280,320,30);
        add(comboBox4);

        JLabel l7=new JLabel("Occupation : ");
        l7.setFont(new Font("Railway",Font.BOLD,18));
        l7.setBounds(100,340,600,40);
        add(l7);

        String Occupation[]={"Salaried","Self-Employed","Buisness","Student","Retierd","Other"};
        comboBox5=new JComboBox(Occupation);
        comboBox5.setBackground(new Color(252,208,76));
        comboBox5.setFont(new Font("Railway",Font.BOLD,14));
        comboBox5.setBounds(350,340,320,30);
        add(comboBox5);

        JLabel l8=new JLabel("Pan Number : ");
        l8.setFont(new Font("Railway",Font.BOLD,18));
        l8.setBounds(100,400,600,40);
        add(l8);

        textPan=new JTextField();
        textPan.setFont(new Font("Raileway",Font.BOLD,18));
        textPan.setBounds(350,390,320,30);
        add(textPan);

        JLabel l9=new JLabel("Adhar Number : ");
        l9.setFont(new Font("Railway",Font.BOLD,18));
        l9.setBounds(100,440,600,40);
        add(l9);

        textAdhar=new JTextField();
        textAdhar.setFont(new Font("Raileway",Font.BOLD,18));
        textAdhar.setBounds(350,440,320,30);
        add(textAdhar);

        JLabel l10=new JLabel("Senior Cityzen : ");
        l10.setFont(new Font("Railway",Font.BOLD,18));
        l10.setBounds(100,490,600,40);
        add(l10);

        r1=new JRadioButton("Yes");
        r1.setFont(new Font("Railway",Font.BOLD,18));
        r1.setBackground(new Color(252,208,76));
        r1.setBounds(350,490,100,30);
        add(r1);

        r2=new JRadioButton("No");
        r2.setFont(new Font("Railway",Font.BOLD,18));
        r2.setBackground(new Color(252,208,76));
        r2.setBounds(460,490,100,30);
        add(r2);

        JLabel l11=new JLabel("Existing Account : ");
        l11.setFont(new Font("Railway",Font.BOLD,18));
        l11.setBounds(100,540,600,40);
        add(l11);

        e1=new JRadioButton("Yes");
        e1.setFont(new Font("Railway",Font.BOLD,18));
        e1.setBackground(new Color(252,208,76));
        e1.setBounds(350,540,100,30);
        add(e1);

        e2=new JRadioButton("No");
        e2.setFont(new Font("Railway",Font.BOLD,18));
        e2.setBackground((new Color(252,208,76)));
        e2.setBounds(460,540,100,30);
        add(e2);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(r1);
        seniorGroup.add(r2);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(e1);
        accountGroup.add(e2);

        JLabel l12=new JLabel("Form No : ");
        l12.setFont(new Font("Railway",Font.BOLD,14));
        l12.setBounds(650,10,100,30);
        l12.setBackground(new Color(252,208,76));
        add(l12);

        JLabel l13=new JLabel(formno);
        l13.setFont(new Font("Railway",Font.BOLD,14));
        l13.setBounds(720,10,60,30);
        add(l13);

        next=new JButton("Next : ");
        next.setFont(new Font("Railway",Font.BOLD,18));
        next.setBackground(Color.white);
        next.setForeground(Color.black);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);

        setUndecorated(true);
        setLayout(null);
        setLocation(450,80);
        setSize(850,750);
        getContentPane().setBackground(new Color(252,208,76));
        //setUndecorated(true);
        setVisible(true);
    }
    public static void main(String[] args) {
        //create object.
    new Signup2("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String rel=(String) comboBox1.getSelectedItem();
        String Category=(String) comboBox2.getSelectedItem();
        String Income=(String) comboBox3.getSelectedItem();
        String edu=(String) comboBox4.getSelectedItem();
        String occu=(String) comboBox5.getSelectedItem();
        String pan=(String) textPan.getText();
        String adhar=(String) textAdhar.getText();
        String senior=(String) e1.getText();
        String eAccount=(String) e2.getText();
        if(r1.isSelected()){
            senior="Yes";
        }else if(r2.isSelected()){
            senior="No";
        }

        if(e1.isSelected()){
            eAccount="Yes";
        }else{
            eAccount="No";
        }

        //insert Data into data base.
        try{
            if(textPan.getText().trim().equals("")||textAdhar.getText().trim().equals("")){
           JOptionPane.showMessageDialog(null,"Please fill all the Fields : ");

            }else{
                Connect c1=new Connect();
                String form_no;
                String q="insert into Signuptwo values('"+formno+"','"+rel+"','"+Category+"','"+Income+"','"+edu+"','"+occu+"','"+pan+"','"+adhar+"','"+senior+"','"+eAccount+"')";
                c1.statement.executeUpdate(q);
                setVisible(false);
                new SignUp3(formno);
            }

        }catch(Exception ex){
        ex.printStackTrace();
        }

    }
}
