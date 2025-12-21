package org.example.ui;

import org.example.model.CartItem;
import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.CartJson;
import org.example.persistence.ProductJson;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class HomeFrame extends JFrame {

    private final User currentUser;
    private JPanel productPanel;

    public HomeFrame(User user) {
        this.currentUser = user;

        setTitle("UMM E-Commerce - Home");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ===================== NAVBAR =====================
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(Color.WHITE);
        navbar.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel("UMM E-Commerce");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JTextField txtSearch = new JTextField(20);
        txtSearch.setPreferredSize(new Dimension(220, 30));

        navbar.add(title, BorderLayout.WEST);
        navbar.add(txtSearch, BorderLayout.EAST);
        add(navbar, BorderLayout.NORTH);

        // ===================== PRODUCT AREA =====================
        productPanel = new JPanel(new GridLayout(0, 3, 25, 25));
        productPanel.setBackground(Color.decode("#f7f7f7"));
        productPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // ===================== BOTTOM BAR =====================
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setBackground(Color.decode("#f7f7f7"));
        bottomBar.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        JLabel lblUser = new JLabel(
                "Hello, " + currentUser.getNama() + " (" + currentUser.getRole() + ")"
        );
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnProfile = new RoundedButton("Profile", 10);
        btnProfile.setBackground(Color.decode("#555555"));
        btnProfile.setForeground(Color.WHITE);
        JButton btnLogout = new RoundedButton("Logout", 10);
        btnLogout.setBackground(Color.decode("#ff0a0a"));
        btnLogout.setForeground(Color.WHITE);
        JButton btnCart = new RoundedButton("Cart", 10);
        btnCart.setBackground(Color.decode("#F4C430"));
        btnCart.setForeground(Color.WHITE);

        btnProfile.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCart.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel rightBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBottom.setBackground(Color.decode("#f7f7f7"));
        rightBottom.add(btnCart);
        rightBottom.add(btnProfile);
        rightBottom.add(btnLogout);

        bottomBar.add(lblUser, BorderLayout.WEST);
        bottomBar.add(rightBottom, BorderLayout.EAST);
        add(bottomBar, BorderLayout.SOUTH);

        // ===================== LOAD PRODUCTS =====================
        loadProducts(ProductJson.load());

        // ===================== SEARCH =====================
        txtSearch.getDocument().addDocumentListener((SimpleDocumentListener) e -> {
            String keyword = txtSearch.getText().toLowerCase();
            List<Product> allProducts = ProductJson.load();

            List<Product> filtered = allProducts.stream()
                    .filter(p ->
                            p.getName().toLowerCase().contains(keyword)
                                    || p.getStore().toLowerCase().contains(keyword)
                    )
                    .toList();

            loadProducts(filtered);
        });

        // ===================== PROFILE =====================
        btnProfile.addActionListener(e -> {
            if ("SELLER".equals(currentUser.getRole())) {
                new SellerDashboardFrame(currentUser);
            } else {
                new BuyerProfileFrame(currentUser);
            }
        });

        // ===================== CART =====================
        btnCart.addActionListener(e -> new CartFrame(currentUser));

        // ===================== LOGOUT =====================
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ===================== RENDER PRODUCTS =====================
    private void loadProducts(List<Product> products) {
        productPanel.removeAll();

        if (products.isEmpty()) {
            JLabel empty = new JLabel("No products available");
            empty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            empty.setForeground(Color.GRAY);
            productPanel.add(empty);
        } else {
            for (Product p : products) {
                productPanel.add(createProductCard(p));
            }
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    // ===================== PRODUCT CARD =====================
    private JPanel createProductCard(Product p) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel lblImage = new JLabel();

        try {
            URL url = getClass().getResource(p.getImage());
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage()
                        .getScaledInstance(150, 120, Image.SCALE_SMOOTH);
                lblImage.setIcon(new ImageIcon(img));
            } else {
                lblImage.setText("No Image");
            }
        } catch (Exception e) {
            lblImage.setText("No Image");
        }


        JLabel lblName = new JLabel(p.getName());
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JLabel lblStore = new JLabel("Store: " + p.getStore());
        lblStore.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStore.setForeground(Color.GRAY);

        JLabel lblPrice = new JLabel(formatRupiah(p.getPrice()));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JButton btnBuy = new RoundedButton("ADD TO CART", 14);
        btnBuy.setBackground(Color.decode("#8c0101"));
        btnBuy.setForeground(Color.WHITE);
        btnBuy.setMaximumSize(new Dimension(160, 32));

        lblImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblStore.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblPrice.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBuy.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnBuy.addActionListener(e -> {

            // SELLER cannot add their own product
            if ("SELLER".equals(currentUser.getRole())
                    && p.getStore().equals(currentUser.getStoreName())) {

                JOptionPane.showMessageDialog(
                        this,
                        "You cannot add your own product to the cart",
                        "Not Allowed",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            CartJson.addToCart(new CartItem(
                    currentUser.getNim(),
                    p.getName(),
                    p.getPrice(),
                    p.getStore(),
                    p.getImage(),
                    1
            ));

            JOptionPane.showMessageDialog(this, "Added to cart");
        });

        card.add(lblImage);
        card.add(Box.createVerticalStrut(10));
        card.add(lblName);
        card.add(lblStore);
        card.add(Box.createVerticalStrut(6));
        card.add(lblPrice);
        card.add(Box.createVerticalStrut(10));
        card.add(btnBuy);
        card.add(Box.createVerticalGlue());

        return card;
    }

    // ===================== PRICE FORMAT =====================
    private String formatRupiah(int amount) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return nf.format(amount);
    }
}
