package org.example.ui;

import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.List;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("UMM E-Commerce");
        setSize(720, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ===== TOP AREA =====
        URL logoUrl = getClass().getResource(
                "/images/Logo-UMM-Text-Universitas-Color-1-2048x438.png"
        );

        ImageIcon logoIcon;
        if (logoUrl != null) {
            logoIcon = new ImageIcon(logoUrl);
        } else {
            logoIcon = new ImageIcon(); // empty fallback
        }

        Image logoImg = logoIcon.getImage().getScaledInstance(220, 45, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImg));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel appTitle = new JLabel("UMM E-Commerce");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 35));
        appTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.WHITE);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        topPanel.add(logoLabel);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(appTitle);

        add(topPanel, BorderLayout.NORTH);

        // ===== FORM CARD =====
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        card.setMaximumSize(new Dimension(360, 260));

        JLabel loginTitle = new JLabel("Login");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNim = new JLabel("NIM");
        JLabel lblPass = new JLabel("Password");

        lblNim.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField txtNim = new JTextField();
        JPasswordField txtPass = new JPasswordField();

        Dimension fieldSize = new Dimension(300, 32);
        txtNim.setMaximumSize(fieldSize);
        txtPass.setMaximumSize(fieldSize);

        txtNim.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(loginTitle);
        card.add(Box.createVerticalStrut(20));
        card.add(lblNim);
        card.add(Box.createVerticalStrut(4));
        card.add(txtNim);
        card.add(Box.createVerticalStrut(14));
        card.add(lblPass);
        card.add(Box.createVerticalStrut(4));
        card.add(txtPass);
        card.add(Box.createVerticalStrut(22));

        // ===== BUTTONS =====
        JButton btnLogin = new RoundedButton("LOGIN", 18);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnLogin.setBackground(Color.decode("#8c0101"));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(300, 38));

        JButton btnRegister = new JButton("Register new account");
        btnRegister.setBorderPainted(false);
        btnRegister.setContentAreaFilled(false);
        btnRegister.setForeground(Color.GRAY);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));

        card.add(btnLogin);
        card.add(Box.createVerticalStrut(10));
        card.add(btnRegister);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(card);

        add(centerPanel, BorderLayout.CENTER);

        // ===== LOGIN LOGIC =====
        btnLogin.addActionListener(e -> {
            String nim = txtNim.getText().trim();
            String pass = new String(txtPass.getPassword());

            if (nim.length() > 20) {
                showError("NIM terlalu panjang");
                return;
            }
            if (pass.length() > 30) {
                showError("Password terlalu panjang");
                return;
            }

            List<User> users = UserJson.load();
            for (User u : users) {
                if (u.getNim().equals(nim) && u.getPassword().equals(pass)) {
                    new HomeFrame(u);
                    dispose();
                    return;
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid NIM or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        });

        // ===== REGISTER LOGIC =====
        btnRegister.addActionListener(e -> {
            dispose();
            new RegisterFrame();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

}
