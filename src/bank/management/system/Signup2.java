package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {

    JComboBox combo1,combo2,combo3,combo4,combo5;
    JTextField TextP,TextA;
    JRadioButton r1,r2,r3,r4,r5;
    JButton nxt;
    String formno;
    String emaill;
    Signup2(String formno,String emaill) {
        super("APPLICATION FORM");

        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image image = icon.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon icon1 = new ImageIcon(image);
        JLabel imageLabel = new JLabel(icon1);
        imageLabel.setBounds(150,5,100,100);
        add(imageLabel);

        this.formno = formno;
        this.emaill = emaill;

        JLabel l1 = new JLabel("Page 2 ");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(300,30,600,40);
        add(l1);

        JLabel l2 = new JLabel("Additonal Details ");
        l2.setFont(new Font("Raleway", Font.BOLD, 22));
        l2.setBounds(300,60,600,40);
        add(l2);

        JLabel l3 = new JLabel("Religion :");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100,120,100,30);
        add(l3);

        String rel[]={
                "Hindu","Muslim","Sikh","Christian","Other"
        };
        combo1 = new JComboBox(rel);
        combo1.setBackground(new Color(252, 208, 76));
        combo1.setFont(new Font("Raleway", Font.BOLD, 14));
        combo1.setBounds(350,120,320,30);
        add(combo1);

        JLabel l4 = new JLabel("Category :");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(100,170,100,30);
        add(l4);

        String cat[]={
                "General","OBC","SC","ST","Other"
        };
        combo2 = new JComboBox(cat);
        combo2.setBackground(new Color(252, 208, 76));
        combo2.setFont(new Font("Raleway", Font.BOLD, 14));
        combo2.setBounds(350,170,320,30);
        add(combo2);

        JLabel l5 = new JLabel("Income :");
        l5.setFont(new Font("Raleway", Font.BOLD, 18));
        l5.setBounds(100,220,100,30);
        add(l5);

        String Income[]={
                "null","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000","Above 10,00,000"
        };
        combo3 = new JComboBox(Income);
        combo3.setBackground(new Color(252, 208, 76));
        combo3.setFont(new Font("Raleway", Font.BOLD, 14));
        combo3.setBounds(350,220,320,30);
        add(combo3);

        JLabel l6 = new JLabel("Educational :");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(100,270,150,30);
        add(l6);

        String edu []={
                "Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"
        };

        combo4 = new JComboBox(edu);
        combo4.setBackground(new Color(252, 208, 76));
        combo4.setFont(new Font("Raleway", Font.BOLD, 14));
        combo4.setBounds(350,270,320,30);
        add(combo4);

        JLabel l7 = new JLabel("Occupation :");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(100,340,150,30);
        add(l7);

        String ocp[]={
                "Salaried","Self-Employed","Business","Student","Retired","Others"
        };
        combo5 = new JComboBox(ocp);
        combo5.setBackground(new Color(252, 208, 76));
        combo5.setFont(new Font("Raleway", Font.BOLD, 14));
        combo5.setBounds(350,340,320,30);
        add(combo5);

        JLabel l8 = new JLabel("PAN Number :");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(100,390,150,30);
        add(l8);

        TextP = new JTextField();
        TextP.setFont(new Font("Raleway", Font.BOLD, 14));
        TextP.setBounds(350,390,320,30);
        add(TextP);

        JLabel l9 = new JLabel("Aadhar Number :");
        l9.setFont(new Font("Raleway", Font.BOLD, 18));
        l9.setBounds(100,440,320,30);
        add(l9);

        TextA = new JTextField();
        TextA.setFont(new Font("Raleway", Font.BOLD, 14));
        TextA.setBounds(350,440,320,30);
        add(TextA);

        JLabel l10 = new JLabel("Senior Citizen :");
        l10.setFont(new Font("Raleway", Font.BOLD, 18));
        l10.setBounds(100,490,320,30);
        add(l10);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(new Color(252, 208, 76));
        r1.setBounds(350,490,100,30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(new Color(252, 208, 76));
        r2.setBounds(460,490,100,30);
        add(r2);

        JLabel l11 = new JLabel("Existing Account :");
        l11.setFont(new Font("Raleway", Font.BOLD, 18));
        l11.setBounds(100,540,320,30);
        add(l11);

        r3 = new JRadioButton("Yes");
        r3.setFont(new Font("Raleway", Font.BOLD, 14));
        r3.setBackground(new Color(252, 208, 76));
        r3.setBounds(350,540,100,30);
        add(r3);

        r4 = new JRadioButton("No");
        r4.setFont(new Font("Raleway", Font.BOLD, 14));
        r4.setBackground(new Color(252, 208, 76));
        r4.setBounds(460,540,100,30);
        add(r4);

        JLabel l12 = new JLabel("Form No :");
        l12.setFont(new Font("Raleway", Font.BOLD, 18));
        l12.setBounds(700,10,100,30);
        add(l12);

        JLabel l13 = new JLabel(formno);
        l13.setFont(new Font("Raleway", Font.BOLD, 14));
        l13.setBounds(760,10,60,30);
        add(l13);

        nxt = new JButton("Next");
        nxt.setFont(new Font("Raleway", Font.BOLD, 14));
        nxt.setBackground(Color.WHITE);
        nxt.setForeground(Color.DARK_GRAY);
        nxt.setBounds(570,640,100,30);
        nxt.addActionListener(this);
        add(nxt);



        setLayout(null);
       setSize(850,750);
       setLocation(450,80);
       getContentPane().setBackground(new Color(252,208,76));
       setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         String Rel = (String) combo1.getSelectedItem();
         String Cat = (String) combo2.getSelectedItem();
         String inc = (String)combo3.getSelectedItem();
         String edu = (String)combo4.getSelectedItem();
         String Occ = (String)combo5.getSelectedItem();
         String pan = TextP.getText();
         String Aadhar =  TextA.getText();
         String scitizen = null;
         if(r1.isSelected()){
             scitizen = "Yes";
         }else if(r2.isSelected()){
             scitizen = "No";
         }
         String eAccount = "";
         if(r3.isSelected()){
             eAccount = "Yes";
         }else if(r4.isSelected()){
             eAccount = "No";
         }

         try{
             if(TextP.getText().equals("") || TextA.getText().equals("")){
                 JOptionPane.showMessageDialog(null, "Please fill all the fields");
             }else {
                 Con c1 = new Con();
                 String q = "insert into signup2 values('"+formno+"','"+Rel+"','"+Cat+"','"+inc+"','"+edu+"','"+Occ+"','"+pan+"','"+Aadhar+"','"+scitizen+"','"+eAccount+"')";
                 c1.stmt.executeUpdate(q);
                 new Signup3(formno,emaill);
                 setVisible(false);
             }
         }catch(Exception ex){
             ex.printStackTrace();
         }
    }

    static void main() {
        new Signup2("","");
    }
}
