package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class MiniStatement extends JFrame implements ActionListener {

    String pin;
    JButton button;

    MiniStatement(String pin) {
        this.pin = pin;

        JLabel bankName = new JLabel("Leo Banks");
        bankName.setFont(new Font("System", Font.BOLD, 18));
        bankName.setBounds(140, 20, 200, 20);
        add(bankName);

        JLabel cardLabel = new JLabel();
        cardLabel.setBounds(20, 60, 300, 20);
        add(cardLabel);

        JLabel mini = new JLabel();
        mini.setBounds(20, 100, 360, 300);
        add(mini);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setBounds(20, 420, 300, 20);
        add(balanceLabel);

        // 🔹 Fetch card number
        try {
            Con c = new Con();
            ResultSet rs = c.stmt.executeQuery("select * from login where pin = '"+pin+"'");
            if (rs.next()) {
                String card = rs.getString("card_number");
                cardLabel.setText("Card: " + card.substring(0,4) + "XXXXXXXX" + card.substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🔹 Fetch transactions
        try {
            Con c = new Con();

            // 🔥 Better query (latest first, limit 5)
            ResultSet rs = c.stmt.executeQuery(
                    "select * from bank where pin = '"+pin+"' order by date desc limit 5"
            );

            int balance = 0;
            StringBuilder data = new StringBuilder("<html>");

            while (rs.next()) {

                data.append(rs.getString("date"))
                        .append("&nbsp;&nbsp;")
                        .append(rs.getString("type"))
                        .append("&nbsp;&nbsp;Rs ")
                        .append(rs.getString("amount"))
                        .append("<br><br>");

                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else if (rs.getString("type").equals("Withdraw")) {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            data.append("</html>");
            mini.setText(data.toString());

            balanceLabel.setText("Available Balance: Rs " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(150, 500, 100, 30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.addActionListener(this);
        add(button);

        getContentPane().setBackground(new Color(255,204,204));
        setLayout(null);
        setSize(400, 600);
        setLocation(20, 20);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}