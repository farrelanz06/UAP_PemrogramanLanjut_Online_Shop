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
        setLayout(new GridLayout(0, 1, 6, 6));

        JPasswordField oldPass = new JPasswordField();
        JPasswordField newPass = new JPasswordField();

        JButton btnSave = new JButton("Save");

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

        add(new JLabel("Old Password"));
        add(oldPass);
        add(new JLabel("New Password"));
        add(newPass);
        add(btnSave);

        setVisible(true);
    }
}
