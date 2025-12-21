package org.example.ui;

import org.example.model.Order;
import org.example.model.User;
import org.example.persistence.OrderJson;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SellerOrderHistoryFrame extends JFrame {

    public SellerOrderHistoryFrame(User seller) {
        setTitle("Sales History");
        setSize(600, 400);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        List<Order> orders = OrderJson.getByStore(seller.getStoreName());

        if (orders.isEmpty()) {
            panel.add(new JLabel("No sales yet"));
        }

        for (Order o : orders) {
            JLabel lbl = new JLabel(
                    "<html>"
                            + o.getProductName()
                            + " x" + o.getQuantity()
                            + "<br/>Buyer: " + o.getBuyerNim()
                            + "<br/>Address: " + o.getAddress()
                            + "<br/>Date: " + o.getDate()
                            +" Delivery: Rp " + o.getDeliveryFee()
                            + "</html>"
            );
        }

        add(new JScrollPane(panel));
        setVisible(true);
    }
}
