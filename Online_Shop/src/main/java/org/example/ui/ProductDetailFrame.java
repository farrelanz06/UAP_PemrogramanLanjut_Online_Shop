package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.model.CartItem;
import org.example.persistence.CartJson;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.text.NumberFormat;
import java.util.Locale;

public class ProductDetailFrame extends JFrame {

    public ProductDetailFrame(User user, Product product) {

        setTitle(product.getName());
        setSize(640, 520);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ================= IMAGE =================
        JLabel lblImage = new JLabel();
        lblImage.setHorizontalAlignment(SwingConstants.CENTER);
        lblImage.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        try {
            URL url = getClass().getResource(product.getImage());
            if (url != null) {
                Image img = new ImageIcon(url).getImage()
                        .getScaledInstance(300, 220, Image.SCALE_SMOOTH);
                lblImage.setIcon(new ImageIcon(img));
            } else {
                lblImage.setText("No Image");
            }
        } catch (Exception e) {
            lblImage.setText("No Image");
        }

        add(lblImage, BorderLayout.NORTH);

        // ================= INFO =================
        JLabel lblName = new JLabel(product.getName());
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JLabel lblStore = new JLabel("Store: " + product.getStore());
        lblStore.setForeground(Color.GRAY);

        JLabel lblPrice = new JLabel(format(product.getPrice()));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPrice.setForeground(Color.decode("#8c0101"));

        JPanel infoTop = new JPanel();
        infoTop.setLayout(new BoxLayout(infoTop, BoxLayout.Y_AXIS));
        infoTop.add(lblName);
        infoTop.add(Box.createVerticalStrut(5));
        infoTop.add(lblStore);
        infoTop.add(Box.createVerticalStrut(10));
        infoTop.add(lblPrice);

        // ================= DESCRIPTION =================
        JLabel lblDescTitle = new JLabel("Description");
        lblDescTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextArea txtDesc = new JTextArea(
                product.getDescription() == null || product.getDescription().isBlank()
                        ? "No description available."
                        : product.getDescription()
        );
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setEditable(false);
        txtDesc.setOpaque(false);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtDesc.setForeground(Color.DARK_GRAY);
        txtDesc.setRows(4); // 👈 LIMIT HEIGHT

        JScrollPane descScroll = new JScrollPane(txtDesc);
        descScroll.setBorder(null);
        descScroll.setPreferredSize(new Dimension(560, 90));
        descScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        center.add(infoTop);
        center.add(Box.createVerticalStrut(15));
        center.add(lblDescTitle);
        center.add(Box.createVerticalStrut(5));
        center.add(descScroll);

        add(center, BorderLayout.CENTER);

        // ================= ACTIONS =================
        JButton btnBack = new RoundedButton("Back", 10);
        btnBack.setBackground(Color.decode("#cc7700"));
        btnBack.setForeground(Color.WHITE);

        JButton btnAddCart = new RoundedButton("ADD TO CART", 10);
        btnAddCart.setBackground(Color.decode("#8c0101"));
        btnAddCart.setForeground(Color.WHITE);

        btnAddCart.addActionListener(e -> {

            // seller cannot buy own product
            if ("SELLER".equals(user.getRole())
                    && product.getStore().equals(user.getStoreName())) {

                JOptionPane.showMessageDialog(
                        this,
                        "You cannot buy your own product",
                        "Not Allowed",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            CartJson.addToCart(new CartItem(
                    user.getNim(),
                    product.getName(),
                    product.getStore(),
                    product.getPrice(),
                    1,
                    product.getImage()
            ));

            JOptionPane.showMessageDialog(this, "Added to cart");
        });

        btnBack.addActionListener(e -> dispose());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottom.add(btnBack);
        bottom.add(btnAddCart);

        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= PRICE FORMAT =================
    private String format(int value) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(value);
    }
}
