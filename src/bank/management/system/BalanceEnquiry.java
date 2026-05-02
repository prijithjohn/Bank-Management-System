package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {

    String pin;
    JButton back;

    BalanceEnquiry(String pin) {
        this.pin = pin;

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image img = image.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon icon = new ImageIcon(img);
        JLabel l = new JLabel(icon);
        l.setBounds(0, 0, 1550, 830);
        add(l);

        JLabel title = new JLabel("YOUR CURRENT BALANCE");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("System", Font.BOLD, 28));
        title.setBounds(440, 180, 700, 35);
        l.add(title);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("System", Font.BOLD, 26));
        balanceLabel.setBounds(550, 260, 700, 35);
        l.add(balanceLabel);

        // 🔥 Calculate Balance
        try {
            Con c = new Con();
            ResultSet rs = c.stmt.executeQuery("select * from bank where pin = '" + pin + "'");

            int balance = 0;

            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else if (rs.getString("type").equals("Withdraw")) {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            balanceLabel.setText("Rs. " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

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
        setVisible(false);
        new Main(pin);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}