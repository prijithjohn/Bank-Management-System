package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Fastcash extends JFrame implements ActionListener {

    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;

    Fastcash(String pin){

        this.pin = pin;

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image img = image.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon icon = new ImageIcon(img);
        JLabel l = new JLabel(icon);
        l.setBounds(0,0,1550,830);
        add(l);

        JLabel l1 = new JLabel("SELECT WITHDRAWAL AMOUNT");
        l1.setBounds(430,180,700,35);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 24));
        l.add(l1);

        b1 = new JButton("500");
        b1.setBounds(410,274,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l.add(b1);

        b2 = new JButton("1000");
        b2.setBounds(700,274,150,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l.add(b2);

        b3 = new JButton("2000");
        b3.setBounds(410,318,150,35);
        b3.setBackground(new Color(65,125,128));
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        l.add(b3);

        b4 = new JButton("5000");
        b4.setBounds(700,318,150,35);
        b4.setBackground(new Color(65,125,128));
        b4.setForeground(Color.WHITE);
        b4.addActionListener(this);
        l.add(b4);

        b5 = new JButton("10000");
        b5.setBounds(410,362,150,35);
        b5.setBackground(new Color(65,125,128));
        b5.setForeground(Color.WHITE);
        b5.addActionListener(this);
        l.add(b5);

        b6 = new JButton("20000");
        b6.setBounds(700,362,150,35);
        b6.setBackground(new Color(65,125,128));
        b6.setForeground(Color.WHITE);
        b6.addActionListener(this);
        l.add(b6);

        b7 = new JButton("BACK");
        b7.setBounds(700,406,150,35);
        b7.setBackground(new Color(65,125,128));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(this);
        l.add(b7);

        setLayout(null);
        setSize(1550,830);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b7){
            setVisible(false);
            new Main(pin);
            return;
        }

        String amount = ((JButton)e.getSource()).getText();

        try {
            Con c = new Con();
            ResultSet rs = c.stmt.executeQuery("select * from bank where pin = '"+pin+"'");

            int balance = 0;

            while(rs.next()){
                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                } else if(rs.getString("type").equals("Withdraw")){
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            if(balance < Integer.parseInt(amount)){
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            c.stmt.executeUpdate("insert into bank values('"+pin+"', now(), 'Withdraw', '"+amount+"')");

            JOptionPane.showMessageDialog(null, "Rs. "+amount+" Withdrawn Successfully");

            setVisible(false);
            new Main(pin);

        } catch (Exception ex){
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Fastcash("");
    }
}