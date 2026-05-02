package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Withdrawl extends JFrame implements ActionListener {
    String pin;
    JTextField amountField;
    JButton withdraw, back;

    Withdrawl(String pin) {
        this.pin = pin;

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image img = image.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon icon = new ImageIcon(img);
        JLabel l = new JLabel(icon);
        l.setBounds(0, 0, 1550, 830);
        add(l);

        JLabel title = new JLabel("ENTER AMOUNT TO WITHDRAW");
        title.setBounds(415, 180, 700, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("System", Font.BOLD, 28));
        l.add(title);

        amountField = new JTextField();
        amountField.setBackground(new Color(65,125,128));
        amountField.setForeground(Color.WHITE);
        amountField.setBounds(500, 260, 300, 35);
        amountField.setFont(new Font("Arial", Font.BOLD, 18));
        l.add(amountField);

        withdraw = new JButton("WITHDRAW");
        withdraw.setBounds(700, 362, 150, 35);
        withdraw.setForeground(Color.WHITE);
        withdraw.setBackground(new Color(65,125,128));
        withdraw.addActionListener(this);
        l.add(withdraw);


        back = new JButton("BACK");
        back.setBounds(700, 406, 150, 35);
        back.setForeground(Color.WHITE);
        back.setBackground(new Color(65,125,128));
        back.addActionListener(this);
        l.add(back);

        setLayout(null);
        setSize(1550, 830);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == withdraw){
            String amount = amountField.getText();

            try{
                if(amount.equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter amount");
                } else {
                    Con c = new Con();

                    // Step 1: Check current balance
                    ResultSet rs = c.stmt.executeQuery("select * from bank where pin = '"+pin+"'");

                    int balance = 0;

                    while(rs.next()){
                        if(rs.getString("type").equals("Deposit")){
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }

                    // Step 2: Check sufficient balance
                    if(balance < Integer.parseInt(amount)){
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        return;
                    }

                    // Step 3: Insert withdrawal entry
                    c.stmt.executeUpdate("insert into bank values('"+pin+"', now(), 'Withdraw', '"+amount+"')");

                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Withdrawn Successfully");

                    setVisible(false);
                    new Main(pin);

                }

            } catch(Exception E){
                E.printStackTrace();
            }

        } else if(e.getSource() == back){
            setVisible(false);
            new Main(pin);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }
}
