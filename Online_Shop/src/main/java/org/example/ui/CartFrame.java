package org.example.ui;

import org.example.model.CartItem;
import org.example.model.User;
import org.example.persistence.CartJson;
import org.example.persistence.ProductJson;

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
        setSize(820, 540);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCartList(), BorderLayout.CENTER);
        add(buildBottomBar(), BorderLayout.SOUTH);

        refreshCart();

        setVisible(true);
    }

    // =====================================================
    // HEADER
    // =====================================================
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel title = new JLabel("Shopping Cart");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        header.add(title, BorderLayout.WEST);
        return header;
    }

    // =====================================================
    // CART LIST
    // =====================================================
    private JScrollPane buildCartList() {
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    // =====================================================
    // BOTTOM BAR
    // =====================================================
    private JPanel buildBottomBar() {
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        lblTotal = new JLabel("Total: Rp 0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnCheckout = new RoundedButton("Checkout", 14);
        btnCheckout.setBackground(Color.decode("#2ECC71"));
        btnCheckout.setForeground(Color.WHITE);

        btnCheckout.addActionListener(e -> new PaymentCheckoutFrame(user));

        bottom.add(lblTotal, BorderLayout.WEST);
        bottom.add(btnCheckout, BorderLayout.EAST);
        return bottom;
    }

    // =====================================================
    // REFRESH CART
    // =====================================================
    private void refreshCart() {
        listPanel.removeAll();

        List<CartItem> items = CartJson.getUserCart(user.getNim());
        int total = 0;

        if (items.isEmpty()) {
            JLabel empty = new JLabel("Your cart is empty");
            empty.setForeground(Color.GRAY);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        } else {
            for (CartItem c : items) {
                listPanel.add(createCartRow(c));
                total += c.getSubtotal();
            }
        }

        lblTotal.setText("Total: " + format(total));

        listPanel.revalidate();
        listPanel.repaint();
    }

    // =====================================================
    // CREATE CART ROW
    // =====================================================
    private JPanel createCartRow(CartItem c) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        // ===== IMAGE =====
        JLabel lblImage = new JLabel();
        lblImage.setPreferredSize(new Dimension(60, 60));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(c.getImage()));
            Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImage.setText("No Image");
        }

        // ===== INFO =====
        JLabel lblInfo = new JLabel("<html><b>" + c.getProductName() + "</b><br>" +
                "Store: " + c.getStore() + "<br>" +
                format(c.getPrice()) + "</html>");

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
        JButton btnRemove = new RoundedButton("Remove", 10);
        btnRemove.setBackground(Color.decode("#E53935"));
        btnRemove.setForeground(Color.WHITE);

        btnMinus.addActionListener(e -> {
            if (c.getQuantity() > 1) {
                CartJson.updateQuantity(user.getNim(), c.getProductName(), c.getQuantity() - 1);
                refreshCart();
            }
        });

        btnPlus.addActionListener(e -> {
            int stock = ProductJson.getStock(c.getProductName(), c.getStore()); // ambil stok terbaru
            if (c.getQuantity() < stock) {
                CartJson.updateQuantity(user.getNim(), c.getProductName(), c.getQuantity() + 1);
                refreshCart();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Tidak dapat menambahkan stok melebihi jumlah yang tersedia. (" + stock + ")",
                        "Stock Limit",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });


        btnRemove.addActionListener(e -> {
            CartJson.removeItem(user.getNim(), c.getProductName());
            refreshCart();
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        controls.add(btnMinus);
        controls.add(lblQty);
        controls.add(btnPlus);
        controls.add(btnRemove);

        row.add(left, BorderLayout.CENTER);
        row.add(controls, BorderLayout.EAST);

        return row;
    }

    // =====================================================
    // FORMAT RUPIAH
    // =====================================================
    private String format(int value) {
        return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(value);
    }
}
