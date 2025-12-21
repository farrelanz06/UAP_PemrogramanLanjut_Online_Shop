package org.example.ui;

import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordFrame extends JFrame {

    public ChangePasswordFrame(User user) {

        setTitle("Change Password");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JPasswordField oldPass = new JPasswordField();
        JPasswordField newPass = new JPasswordField();

        JButton btnSave = new RoundedButton("Save", 10);
        btnSave.setBackground(Color.decode("#4CAF50"));
        btnSave.setForeground(Color.WHITE);

        btnSave.addActionListener(e -> {
            if (!user.getPassword()
                    .equals(new String(oldPass.getPassword()))) {

                JOptionPane.showMessageDialog(this,
                        "Old password is incorrect");
                return;
            }

            if (newPass.getPassword().length < 4) {
                JOptionPane.showMessageDialog(this,
                        "Password too short");
                return;
            }

            user.setPassword(new String(newPass.getPassword()));
            UserJson.update(user);

            JOptionPane.showMessageDialog(this,
                    "Password updated");
            dispose();
        });

        panel.add(new JLabel("Old Password"));
        panel.add(oldPass);
        panel.add(new JLabel("New Password"));
        panel.add(newPass);
        panel.add(btnSave);

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
}
