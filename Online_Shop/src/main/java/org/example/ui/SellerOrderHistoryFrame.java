package org.example.ui;

import org.example.model.Order;
import org.example.model.User;
import org.example.persistence.OrderJson;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class SellerOrderHistoryFrame extends JFrame {

    private final User seller;
    private JPanel listPanel;

    public SellerOrderHistoryFrame(User seller) {
        this.seller = seller;

        setTitle("Sales History");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== TITLE =====
        JLabel title = new JLabel(
                "Sales History - " + seller.getStoreName(),
                SwingConstants.CENTER
        );
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        // ===== LIST PANEL =====
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        loadSales();

        setVisible(true);
    }

    // ====================================================
    // LOAD & RENDER SELLER SALES
    // ====================================================
    private void loadSales() {
        listPanel.removeAll();

        List<Order> orders = OrderJson.load();
        boolean hasData = false;

        for (Order o : orders) {

            // 🔑 FILTER BY STORE NAME
            if (o.getStore().equals(seller.getStoreName())) {
                listPanel.add(createRow(o));
                hasData = true;
            }
        }

        if (!hasData) {
            JLabel empty = new JLabel("No sales yet");
            empty.setForeground(Color.GRAY);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(empty);
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    // ====================================================
    // SALES ROW
    // ====================================================
    private JPanel createRow(Order o) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JLabel lbl = new JLabel(
                "<html><b>" + o.getProductName() + "</b><br>" +
                        "Buyer: " + o.getBuyerNim() + "<br>" +
                        "Qty: " + o.getQuantity() + "<br>" +
                        "Total: " + format(o.getPrice() * o.getQuantity()) +
                        "</html>"
        );

        row.add(lbl, BorderLayout.WEST);
        return row;
    }

    private String format(int value) {
        return NumberFormat
                .getCurrencyInstance(new Locale("id", "ID"))
                .format(value);
    }
}
