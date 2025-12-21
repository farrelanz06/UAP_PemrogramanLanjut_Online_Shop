package org.example.ui;

import org.example.model.Address;
import org.example.model.CartItem;
import org.example.model.Order;
import org.example.model.User;
import org.example.persistence.CartJson;
import org.example.persistence.OrderJson;
import org.example.persistence.ProductJson;
import org.example.util.DeliveryFeeUtil;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartFrame extends JFrame {

    private final User user;
    private JPanel listPanel;
    private JLabel lblTotal;

    public CartFrame(User user) {
        this.user = user;

        setTitle("My Cart");
        setSize(800, 520);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // ===== CART LIST =====
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        // ===== BOTTOM BAR =====
        lblTotal = new JLabel();
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnCheckout = new RoundedButton("Checkout", 12);
        btnCheckout.setBackground(Color.decode("#2ECC71"));
        btnCheckout.setForeground(Color.WHITE);
        btnCheckout.addActionListener(e -> checkout());

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        bottom.add(lblTotal, BorderLayout.WEST);
        bottom.add(btnCheckout, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        // 🔁 INITIAL LOAD
        refreshCart();

        setVisible(true);
    }

    // =========================================================
    // 🔁 AUTO REFRESH METHOD (SINGLE SOURCE OF TRUTH)
    // =========================================================
    private void refreshCart() {
        listPanel.removeAll();

        List<CartItem> items = CartJson.getUserCart(user.getNim());
        int total = 0;

        if (items.isEmpty()) {
            listPanel.add(new JLabel("Your cart is empty"));
        } else {
            for (CartItem c : items) {
                listPanel.add(createItemRow(c));
                total += c.getSubtotal();
            }
        }

        lblTotal.setText("Total: " + format(total));

        listPanel.revalidate();
        listPanel.repaint();
    }

    // =========================================================
    // 🧾 CART ITEM ROW
    // =========================================================
    private JPanel createItemRow(CartItem c) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== IMAGE =====
        JLabel lblImage = new JLabel();
        lblImage.setPreferredSize(new Dimension(60, 60));

        try {
            ImageIcon icon = new ImageIcon(
                    getClass().getResource(c.getImage())
            );
            Image img = icon.getImage()
                    .getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImage.setText("No Image");
        }

        // ===== INFO =====
        JLabel lblInfo = new JLabel(
                "<html><b>" + c.getProductName() + "</b><br>" +
                        c.getStore() + "<br>" +
                        format(c.getPrice()) + "</html>"
        );

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.add(lblImage);
        left.add(lblInfo);

        // ===== CONTROLS =====
        JButton btnMinus = new RoundedButton("-", 10);
        JButton btnPlus = new RoundedButton("+", 10);
        JButton btnRemove = new RoundedButton("Remove", 10);

        btnMinus.setBackground(Color.decode("#BDBDBD"));
        btnPlus.setBackground(Color.decode("#BDBDBD"));
        btnRemove.setBackground(Color.decode("#E53935"));

        btnMinus.setForeground(Color.BLACK);
        btnPlus.setForeground(Color.BLACK);
        btnRemove.setForeground(Color.WHITE);

        JLabel lblQty = new JLabel(String.valueOf(c.getQuantity()));

        btnMinus.addActionListener(e -> {
            if (c.getQuantity() > 1) {
                CartJson.updateQuantity(
                        user.getNim(),
                        c.getProductName(),
                        c.getQuantity() - 1
                );
                refreshCart();
            }
        });

        btnPlus.addActionListener(e -> {
            CartJson.updateQuantity(
                    user.getNim(),
                    c.getProductName(),
                    c.getQuantity() + 1
            );
            refreshCart();
        });

        btnRemove.addActionListener(e -> {
            CartJson.removeItem(user.getNim(), c.getProductName());
            refreshCart();
        });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        right.add(btnMinus);
        right.add(lblQty);
        right.add(btnPlus);
        right.add(btnRemove);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    // =========================================================
    // 💳 CHECKOUT LOGIC
    // =========================================================
    private void checkout() {
        List<CartItem> items = CartJson.getUserCart(user.getNim());

        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty");
            return;
        }

        if (user.getAddresses().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add an address first");
            return;
        }

        Address selected = (Address) JOptionPane.showInputDialog(
                this,
                "Select delivery address:",
                "Address",
                JOptionPane.PLAIN_MESSAGE,
                null,
                user.getAddresses().toArray(),
                user.getAddresses().get(0)
        );

        if (selected == null) return;

        String addressText = selected.getFullAddress();
        int deliveryFee = DeliveryFeeUtil.calculate(addressText);

        for (CartItem c : items) {

            // 🚫 seller cannot buy own product
            if ("SELLER".equals(user.getRole())
                    && c.getStore().equals(user.getStoreName())) {

                JOptionPane.showMessageDialog(
                        this,
                        "Checkout blocked: your own product detected",
                        "Checkout Failed",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            OrderJson.add(new Order(
                    user.getNim(),
                    c.getProductName(),
                    c.getStore(),
                    c.getPrice(),
                    c.getQuantity(),
                    addressText,
                    deliveryFee
            ));

            ProductJson.reduceStock(
                    c.getProductName(),
                    c.getStore(),
                    c.getQuantity()
            );
        }

        CartJson.clearUserCart(user.getNim());

        JOptionPane.showMessageDialog(this, "Checkout successful!");
        dispose();
    }

    // =========================================================
    // 💰 FORMAT
    // =========================================================
    private String format(int value) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(value);
    }
}
