package org.example.ui;

import org.example.model.Pesanan;
import org.example.model.User;
import org.example.persistence.PesananJson;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CheckoutFrame extends JFrame {

    private User currentUser;

    public CheckoutFrame(User user, String nama, int harga, String imagePath) {
        this.currentUser = user;
        setSize(600, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== DATE LOGIC =====
        LocalDate today = LocalDate.now();
        LocalDate estimasi = today.plusDays(3);

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        String estimasiTanggal = estimasi.format(dateFormatter);

        // ===== TITLE =====
        JLabel title = new JLabel("Checkout", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // ===== IMAGE =====
        ImageIcon icon = new ImageIcon(
                getClass().getResource(imagePath)
        );
        Image img = icon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
        JLabel lblImage = new JLabel(new ImageIcon(img));
        lblImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== PRODUCT INFO =====
        JLabel lblNama = new JLabel(nama);
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHarga = new JLabel("Harga: Rp " + harga);
        lblHarga.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblHarga.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTanggal = new JLabel("Estimasi Pengiriman: " + estimasiTanggal);
        lblTanggal.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblTanggal.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== PAY BUTTON =====
        JButton btnBayar = new RoundedButton("BAYAR", 15);
        btnBayar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBayar.setBackground(Color.decode("#8c0101"));
        btnBayar.setForeground(Color.WHITE);

        btnBayar.addActionListener(e -> prosesPembayaran(
                nama, harga, estimasiTanggal
        ));

        // ===== CENTER PANEL =====
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(lblImage);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblNama);
        panel.add(lblHarga);
        panel.add(lblTanggal);
        panel.add(Box.createVerticalStrut(20));
        panel.add(btnBayar);

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    // =====================================================
    // PAYMENT LOGIC (SEPARATED METHOD = OOP POINTS)
    // =====================================================
    private void prosesPembayaran(String nama, int harga, String estimasiTanggal) {

        JTextArea txtAlamat = new JTextArea(4, 20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);

        JTextField txtBayar = new JTextField(10);

        JPanel popup = new JPanel();
        popup.setLayout(new BoxLayout(popup, BoxLayout.Y_AXIS));
        popup.add(new JLabel("Alamat Pengiriman:"));
        popup.add(new JScrollPane(txtAlamat));
        popup.add(Box.createVerticalStrut(10));
        popup.add(new JLabel("Nominal Pembayaran (Rp):"));
        popup.add(txtBayar);

        int result = JOptionPane.showConfirmDialog(
                this, popup, "Checkout",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) return;

        String alamat = txtAlamat.getText().trim();
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Alamat tidak boleh kosong",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int bayar;
        try {
            bayar = Integer.parseInt(txtBayar.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Nominal pembayaran harus angka",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (bayar < harga) {
            JOptionPane.showMessageDialog(this,
                    "Uang tidak mencukupi",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ===== SAVE ORDER =====
        LocalDateTime transaksi = LocalDateTime.now();
        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy, HH:mm");

        String tanggalTransaksi = transaksi.format(timeFormatter);

        Pesanan pesanan = new Pesanan(
                nama, harga, 1, alamat,
                tanggalTransaksi, estimasiTanggal
        );

        List<Pesanan> data = PesananJson.load();
        data.add(pesanan);
        PesananJson.save(data);

        JOptionPane.showMessageDialog(this,
                "TRANSAKSI BERHASIL\n\n" +
                        "Produk : " + nama + "\n" +
                        "Harga  : Rp " + harga + "\n" +
                        "Bayar  : Rp " + bayar,
                "Sukses", JOptionPane.INFORMATION_MESSAGE
        );

        dispose();
        new HomeFrame(currentUser);
    }
}
