package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.ProductJson;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

        // ===================== PRODUCT GRID =====================
        productPanel = new JPanel(new GridLayout(0, 3, 25, 25));
        productPanel.setBackground(Color.decode("#f7f7f7"));
        productPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // ===================== FOOTER =====================
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.decode("#f7f7f7"));
        footer.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        JLabel lblUser = new JLabel(
                "Hello, " + currentUser.getNama() + " (" + currentUser.getRole() + ")"
        );

        JButton btnProfile = new RoundedButton("Profile", 10);
        JButton btnCart = new RoundedButton("Cart", 10);
        JButton btnLogout = new RoundedButton("Logout", 10);

        btnProfile.setBackground(Color.decode("#555555"));
        btnCart.setBackground(Color.decode("#F4C430"));
        btnLogout.setBackground(Color.decode("#ff0a0a"));

        btnProfile.setForeground(Color.WHITE);
        btnCart.setForeground(Color.WHITE);
        btnLogout.setForeground(Color.WHITE);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setBackground(Color.decode("#f7f7f7"));
        right.add(btnCart);
        right.add(btnProfile);
        right.add(btnLogout);

        footer.add(lblUser, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        // ===================== LOAD PRODUCTS =====================
        loadProducts(ProductJson.load());

        // ===================== SEARCH =====================
        txtSearch.getDocument().addDocumentListener((SimpleDocumentListener) e -> {
            String keyword = txtSearch.getText().toLowerCase();
            List<Product> filtered = ProductJson.load().stream()
                    .filter(p -> (p.getName().toLowerCase().contains(keyword)
                            || p.getStore().toLowerCase().contains(keyword))
                            && p.getStock() > 0) // tambahkan filter stok
                    .toList();


            loadProducts(filtered);
        });

        // ===================== ACTIONS =====================
        btnProfile.addActionListener(e -> {
            if ("SELLER".equals(currentUser.getRole())) {
                new SellerDashboardFrame(currentUser);
            } else {
                new BuyerProfileFrame(currentUser);
            }
        });

        btnCart.addActionListener(e -> new CartFrame(currentUser));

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

        // filter stok > 0
        List<Product> available = products.stream()
                .filter(p -> p.getStock() > 0)
                .toList();

        if (available.isEmpty()) {
            JLabel empty = new JLabel("No products available");
            empty.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            empty.setForeground(Color.GRAY);
            productPanel.add(empty);
        } else {
            for (Product p : available) {
                productPanel.add(createProductCard(p));
            }
        }

        productPanel.revalidate();
        productPanel.repaint();
    }


    // ===================== PRODUCT CARD (CLICKABLE) =====================
    private JPanel createProductCard(Product p) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblImage = new JLabel();
        lblImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        try {
            URL url = getClass().getResource(p.getImage());
            if (url != null) {
                Image img = new ImageIcon(url).getImage()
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
        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblStore = new JLabel("Store: " + p.getStore());
        lblStore.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStore.setForeground(Color.GRAY);
        lblStore.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblPrice = new JLabel(formatRupiah(p.getPrice()));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPrice.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(lblImage);
        card.add(Box.createVerticalStrut(10));
        card.add(lblName);
        card.add(lblStore);
        card.add(Box.createVerticalStrut(6));
        card.add(lblPrice);
        card.add(Box.createVerticalGlue());

        // 👉 CLICK CARD → PRODUCT DETAIL PAGE
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new ProductDetailFrame(currentUser, p);
            }
        });

        return card;
    }

    // ===================== PRICE FORMAT =====================
    private String formatRupiah(int amount) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(amount);
    }
}
