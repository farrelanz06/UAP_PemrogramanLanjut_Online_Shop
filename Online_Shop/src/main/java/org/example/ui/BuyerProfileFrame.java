package org.example.ui;

import org.example.model.User;

import javax.swing.*;

public class BuyerProfileFrame extends JFrame {
    public BuyerProfileFrame(User user) {
        setTitle("Buyer Profile");
        setSize(400, 300);
        add(new JLabel("Buyer Profile: " + user.getNama(), SwingConstants.CENTER));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
