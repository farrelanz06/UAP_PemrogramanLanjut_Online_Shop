package org.example.ui;

import org.example.model.User;

import javax.swing.*;

public class SellerDashboardFrame extends JFrame {
    public SellerDashboardFrame(User user) {
        setTitle("Seller Dashboard");
        setSize(500, 350);
        add(new JLabel("Store Dashboard: " + user.getStoreName(), SwingConstants.CENTER));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
