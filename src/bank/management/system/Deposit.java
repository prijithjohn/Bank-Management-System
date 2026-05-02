package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {
    String pin;
    TextField textField1;

    JButton b1,b2;
    Deposit (String pin){
        this.pin = pin;

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image img = image.getImage().getScaledInstance(1550,830,Image.SCALE_DEFAULT);
        ImageIcon icon = new ImageIcon(img);
        JLabel l = new JLabel(icon);
        l.setBounds(0,0,1550,830);
        add(l);

        JLabel l1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System",Font.BOLD,16));
        l1.setBounds(460,180,400,35);
        l.add(l1);

        textField1 = new TextField();
        textField1.setBackground(new Color(65,125,128));
        textField1.setForeground(Color.WHITE);
        textField1.setBounds(460,230,320,25);
        textField1.setFont(new Font("Raleway",Font.BOLD,22));
        l.add(textField1);

        b1 = new JButton("DEPOSIT");
        b1.setBounds(700,362,150,35);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        l.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(700,406,150,35);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        l.add(b2);

        setLayout(null);
        setSize(1550,1000);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = textField1.getText();
            Date date = new Date();
            if(e.getSource()==b1){
                if(textField1.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Please enter the amount you want to deposit");
                }else{
                    Con con = new Con();
                    con.stmt.executeUpdate("insert into bank values('"+pin+"','"+date+"','Deposit','"+amount+"')");
                    JOptionPane.showMessageDialog(null,"Rs. "+amount +" deposited Successfully");
                    setVisible(false);
                    new Main(pin);
                }
            }else if(e.getSource()==b2){
                setVisible(false);
                new Main(pin);
            }
        }
        catch (Exception ex){
            ex.printStackTrace();
        }

    }

    static void main() {
        new Deposit("");

    }
}
