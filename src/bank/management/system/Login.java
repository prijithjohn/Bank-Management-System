package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JLabel label1,label2,label3;
    JTextField text1;
    JPasswordField password1;
    JButton button1,button2,button3;

Login(){

    super("Bank Management System");

   /* ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/bankbgn.png"));
    Image image = icon.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
    ImageIcon icon1 = new ImageIcon(image);
    JLabel imageLabel = new JLabel(icon1);
    imageLabel.setBounds(350,10,100,100);
    add(imageLabel); */

/*    ImageIcon icon2 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
    Image image2 = icon2.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
    ImageIcon icon3 = new ImageIcon(image2);
    JLabel imageLabel2 = new JLabel(icon3);
    imageLabel2.setBounds(630,350,100,100);
    add(imageLabel2); */

    label1 = new JLabel("Welcome to Leo's Bank");
    label1.setForeground(Color.WHITE);
    label1.setFont(new Font("AvantGrade",Font.BOLD,38));
    label1.setBounds(230,125,450,50);
    add(label1);

    label2 = new JLabel("Card No: ");
    label2.setFont(new Font("Ralway",Font.BOLD,28));
    label2.setForeground(Color.WHITE);
    label2.setBounds(150,190,375,30);
    add(label2);

    text1 = new JTextField(15);
    text1.setBounds(325,190,230,30);
    text1.setFont(new Font("Arial",Font.BOLD,14));
    add(text1);

    label3 = new JLabel("PIN: ");
    label3.setFont(new Font("Ralway",Font.BOLD,28));
    label3.setForeground(Color.WHITE);
    label3.setBounds(150,250,375,30);
    add(label3);

    password1 = new JPasswordField(15);
    password1.setBounds(325,250,230,30);
    password1.setFont(new Font("Arial",Font.BOLD,14));
    add(password1);

    button1 = new JButton("SIGN IN");
    button1.setFont(new Font("Arial",Font.BOLD,14));
    button1.setForeground(Color.WHITE);
    button1.setBackground(Color.DARK_GRAY);
    button1.setBounds(320,300,100,30);
    button1.addActionListener(this);
    add(button1);

    button2 = new JButton("CLEAR");
    button2.setFont(new Font("Arial",Font.BOLD,14));
    button2.setForeground(Color.WHITE);
    button2.setBackground(Color.DARK_GRAY);
    button2.setBounds(460,300,100,30);
    button2.addActionListener(this);
    add(button2);

    button3 = new JButton("SIGN UP");
    button3.setFont(new Font("Arial",Font.BOLD,14));
    button3.setForeground(Color.WHITE);
    button3.setBackground(Color.DARK_GRAY);
    button3.setBounds(320,350,240,30);
    button3.addActionListener(this);
    add(button3);

    ImageIcon icon5 = new ImageIcon(ClassLoader.getSystemResource("icon/backbgn.png"));
    Image image3 = icon5.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
    ImageIcon icon4 = new ImageIcon(image3);
    JLabel imageLabel3 = new JLabel(icon4);
    imageLabel3.setBounds(0,0,850,480);
    add(imageLabel3);


    setLayout(null);
    setSize(850,480);
    setLocation(450,200);
    setUndecorated(true);
    setVisible(true);

}

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            if(e.getSource()==button1){
                Con c = new Con();
                String cardno = text1.getText();
                String pin = password1.getText();
                String q = "Select * from login where card_number = '"+cardno+"' and pin = '"+pin+"'";
                ResultSet rs = c.stmt.executeQuery(q);
                if(rs.next()){
                    setVisible(false);
                    new Main(pin);
                }else {
                   JOptionPane.showMessageDialog(null,"Invalid Card Number or PIN");
                }

            }else if(e.getSource()==button2){
                      text1.setText("");
                      password1.setText("");
            }else if(e.getSource()==button3){
               new Signup();
               setVisible(false);
            }
        } catch (Exception E){
            E.printStackTrace();
        }
    }

    static void main() {
        new Login();
    }
}
