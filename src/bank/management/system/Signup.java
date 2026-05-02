package bank.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JButton next;
    JTextField textName , textFname , textEmail  ,textadd , textC ,
            textP,textS;

    JDateChooser dateChooser;

    JRadioButton male,female ,married,unmarried,other;

    Random rand = new Random();

    long first4 = (rand.nextLong() % 9000L)+1000L;
    String firsst = " "+Math.abs(first4);

    Signup(){

        super("APPLICATION FORM");

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image image = icon.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon icon1 = new ImageIcon(image);
        JLabel imageLabel = new JLabel(icon1);
        imageLabel.setBounds(25,10,100,100);
        add(imageLabel);

       JLabel label1 = new JLabel("APPLICATION FORM NO."+firsst);
       label1.setBounds(160,20,600,40);
       label1.setFont(new Font("Raleway",Font.BOLD,38));
       add(label1);

       JLabel label2 = new JLabel("Page 1");
       label2.setFont(new Font("Raleway",Font.BOLD,22));
       label2.setBounds(330,70,600,30);
       add(label2);

       JLabel label3 = new JLabel("Peraonl Details");
       label3.setFont(new Font("Raleway",Font.BOLD,22));
       label3.setBounds(290,90,600,30);
       add(label3);

       JLabel labelname = new JLabel("Name :");
       labelname.setFont(new Font("Raleway",Font.BOLD,20));
       labelname.setBounds(100,190,100,30);
       add(labelname);

       textName = new JTextField();
       textName.setFont(new Font("Raleway",Font.BOLD,14));
       textName.setBounds(300,190,400,30);
       add(textName);

        JLabel labelfname = new JLabel("Father's Name :");
        labelfname.setFont(new Font("Raleway",Font.BOLD,20));
        labelfname.setBounds(100,240,200,30);
        add(labelfname);

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway",Font.BOLD,14));
        textFname.setBounds(300,240,400,30);
        add(textFname);

        JLabel DOB = new JLabel("Date of Birth :");
        DOB.setFont(new Font("Raleway",Font.BOLD,20));
        DOB.setBounds(100,340,200,30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300,340,400,30);
        add(dateChooser);

        JLabel labelG = new JLabel("Gender :");
        labelG.setFont(new Font("Raleway",Font.BOLD,20));
        labelG.setBounds(100,290,200,30);
        add(labelG);

        male = new JRadioButton("Male");
        male.setFont(new Font("Raleway",Font.BOLD,14));
        male.setBackground(new Color(184, 149, 123));
        male.setBounds(300,290,60,30);
        add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Raleway",Font.BOLD,14));
        female.setBackground(new Color(184, 149, 123));
        female.setBounds(450,290,90,30);
        add(female);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(male);
        buttonGroup.add(female);
        buttonGroup.add(married);
        buttonGroup.add(other);
        buttonGroup.add(unmarried);

        JLabel labelEmail = new JLabel("Email address :");
        labelEmail.setFont(new Font("Raleway",Font.BOLD,20));
        labelEmail.setBounds(100,390,200,30);
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Raleway",Font.BOLD,14));
        textEmail.setBounds(300,390,400,30);
        add(textEmail);

        JLabel labelMs = new JLabel("Martial Status :");
        labelMs.setFont(new Font("Raleway",Font.BOLD,20));
        labelMs.setBounds(100,440,200,30);
        add(labelMs);

        married = new JRadioButton("Married");
        married.setBounds(300,440,100,30);
        married.setBackground(new Color(184, 149, 123));
        married.setFont(new Font("Raleway",Font.BOLD,14));
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450,440,100,30);
        unmarried.setBackground(new Color(184, 149, 123));
        unmarried.setFont(new Font("Raleway",Font.BOLD,14));
        add(unmarried);

        other = new JRadioButton("Other");
        other.setBounds(635,440,100,30);
        other.setBackground(new Color(184, 149, 123));
        other.setFont(new Font("Raleway",Font.BOLD,14));
        add(other);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(married);
        buttonGroup1.add(unmarried);
        buttonGroup1.add(other);



        JLabel labeladd = new JLabel("Address :");
        labeladd.setFont(new Font("Raleway",Font.BOLD,20));
        labeladd.setBounds(100,490,200,30);
        add(labeladd);

        textadd = new JTextField();
        textadd.setFont(new Font("Raleway",Font.BOLD,14));
        textadd.setBounds(300,490,400,30);
        add(textadd);

        JLabel labelC = new JLabel("City :");
        labelC.setFont(new Font("Raleway",Font.BOLD,20));
        labelC.setBounds(100,540,200,30);
        add(labelC);

        textC = new JTextField();
        textC.setFont(new Font("Raleway",Font.BOLD,14));
        textC.setBounds(300,540,400,30);
        add(textC);

        JLabel labelP = new JLabel("Pin Code :");
        labelP.setFont(new Font("Raleway",Font.BOLD,20));
        labelP.setBounds(100,590,200,30);
        add(labelP);

        textP = new JTextField();
        textP.setFont(new Font("Raleway",Font.BOLD,14));
        textP.setBounds(300,590,400,30);
        add(textP);

        JLabel labelS = new JLabel("State :");
        labelS.setFont(new Font("Raleway",Font.BOLD,20));
        labelS.setBounds(100,640,200,30);
        add(labelS);

        textS = new JTextField();
        textS.setFont(new Font("Raleway",Font.BOLD,14));
        textS.setBounds(300,640,400,30);
        add(textS);

        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBackground(Color.DARK_GRAY);
        next.setForeground(Color.WHITE);
        next.setBounds(620,710,80,30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(184, 149, 123));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
          String formno = firsst;
          String name = textName.getText();
          String fname = textFname.getText();
          String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
          String gen = null;
          if(male.isSelected()){
              gen = "Male";
          }else {
              gen = "Female";
          }
          String emaill = textEmail.getText();
          String martial = null;
          if(married.isSelected()){
              martial = "Married";
          }else if (unmarried.isSelected()){
              martial = "Unmarried";
          }else{
              martial = "Other";
          }
          String address = textadd.getText();
          String city = textC.getText();
          String pincode = textP.getText();
          String state = textS.getText();

          try{
              if(textName.getText().equals("")){
                  JOptionPane.showMessageDialog(null, "Please fill every Field!");
              }else {
                  Con con1 = new Con();
                  String q = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gen+"','"+emaill+"','"+martial+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
                  con1.stmt.executeUpdate(q);
                  new Signup2(formno,emaill);
                  setVisible(false);

              }
          }catch (Exception E){
              E.printStackTrace();
          }

    }

    static void main() {
        new Signup();
    }
}
