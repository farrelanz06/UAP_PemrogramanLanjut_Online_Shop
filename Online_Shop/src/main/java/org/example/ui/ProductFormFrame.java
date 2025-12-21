package org.example.ui;

import org.example.model.Product;
import org.example.model.User;
import org.example.persistence.ProductJson;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ProductFormFrame extends JFrame {

    public ProductFormFrame(SellerDashboardFrame parent,
                            User seller, Product product) {

        setTitle(product == null ? "Add Product" : "Edit Product");
        setSize(400, 460);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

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

        form.add(new JLabel("Product Name"));
        form.add(txtName);
        form.add(new JLabel("Price"));
        form.add(txtPrice);
        form.add(new JLabel("Stock"));
        form.add(txtStock);
        form.add(new JLabel("Image Path"));
        form.add(txtImage);
        form.add(new JLabel("Description"));
        form.add(new JScrollPane(txtDesc));

        JButton btnSave = new RoundedButton("Save", 10);
        btnSave.setBackground(Color.decode("#4CAF50"));
        btnSave.setForeground(Color.WHITE);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.add(btnSave);

        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> {
            try {
                int price = Integer.parseInt(txtPrice.getText());
                int stock = Integer.parseInt(txtStock.getText());

                String imagePath = txtImage.getText();

                boolean existsInResource = getClass().getResource(imagePath) != null;

                boolean existsInFile = new File(imagePath).exists();

                if (!existsInResource && !existsInFile) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Image not found.\nUse either a resource path (/images/filename.png) or a full local path",
                            "Image Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                Product p = new Product(
                        txtName.getText(),
                        txtDesc.getText(),
                        price,
                        stock,
                        seller.getStoreName(),
                        imagePath
                );

                if (product == null) {
                    ProductJson.add(p);
                } else {
                    ProductJson.update(p);
                }

                parent.loadProducts();
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Price and Stock must be numbers",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        setVisible(true);
    }
}

