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

        JPanel rightTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightTop.add(btnBuyHistory);
        rightTop.add(btnSalesHistory);
        rightTop.add(btnAddProduct);
        rightTop.add(btnChangeStore);

        btnSalesHistory.addActionListener(e ->
                new SellerOrderHistoryFrame(seller)
        );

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
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JLabel lblImage = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(p.getImage()));
            Image img = icon.getImage()
                    .getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblImage.setText("No Image");
        }

        JLabel lblInfo = new JLabel(
                "<html><b>" + p.getName() + "</b><br>" +
                        "Stock: " + p.getStock() + "<br>" +
                        format(p.getPrice()) + "</html>"
        );

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        left.add(lblImage);
        left.add(lblInfo);

        JButton btnEdit = new RoundedButton("Edit", 10);
        btnEdit.setBackground(Color.decode("#2196F3"));
        btnEdit.setForeground(Color.WHITE);
        JButton btnDelete = new RoundedButton("Delete", 10);
        btnDelete.setBackground(Color.decode("#F44336"));
        btnDelete.setForeground(Color.WHITE);

        btnEdit.addActionListener(e ->
                new ProductFormFrame(this, seller, p)
        );

        btnDelete.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete this product?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                ProductJson.delete(p.getName(), seller.getStoreName());
                loadProducts();
            }
        });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        right.add(btnEdit);
        right.add(btnDelete);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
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
