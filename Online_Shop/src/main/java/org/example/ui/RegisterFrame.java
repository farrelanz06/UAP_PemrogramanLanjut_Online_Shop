package org.example.ui;

import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {
        setTitle("UMM E-Commerce - Register");
        setSize(720, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ===== TITLE =====
        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(25, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        // ===== FORM CARD =====
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        card.setMaximumSize(new Dimension(360, 460));

        Dimension fieldSize = new Dimension(300, 32);

        JTextField txtNim = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtStore = new JTextField();
        JTextField txtPhone = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JPasswordField txtConfirm = new JPasswordField();

        for (JComponent c : new JComponent[]{
                txtNim, txtName, txtStore, txtPhone, txtPass, txtConfirm
        }) {
            c.setMaximumSize(fieldSize);
            c.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        // ===== ROLE =====
        JRadioButton rbBuyer = new JRadioButton("Buyer", true);
        JRadioButton rbSeller = new JRadioButton("Seller");

        ButtonGroup group = new ButtonGroup();
        group.add(rbBuyer);
        group.add(rbSeller);

        JPanel rolePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        rolePanel.setBackground(Color.WHITE);
        rolePanel.add(rbBuyer);
        rolePanel.add(rbSeller);

        // ===== SELLER PANEL =====
        JPanel sellerPanel = new JPanel();
        sellerPanel.setLayout(new BoxLayout(sellerPanel, BoxLayout.Y_AXIS));
        sellerPanel.setBackground(Color.WHITE);
        sellerPanel.setVisible(false);

        sellerPanel.add(centerLabel("Store Name"));
        sellerPanel.add(txtStore);
        sellerPanel.add(Box.createVerticalStrut(10));

        sellerPanel.add(centerLabel("Phone Number"));
        sellerPanel.add(txtPhone);

        // Toggle seller fields
        rbBuyer.addActionListener(e -> sellerPanel.setVisible(false));
        rbSeller.addActionListener(e -> sellerPanel.setVisible(true));

        // ===== ADD COMPONENTS =====
        card.add(centerLabel("NIM"));
        card.add(txtNim);
        card.add(Box.createVerticalStrut(12));

        card.add(centerLabel("Full Name"));
        card.add(txtName);
        card.add(Box.createVerticalStrut(12));

        card.add(sellerPanel);
        card.add(Box.createVerticalStrut(12));

        card.add(centerLabel("Password"));
        card.add(txtPass);
        card.add(Box.createVerticalStrut(12));

        card.add(centerLabel("Confirm Password"));
        card.add(txtConfirm);
        card.add(Box.createVerticalStrut(16));

        card.add(centerLabel("Account Type"));
        card.add(rolePanel);
        card.add(Box.createVerticalStrut(22));

        JButton btnRegister = new RoundedButton("REGISTER", 18);
        btnRegister.setBackground(Color.decode("#8c0101"));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setMaximumSize(new Dimension(300, 38));

        JButton btnBack = linkButton("Back to Login");

        card.add(btnRegister);
        card.add(Box.createVerticalStrut(10));
        card.add(btnBack);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        center.add(card);

        add(center, BorderLayout.CENTER);

        // ===== REGISTER LOGIC =====
        btnRegister.addActionListener(e -> {
            String nim = txtNim.getText().trim();
            String name = txtName.getText().trim();
            String store = txtStore.getText().trim();
            String phone = txtPhone.getText().trim();
            String pass = new String(txtPass.getPassword());
            String confirm = new String(txtConfirm.getPassword());
            String role = rbSeller.isSelected() ? "SELLER" : "BUYER";

            if (nim.isEmpty() || name.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                showError("All required fields must be filled");
                return;
            }

            if (!pass.equals(confirm)) {
                showError("Passwords do not match");
                return;
            }
            if (!nim.matches("\\d+")) {
                showError("NIM can only be numbers");
                return;
            }

            if (role.equals("SELLER")) {
                if (store.isEmpty()) {
                    showError("Store name is required for seller");
                    return;
                }
                if (phone.isEmpty()) {
                    showError("Phone number is required for seller");
                    return;
                }

                if (!phone.matches("\\d+")) {
                    showError("Phone numbers can only be numbers");
                    return;
                }
            }

            for (User u : UserJson.load()) {
                if (u.getNim() != null && u.getNim().equals(nim)) {
                    showError("User already exists");
                    return;
                }
            }


            UserJson.add(new User(nim, pass, name, role, store, phone));

            JOptionPane.showMessageDialog(
                    this,
                    "Registration successful!\nPlease login.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
            new LoginFrame();
        });

        btnBack.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ===== HELPERS =====
    private JLabel centerLabel(String text) {
        JLabel l = new JLabel(text);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private JButton linkButton(String text) {
        JButton b = new JButton(text);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setForeground(Color.GRAY);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        return b;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
