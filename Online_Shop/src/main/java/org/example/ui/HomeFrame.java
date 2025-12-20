package org.example.ui;

import org.example.model.User;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomeFrame extends JFrame {

    private JPanel productPanel;
    private List<Product> allProducts = new ArrayList<>();
    private User currentUser;

    public HomeFrame(User user) {
        this.currentUser = user;

        setTitle("UMM E-Commerce - Home");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // ===== NAVBAR =====
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(Color.WHITE);
        navbar.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        // Logo + title (LEFT)
        JLabel title = new JLabel("UMM E-Commerce");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        navbar.add(title, BorderLayout.WEST);

        // Search bar (RIGHT)
        JTextField txtSearch = new JTextField(20);
        txtSearch.setPreferredSize(new Dimension(220, 30));
        txtSearch.putClientProperty("JTextField.placeholderText", "Search products or stores");

        navbar.add(txtSearch, BorderLayout.EAST);

        add(navbar, BorderLayout.NORTH);

        // ===== PROFILE BAR =====
        JPanel profileBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        profileBar.setBackground(Color.decode("#f7f7f7"));
        profileBar.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        JButton btnProfile = new JButton("Profile");
        btnProfile.setCursor(new Cursor(Cursor.HAND_CURSOR));

        profileBar.add(new JLabel("Hello, " + currentUser.getNama()));
        profileBar.add(btnProfile);

        add(profileBar, BorderLayout.SOUTH);

        // ===== PRODUCT GRID =====
        productPanel = new JPanel(new GridLayout(0, 3, 25, 25));
        productPanel.setBackground(Color.decode("#f7f7f7"));
        productPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);

        // ===== DATA =====
        seedProducts();
        refreshProducts(allProducts);

        // ===== SEARCH LOGIC =====
        txtSearch.getDocument().addDocumentListener((SimpleDocumentListener) e -> {
            String keyword = txtSearch.getText().toLowerCase();
            List<Product> filtered = new ArrayList<>();

            for (Product p : allProducts) {
                if (p.name.toLowerCase().contains(keyword)
                        || p.store.toLowerCase().contains(keyword)) {
                    filtered.add(p);
                }
            }
            refreshProducts(filtered);
        });

        // ===== PROFILE LOGIC =====
        btnProfile.addActionListener(e -> {
            if (currentUser.getRole().equals("SELLER")) {
                new SellerDashboardFrame(currentUser);
            } else {
                new BuyerProfileFrame(currentUser);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // =====================================================
    // PRODUCT CARD (LEFT ALIGNED, CLEAN)
    // =====================================================
    private JPanel createProductCard(Product p) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        ImageIcon icon = new ImageIcon(getClass().getResource(p.image));
        Image img = icon.getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH);
        JLabel lblImage = new JLabel(new ImageIcon(img));

        JLabel lblName = new JLabel(p.name);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JLabel lblStore = new JLabel("Store: " + p.store);
        lblStore.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStore.setForeground(Color.GRAY);

        JLabel lblPrice = new JLabel(formatRupiah(p.price));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JButton btnBuy = new RoundedButton("BUY", 14);
        btnBuy.setBackground(Color.decode("#8c0101"));
        btnBuy.setForeground(Color.WHITE);
        btnBuy.setMaximumSize(new Dimension(140, 32));

        btnBuy.addActionListener(e ->
                new CheckoutFrame(currentUser, p.name, p.price, p.image)
        );

        card.add(lblImage);
        card.add(Box.createVerticalStrut(10));
        card.add(lblName);
        card.add(lblStore);
        card.add(Box.createVerticalStrut(6));
        card.add(lblPrice);
        card.add(Box.createVerticalStrut(10));
        card.add(btnBuy);

        return card;
    }

    // =====================================================
    // HELPERS
    // =====================================================
    private void refreshProducts(List<Product> products) {
        productPanel.removeAll();
        for (Product p : products) {
            productPanel.add(createProductCard(p));
        }
        productPanel.revalidate();
        productPanel.repaint();
    }

    private void seedProducts() {
        allProducts.add(new Product("Asus Vivobook", 7500000, "Tech Store", "/images/Asus Vivobook.png"));
        allProducts.add(new Product("Logitech Superlight Mouse", 2700000, "Gaming Hub", "/images/Logitech Mouse.png"));
        allProducts.add(new Product("Keyboard Mechanical", 450000, "Gaming Hub", "/images/Keyboard Mechanical.png"));
        allProducts.add(new Product("Tangzu Xuan Nv", 1700000, "Audio Store", "/images/Tangzu Xuan Nv.png"));
        allProducts.add(new Product("Kefine Klean", 800000, "Audio Store", "/images/Kefine Klean.png"));
        allProducts.add(new Product("RAM 16 GB", 1000000, "Tech Store", "/images/RAM 16 Gb.png"));
    }

    private String formatRupiah(int amount) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return nf.format(amount);
    }

    // =====================================================
    // INNER PRODUCT MODEL (SIMPLE & SAFE)
    // =====================================================
    private static class Product {
        String name;
        int price;
        String store;
        String image;

        Product(String name, int price, String store, String image) {
            this.name = name;
            this.price = price;
            this.store = store;
            this.image = image;
        }
    }
}
