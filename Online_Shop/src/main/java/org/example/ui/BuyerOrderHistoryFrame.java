package org.example.ui;

import org.example.model.Order;
import org.example.model.User;
import org.example.persistence.OrderJson;
import org.example.persistence.ProductJson;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BuyerOrderHistoryFrame extends JFrame {

    private User user;
    private JPanel listPanel;

    public BuyerOrderHistoryFrame(User user) {
        this.user = user;

        setTitle("My Orders");
        setSize(700, 450);
        setLocationRelativeTo(null);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        add(new JScrollPane(listPanel));

        loadOrders();
        setVisible(true);
    }

    private void loadOrders() {
        listPanel.removeAll();
        List<Order> orders = OrderJson.getByBuyer(user.getNim());

        if (orders.isEmpty()) {
            listPanel.add(new JLabel("No orders yet"));
        }

        for (Order o : orders) {
            listPanel.add(createOrderRow(o));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createOrderRow(Order o) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JLabel lbl = new JLabel(
                "<html>"
                        + o.getProductName()
                        + " x" + o.getQuantity()
                        + "<br/>Store: " + o.getStore()
                        + "<br/>Address: " + o.getAddress()
                        + "<br/>Date: " + o.getDate()
                        + "</html>"
        );

        JButton btnCancel = new RoundedButton("Cancel", 10);
        btnCancel.setBackground(Color.decode("#8c0101"));
        btnCancel.setForeground(Color.WHITE);

        btnCancel.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Cancel this order?",
                    "Confirm Cancel",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                // 1️⃣ Restore product stock
                ProductJson.restoreStock(
                        o.getProductName(),
                        o.getStore(),
                        o.getQuantity()
                );

                // 2️⃣ Remove order
                OrderJson.deleteById(o.getId());

                // 3️⃣ Refresh UI
                loadOrders();
            }
        });

        row.add(lbl, BorderLayout.CENTER);
        row.add(btnCancel, BorderLayout.EAST);
        return row;
    }
}
