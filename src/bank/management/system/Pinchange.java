package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pinchange extends JFrame implements ActionListener {

    String pin;
    JPasswordField pin1, pin2;
    JButton change, back;

    Pinchange(String pin) {
        this.pin = pin;

        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image img = image.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon icon = new ImageIcon(img);
        JLabel l = new JLabel(icon);
        l.setBounds(0, 0, 1550, 830);
        add(l);

        JLabel title = new JLabel("CHANGE YOUR PIN");
        title.setBounds(430, 180, 700, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("System", Font.BOLD, 28));
        l.add(title);

        JLabel l1 = new JLabel("Enter New PIN:");
        l1.setBounds(430, 260, 200, 30);
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("System", Font.BOLD, 18));
        l.add(l1);

        pin1 = new JPasswordField();
        pin1.setBounds(630, 260, 200, 30);
        l.add(pin1);

        JLabel l2 = new JLabel("Re-enter New PIN:");
        l2.setBounds(430, 320, 200, 30);
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("System", Font.BOLD, 18));
        l.add(l2);

        pin2 = new JPasswordField();
        pin2.setBounds(630, 320, 200, 30);
        l.add(pin2);

        change = new JButton("CHANGE");
        change.setBounds(430, 380, 150, 35);
        change.setBackground(new Color(65,125,128));
        change.setForeground(Color.WHITE);
        change.addActionListener(this);
        l.add(change);

        back = new JButton("BACK");
        back.setBounds(680, 380, 150, 35);
        back.setBackground(new Color(65,125,128));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        l.add(back);

        setLayout(null);
        setSize(1550, 830);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == change) {

            String npin = pin1.getText();
            String rpin = pin2.getText();

            try {
                if (npin.equals("")) {
                    JOptionPane.showMessageDialog(null, "Enter New PIN");
                    return;
                }

                if (!npin.equals(rpin)) {
                    JOptionPane.showMessageDialog(null, "PIN does not match");
                    return;
                }

                // Optional but good: enforce 4-digit PIN
                if (npin.length() != 4) {
                    JOptionPane.showMessageDialog(null, "PIN must be 4 digits");
                    return;
                }

                Con c = new Con();

                // 🔥 Update BOTH tables
                c.stmt.executeUpdate("update bank set pin = '"+npin+"' where pin = '"+pin+"'");
                c.stmt.executeUpdate("update login set pin = '"+npin+"' where pin = '"+pin+"'");
                c.stmt.executeUpdate("update signup3 set pin = '"+npin+"' where pin = '"+pin+"'");

                JOptionPane.showMessageDialog(null, "PIN Changed Successfully");

                setVisible(false);
                new Main(npin);

            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } else if (e.getSource() == back) {
            setVisible(false);
            new Main(pin);
        }
    }

    public static void main(String[] args) {
        new Pinchange("");
    }
}