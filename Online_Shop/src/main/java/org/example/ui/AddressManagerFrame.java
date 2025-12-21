package org.example.ui;

import org.example.model.Address;
import org.example.model.User;
import org.example.persistence.UserJson;

import javax.swing.*;
import java.awt.*;

public class AddressManagerFrame extends JFrame {

    private final User user;
    private DefaultListModel<Address> model;
    private JList<Address> list;

    public AddressManagerFrame(User user) {
        this.user = user;

        setTitle("My Addresses");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ================= LIST =================
        model = new DefaultListModel<>();
        user.getAddresses().forEach(model::addElement);

        list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(list);

        add(scroll, BorderLayout.CENTER);

        // ================= BUTTONS =================
        JButton btnAdd = new RoundedButton("Add", 18);
        JButton btnEdit = new RoundedButton("Edit", 18);
        JButton btnDelete = new RoundedButton("Delete", 18);

        btnAdd.setBackground(Color.decode("#4CAF50"));
        btnEdit.setBackground(Color.decode("#2196F3"));
        btnDelete.setBackground(Color.decode("#fc0400"));

        btnAdd.setForeground(Color.WHITE);
        btnEdit.setForeground(Color.WHITE);
        btnDelete.setForeground(Color.WHITE);

        btnAdd.addActionListener(e -> addAddress());
        btnEdit.addActionListener(e -> editAddress());
        btnDelete.addActionListener(e -> deleteAddress());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        buttons.add(btnAdd);
        buttons.add(btnEdit);
        buttons.add(btnDelete);

        add(buttons, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= ADD =================
    private void addAddress() {
        Address a = promptAddress(null);
        if (a != null) {
            user.addAddress(a);
            UserJson.update(user);
            model.addElement(a);
        }
    }

    // ================= EDIT =================
    private void editAddress() {
        Address selected = list.getSelectedValue();
        if (selected == null) return;

        Address updated = promptAddress(selected);
        if (updated != null) {
            user.removeAddress(selected);
            user.addAddress(updated);
            UserJson.update(user);

            model.removeElement(selected);
            model.addElement(updated);
        }
    }

    // ================= DELETE =================
    private void deleteAddress() {
        Address selected = list.getSelectedValue();
        if (selected == null) return;

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected address?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            user.removeAddress(selected);
            UserJson.update(user);
            model.removeElement(selected);
        }
    }

    // ================= FORM =================
    private Address promptAddress(Address a) {

        JTextField txtLabel =
                new JTextField(a == null ? "" : a.getLabel());

        JTextArea txtFull =
                new JTextArea(a == null ? "" : a.getFullAddress(), 3, 20);

        JScrollPane areaScroll = new JScrollPane(txtFull);

        int result = JOptionPane.showConfirmDialog(
                this,
                new Object[]{
                        "Label:", txtLabel,
                        "Full Address:", areaScroll
                },
                a == null ? "Add Address" : "Edit Address",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION
                && !txtLabel.getText().isBlank()
                && !txtFull.getText().isBlank()) {

            return new Address(
                    txtLabel.getText(),
                    txtFull.getText()
            );
        }
        return null;
    }
}
