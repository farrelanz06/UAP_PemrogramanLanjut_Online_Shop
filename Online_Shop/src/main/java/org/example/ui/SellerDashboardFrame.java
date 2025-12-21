package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.ProductJson;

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

        JButton btnAddProduct = new JButton("Add Product");
        JButton btnChangeStore = new JButton("Change Store Name");
        JButton btnSalesHistory = new JButton("Sales History");
        JButton btnBuyHistory = new JButton("My Purchases");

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

        JLabel lblInfo = new JLabel(
                p.getName()
                        + " | Stock: " + p.getStock()
                        + " | " + format(p.getPrice())
        );

        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");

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

        row.add(lblInfo, BorderLayout.WEST);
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

            seller.setStoreName(newName);
            ProductJson.updateStoreName(oldName, newName);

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
