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

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        lblTotal = new JLabel();
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnCheckout = new RoundedButton("Checkout", 10);
        btnCheckout.setBackground(Color.decode("#2ECC71"));
        btnCheckout.setForeground(Color.WHITE);
        btnCheckout.addActionListener(e -> new PaymentCheckoutFrame(user));

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        bottom.add(lblTotal, BorderLayout.WEST);
        bottom.add(btnCheckout, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        loadCart();
        setVisible(true);
    }

    // ================= LOAD CART =================
    private void loadCart() {
        listPanel.removeAll();
        List<CartItem> items = CartJson.getUserCart(user.getNim());

        int total = 0;

        if (items.isEmpty()) {
            listPanel.add(new JLabel("Your cart is empty"));
        }

        for (CartItem c : items) {
            total += c.getSubtotal();
            listPanel.add(createItemRow(c));
        }

        lblTotal.setText("Total: " + format(total));
        listPanel.revalidate();
        listPanel.repaint();
    }

    // ================= ITEM ROW =================
    private JPanel createItemRow(CartItem c) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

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
        btnMinus.setBackground(Color.decode("#BDBDBD"));
        btnMinus.setForeground(Color.BLACK);
        JButton btnPlus = new RoundedButton("+", 10);
        btnPlus.setBackground(Color.decode("#BDBDBD"));
        btnPlus.setForeground(Color.BLACK);
        JLabel lblQty = new JLabel(String.valueOf(c.getQuantity()));
        JButton btnRemove = new RoundedButton("Remove",10);
        btnRemove.setBackground(Color.decode("#E53935"));
        btnRemove.setForeground(Color.WHITE);

        btnMinus.addActionListener(e -> {
            if (c.getQuantity() > 1) {
                CartJson.updateQuantity(
                        user.getNim(),
                        c.getProductName(),
                        c.getQuantity() - 1
                );
                loadCart();
            }
        });

        btnPlus.addActionListener(e -> {
            CartJson.updateQuantity(
                    user.getNim(),
                    c.getProductName(),
                    c.getQuantity() + 1
            );
            loadCart();
        });

        btnRemove.addActionListener(e -> {
            CartJson.removeItem(user.getNim(), c.getProductName());
            loadCart();
        });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        right.add(btnMinus);
        right.add(lblQty);
        right.add(btnPlus);
        right.add(btnRemove);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    // ================= CHECKOUT =================
    private void checkout() {
        List<CartItem> items = CartJson.getUserCart(user.getNim());

        if (user.getAddresses().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please add an address first");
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


        for (CartItem c : items) {

            // seller safety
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

            int deliveryFee =
                    DeliveryFeeUtil.calculate(addressText);

            String address = JOptionPane.showInputDialog(
                    this,
                    "Enter delivery address:"
            );

            if (address == null || address.isBlank()) {
                JOptionPane.showMessageDialog(this, "Address is required");
                return;
            }

            // create order
            OrderJson.add(new Order(
                    user.getNim(),
                    c.getProductName(),
                    c.getStore(),
                    c.getPrice(),
                    c.getQuantity(),
                    addressText,
                    deliveryFee
            ));



            // reduce stock
            ProductJson.reduceStock(
                    c.getProductName(),
                    c.getStore(),
                    c.getQuantity()
            );
        }

// clear cart
        CartJson.clearUserCart(user.getNim());
        JOptionPane.showMessageDialog(this, "Checkout successful!");
        dispose();

    }

    private String format(int value) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(value);
    }
}
