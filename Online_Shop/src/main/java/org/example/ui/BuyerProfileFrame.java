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
        setLayout(new BorderLayout());

// panel utama dengan padding
        JPanel mainPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
// ↑ atas, kiri, bawah, kanan

        JLabel lblName = new JLabel(
                "Hello, " + user.getNama(),
                SwingConstants.CENTER
        );
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnChangePassword = new RoundedButton("Change Password", 20);
        btnChangePassword.setBackground(Color.decode("#607D8B"));
        btnChangePassword.setForeground(Color.WHITE);

        JButton btnAddress = new RoundedButton("Manage Addresses", 20);
        btnAddress.setBackground(Color.decode("#607D8B"));
        btnAddress.setForeground(Color.WHITE);

        JButton btnOrders = new RoundedButton("Order History", 20);
        btnOrders.setBackground(Color.decode("#607D8B"));
        btnOrders.setForeground(Color.WHITE);

        btnChangePassword.addActionListener(e ->
                new ChangePasswordFrame(user)
        );
        btnAddress.addActionListener(e ->
                new AddressManagerFrame(user)
        );
        btnOrders.addActionListener(e ->
                new BuyerOrderHistoryFrame(user)
        );

        mainPanel.add(lblName);
        mainPanel.add(btnChangePassword);
        mainPanel.add(btnAddress);
        mainPanel.add(btnOrders);

        add(mainPanel, BorderLayout.CENTER);


        setVisible(true);
    }
}
