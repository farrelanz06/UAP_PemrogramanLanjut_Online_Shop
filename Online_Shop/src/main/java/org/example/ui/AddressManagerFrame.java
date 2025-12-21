package org.example.ui;

import org.example.model.Address;
import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;

public class AddressManagerFrame extends JFrame {

    private final User user;
    private DefaultListModel<Address> model;

    public AddressManagerFrame(User user) {
        this.user = user;

        setTitle("My Addresses");
        setSize(500, 400);
        setLocationRelativeTo(null);

        model = new DefaultListModel<>();
        user.getAddresses().forEach(model::addElement);

        JList<Address> list = new JList<>(model);
        JScrollPane scroll = new JScrollPane(list);

        JButton btnAdd = new RoundedButton("Add", 20);
        btnAdd.setBackground(Color.decode("#4CAF50"));
        btnAdd.setForeground(Color.WHITE);
        JButton btnEdit = new RoundedButton("Edit", 20);
        btnEdit.setBackground(Color.decode("#2196F3"));
        btnEdit.setForeground(Color.WHITE);
        JButton btnDelete = new RoundedButton("Delete", 20);
        btnDelete.setBackground(Color.decode("#fc0400"));
        btnDelete.setForeground(Color.WHITE);

        btnAdd.addActionListener(e -> addAddress());
        btnEdit.addActionListener(e -> editAddress(list.getSelectedValue()));
        btnDelete.addActionListener(e -> deleteAddress(list.getSelectedValue()));

        JPanel buttons = new JPanel();
        buttons.add(btnAdd);
        buttons.add(btnEdit);
        buttons.add(btnDelete);

        add(scroll, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addAddress() {
        Address a = promptAddress(null);
        if (a != null) {
            user.addAddress(a);
            UserJson.update(user);
            model.addElement(a);
        }
    }

    private void editAddress(Address old) {
        if (old == null) return;

        Address updated = promptAddress(old);
        if (updated != null) {
            user.removeAddress(old);
            user.addAddress(updated);
            UserJson.update(user);
            model.removeElement(old);
            model.addElement(updated);
        }
    }

    private void deleteAddress(Address a) {
        if (a == null) return;

        user.removeAddress(a);
        UserJson.update(user);
        model.removeElement(a);
    }

    private Address promptAddress(Address a) {
        JTextField label = new JTextField(a == null ? "" : a.getLabel());
        JTextArea full = new JTextArea(a == null ? "" : a.getFullAddress());

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[]{
                        "Label:", label,
                        "Address:", new JScrollPane(full)
                },
                "Address",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION
                && !label.getText().isBlank()
                && !full.getText().isBlank()) {

            return new Address(label.getText(), full.getText());
        }
        return null;
    }
}
