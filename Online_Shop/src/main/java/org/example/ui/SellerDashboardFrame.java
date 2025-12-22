package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.ProductJson;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class SellerDashboardFrame extends JFrame {

    private final User seller;
    private JPanel productPanel;

    public SellerDashboardFrame(User seller) {
        this.seller = seller;

        setTitle("Seller Dashboard");
        setSize(1000, 650);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ================= TOP BAR =================
        JLabel lblTitle = new JLabel("Store: " + seller.getStoreName());
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JButton btnAddProduct = new RoundedButton("Add Product",10);
        btnAddProduct.setBackground(Color.decode("#4CAF50"));
        btnAddProduct.setForeground(Color.WHITE);
        JButton btnChangeStore = new RoundedButton("Change Store Name",10);
        btnChangeStore.setBackground(Color.decode("#607D8B"));
        btnChangeStore.setForeground(Color.WHITE);
        JButton btnSalesHistory = new RoundedButton("Sales History",10);
        btnSalesHistory.setBackground(Color.decode("#910733"));
        btnSalesHistory.setForeground(Color.WHITE);
        JButton btnBuyHistory = new RoundedButton("My Purchases", 10);
        btnBuyHistory.setBackground(Color.decode("#009688"));
        btnBuyHistory.setForeground(Color.WHITE);
        JButton btnManageAddress = new RoundedButton("Manage Addresses", 10);
        btnManageAddress.setBackground(Color.decode("#FF9800"));
        btnManageAddress.setForeground(Color.WHITE);

        JPanel rightTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightTop.add(btnBuyHistory);
        rightTop.add(btnSalesHistory);
        rightTop.add(btnAddProduct);
        rightTop.add(btnChangeStore);
        rightTop.add(btnManageAddress);

        btnBuyHistory.addActionListener(e ->
                new BuyerOrderHistoryFrame(seller)
        );


        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        top.add(lblTitle, BorderLayout.WEST);
        top.add(rightTop, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        // ================= PRODUCT LIST =================
        productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(productPanel);
        add(scrollPane, BorderLayout.CENTER);

        loadProducts();

        // ================= ACTIONS =================
        btnAddProduct.addActionListener(e ->
                new ProductFormFrame(this, seller, null)
        );

        btnChangeStore.addActionListener(e ->
                changeStoreName()
        );

        btnSalesHistory.addActionListener(e ->
                new SellerOrderHistoryFrame(seller)
        );

        btnManageAddress.addActionListener(e -> new SellerAddressFrame(seller));

        setVisible(true);
    }

    // ================= LOAD PRODUCTS =================
    public void loadProducts() {
        productPanel.removeAll();
        List<Product> products = ProductJson.getByStore(seller.getStoreName());

        if (products.isEmpty()) {
            JLabel empty = new JLabel("No products yet");
            empty.setForeground(Color.GRAY);
            productPanel.add(empty);
        } else {
            for (Product p : products) {
                productPanel.add(createRow(p));
            }
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    // ================= PRODUCT ROW =================
    private JPanel createRow(Product p) {

        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        row.setBackground(Color.WHITE);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140)); // 🔥 FIX HEIGHT

        // ===== LEFT (IMAGE) =====
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(100, 100));

        try {
            Image img = new ImageIcon(
                    getClass().getResource(p.getImage())
            ).getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            imgLabel.setText("No Image");
        }

        // ===== CENTER (INFO) =====
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBackground(Color.WHITE);

        JLabel lblName = new JLabel(p.getName());
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JLabel lblMeta = new JLabel(
                "Stock: " + p.getStock() + " | " + format(p.getPrice())
        );
        lblMeta.setForeground(Color.GRAY);

        JTextArea txtDesc = new JTextArea(
                p.getDescription() == null || p.getDescription().isBlank()
                        ? "(No description)"
                        : p.getDescription()
        );
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setEditable(false);
        txtDesc.setOpaque(false);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDesc.setForeground(Color.DARK_GRAY);
        txtDesc.setRows(2);                         // 🔥 LIMIT ROWS
        txtDesc.setMaximumSize(new Dimension(600, 40)); // 🔥 LIMIT HEIGHT

        info.add(lblName);
        info.add(Box.createVerticalStrut(3));
        info.add(lblMeta);
        info.add(Box.createVerticalStrut(5));
        info.add(txtDesc);

        // ===== RIGHT (ACTIONS) =====
        JButton btnEdit = new RoundedButton("Edit",10);
        btnEdit.setBackground(Color.decode("#09bfdb"));
        btnEdit.setForeground(Color.WHITE);
        JButton btnDelete = new RoundedButton("Delete", 10);
        btnDelete.setBackground(Color.decode("#db0c09"));
        btnDelete.setForeground(Color.WHITE);

        btnEdit.addActionListener(e ->
                new ProductFormFrame(this, seller, p)
        );

        btnDelete.addActionListener(e -> {
            ProductJson.delete(p.getName(), seller.getStoreName());
            loadProducts();
        });

        JPanel actions = new JPanel(new GridLayout(2, 1, 0, 5));
        actions.setBackground(Color.WHITE);
        actions.add(btnEdit);
        actions.add(btnDelete);

        // ===== ASSEMBLE =====
        row.add(imgLabel, BorderLayout.WEST);
        row.add(info, BorderLayout.CENTER);
        row.add(actions, BorderLayout.EAST);

        return row;
    }


    // ================= CHANGE STORE NAME =================
    private void changeStoreName() {

        String newName = JOptionPane.showInputDialog(
                this,
                "Enter new store name:",
                seller.getStoreName()
        );

        if (newName != null && !newName.isBlank()) {

            String oldName = seller.getStoreName();

            // update object
            seller.setStoreName(newName);

            // update products
            ProductJson.updateStoreName(oldName, newName);

            // update user JSON
            UserJson.update(seller);

            JOptionPane.showMessageDialog(this, "Store name updated");

            dispose();
            new SellerDashboardFrame(seller);
        }
    }


    // ================= PRICE FORMAT =================
    private String format(int value) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(value);
    }
}
