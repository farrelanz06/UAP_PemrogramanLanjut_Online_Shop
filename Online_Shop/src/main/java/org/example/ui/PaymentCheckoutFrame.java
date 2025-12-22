package org.example.ui;

import org.example.model.CartItem;
import org.example.model.Order;
import org.example.model.User;
import org.example.model.Address;
import org.example.persistence.CartJson;
import org.example.persistence.OrderJson;
import org.example.persistence.ProductJson;
import org.example.persistence.UserJson;
import org.example.util.DeliveryFeeUtil;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PaymentCheckoutFrame extends JFrame {

    private final User user;
    private JPanel listPanel;
    private JLabel lblTotal;

    public PaymentCheckoutFrame(User user) {
        this.user = user;

        setTitle("Checkout");
        setSize(700, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        lblTotal = new JLabel();
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnBayar = new RoundedButton("BAYAR", 16);
        btnBayar.setBackground(Color.decode("#8c0101"));
        btnBayar.setForeground(Color.WHITE);
        btnBayar.addActionListener(e -> prosesBayar());

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        bottom.add(lblTotal, BorderLayout.WEST);
        bottom.add(btnBayar, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        loadCart();
        setVisible(true);
    }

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
            listPanel.add(Box.createVerticalStrut(10));
        }

        lblTotal.setText("Total: " + format(total));
        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createItemRow(CartItem c) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        row.setBackground(Color.WHITE);

        JLabel lblImage = new JLabel();
        lblImage.setPreferredSize(new Dimension(80, 80));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(c.getImage()));
            Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImage.setText("No Image");
        }

        JLabel lblInfo = new JLabel(
                "<html><b>" + c.getProductName() + "</b><br>" +
                        c.getStore() + "<br>" +
                        format(c.getPrice()) + " x " + c.getQuantity() + "</html>"
        );

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        left.setBackground(Color.WHITE);
        left.add(lblImage);
        left.add(lblInfo);

        row.add(left, BorderLayout.CENTER);
        return row;
    }

    private void prosesBayar() {
        List<CartItem> items = CartJson.getUserCart(user.getNim());
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty");
            return;
        }

        // Cek apakah ada produk milik seller sendiri
        if ("SELLER".equals(user.getRole())) {
            boolean hasOwnProduct = items.stream()
                    .anyMatch(c -> c.getStore().equals(user.getStoreName()));
            if (hasOwnProduct) {
                JOptionPane.showMessageDialog(this,
                        "Checkout diblokir: produk Anda sendiri terdeteksi",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (user.getAddresses().isEmpty()) {
            // Tambahkan input alamat baru jika kosong
            JTextField txtLabel = new JTextField();
            JTextField txtAddress = new JTextField();
            JPanel addressPanel = new JPanel(new GridLayout(0, 1, 5, 5));
            addressPanel.add(new JLabel("Label Address (Home, Office, etc):"));
            addressPanel.add(txtLabel);
            addressPanel.add(new JLabel("Full Address:"));
            addressPanel.add(txtAddress);

            int res = JOptionPane.showConfirmDialog(
                    this,
                    addressPanel,
                    "Add New Address",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (res != JOptionPane.OK_OPTION) return;

            String label = txtLabel.getText().trim();
            String full = txtAddress.getText().trim();

            if (label.isEmpty() || full.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Address label and full address cannot be empty",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // simpan alamat baru ke user dan update ke JSON agar permanen
            user.getAddresses().add(new Address(label, full));
            UserJson.update(user); // <-- tambah ini
        }


        // Pilih alamat
        Address selected = (Address) JOptionPane.showInputDialog(
                this,
                "Pilih alamat pengiriman:",
                "Alamat Pengiriman",
                JOptionPane.PLAIN_MESSAGE,
                null,
                user.getAddresses().toArray(),
                user.getAddresses().get(0)
        );
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Pembayaran dibatalkan");
            return;
        }
        String addressText = selected.getFullAddress();

        // Hitung subtotal dan delivery fee
        int subtotal = items.stream().mapToInt(CartItem::getSubtotal).sum();
        int deliveryFee = DeliveryFeeUtil.calculate(addressText);
        int totalBayar = subtotal + deliveryFee;

        // Tampilkan total ke user
        lblTotal.setText("Total: " + format(subtotal) +
                " + Ongkir: " + format(deliveryFee) +
                " = " + format(totalBayar));

        // Input nominal bayar
        JTextField txtBayar = new JTextField();
        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Masukkan nominal pembayaran (Rp):"));
        panel.add(txtBayar);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Pembayaran", JOptionPane.OK_CANCEL_OPTION
        );
        if (result != JOptionPane.OK_OPTION){
            JOptionPane.showMessageDialog(this, "Pembayaran dibatalkan");
            return;
        }

        int bayar;
        try {
            bayar = Integer.parseInt(txtBayar.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nominal tidak valid");
            return;
        }

        if (bayar < totalBayar) {
            JOptionPane.showMessageDialog(this, "Uang Tidak Cukup!");
            return;
        }

        // Simpan order & reduce stock
        for (CartItem c : items) {
            int fee = DeliveryFeeUtil.calculate(addressText); // bisa sama untuk semua item
            OrderJson.add(new Order(
                    user.getNim(),
                    c.getProductName(),
                    c.getStore(),
                    c.getPrice(),
                    c.getQuantity(),
                    addressText,
                    fee
            ));
            ProductJson.reduceStock(c.getProductName(), c.getStore(), c.getQuantity());
        }

        CartJson.clearUserCart(user.getNim());

        JOptionPane.showMessageDialog(this,
                "Pembayaran Berhasil!\nKembalian: " + format(bayar - totalBayar));
        dispose();
    }


    private String format(int value) {
        return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(value);
    }
}
