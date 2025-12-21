package org.example.ui;

import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;

public class BuyerProfileFrame extends JFrame {

    private final User user;

    public BuyerProfileFrame(User user) {
        this.user = user;

        setTitle("My Profile");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(0, 1, 10, 10));

        JLabel lblName = new JLabel(
                "Hello, " + user.getNama(),
                SwingConstants.CENTER
        );
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnChangePassword = new JButton("Change Password");
        JButton btnAddress = new JButton("Manage Addresses");
        JButton btnOrders = new JButton("Order History");

        btnChangePassword.addActionListener(e ->
                new ChangePasswordFrame(user)
        );

        btnAddress.addActionListener(e ->
                new AddressManagerFrame(user)
        );

        btnOrders.addActionListener(e ->
                new BuyerOrderHistoryFrame(user)
        );

        add(lblName);
        add(btnChangePassword);
        add(btnAddress);
        add(btnOrders);

        setVisible(true);
    }
}
