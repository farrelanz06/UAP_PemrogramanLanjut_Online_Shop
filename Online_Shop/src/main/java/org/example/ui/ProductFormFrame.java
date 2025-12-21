package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.ProductJson;

import javax.swing.*;
import java.awt.*;

public class ProductFormFrame extends JFrame {

    public ProductFormFrame(SellerDashboardFrame parent,
                            User seller, Product product) {

        setTitle(product == null ? "Add Product" : "Edit Product");
        setSize(400, 420);
        setLayout(new GridLayout(0, 1, 6, 6));
        setLocationRelativeTo(parent);

        JTextField txtName = new JTextField();
        JTextField txtPrice = new JTextField();
        JTextField txtStock = new JTextField();
        JTextField txtImage = new JTextField();
        JTextArea txtDesc = new JTextArea(3, 20);

        if (product != null) {
            txtName.setText(product.getName());
            txtName.setEnabled(false);
            txtPrice.setText(String.valueOf(product.getPrice()));
            txtStock.setText(String.valueOf(product.getStock()));
            txtImage.setText(product.getImage());
            txtDesc.setText(product.getDescription());
        }

        add(new JLabel("Product Name"));
        add(txtName);
        add(new JLabel("Price"));
        add(txtPrice);
        add(new JLabel("Stock"));
        add(txtStock);
        add(new JLabel("Image Path"));
        add(txtImage);
        add(new JLabel("Description"));
        add(new JScrollPane(txtDesc));

        JButton btnSave = new JButton("Save");
        add(btnSave);

        btnSave.addActionListener(e -> {
            Product p = new Product(
                    txtName.getText(),
                    txtDesc.getText(),
                    Integer.parseInt(txtPrice.getText()),
                    Integer.parseInt(txtStock.getText()),
                    seller.getStoreName(),
                    txtImage.getText()
            );

            if (product == null) {
                ProductJson.add(p);
            } else {
                ProductJson.update(p);
            }

            parent.loadProducts();
            dispose();
        });

        setVisible(true);
    }
}
