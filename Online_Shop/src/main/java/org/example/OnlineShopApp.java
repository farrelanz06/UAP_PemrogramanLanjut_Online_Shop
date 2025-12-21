package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class OnlineShopApp {
    //method bikin card barang pada home dashboard
    private static JPanel createProductCard(JFrame parent, String nama, int harga, String imagePath) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH);
        JLabel lblImage = new JLabel(new ImageIcon(img));
        lblImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNama = new JLabel(nama);
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHarga = new JLabel("Rp " + harga);
        lblHarga.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblHarga.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnBeli = new RoundedButton("BELI", 10);
        btnBeli.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBeli.setBackground(Color.decode("#8c0101"));
        btnBeli.setForeground(Color.WHITE);

        btnBeli.addActionListener(e -> {
            checkout(parent, nama, harga, imagePath);
            parent.dispose();
        });

        card.add(lblImage);
        card.add(Box.createVerticalStrut(10));
        card.add(lblNama);
        card.add(Box.createVerticalStrut(5));
        card.add(lblHarga);
        card.add(Box.createVerticalStrut(10));
        card.add(btnBeli);

        return card;
    }

    //login page
    public static void main(String[] args) {
        JFrame frame = new JFrame("TokoUMMPedia");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.decode("#ffffff"));

        //judul utama UMM SHOP
        JLabel judul = new JLabel(
                "<html>" +
                        "<span style='color:#8c0101;'>UMM</span> " +
                        "<span style='color:#9a9e99;'>SHOP</span>" +
                        "</html>",
                SwingConstants.CENTER
        );
        judul.setFont(new Font("Impact", Font.BOLD, 70));
        judul.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));
        frame.add(judul, BorderLayout.NORTH);

        //label nim dkk beserta textfieldnya
        JLabel username = new JLabel("NIM :");
        username.setForeground(Color.decode("#313330"));
        username.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JTextField usernameText = new JTextField(10);
        JLabel password = new JLabel("Password :");
        password.setForeground(Color.decode("#313330"));
        password.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JPasswordField passwordText = new JPasswordField(10);

        usernameText.setPreferredSize(new Dimension(200, 30));
        passwordText.setPreferredSize(new Dimension(200, 30));

        //Tombol register link
        JLabel registerLink = new JLabel("<html><u>Belum punya akun? Register</u></html>");
        registerLink.setForeground(Color.decode("#8c0101"));
        registerLink.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerLink.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 150, 20, 150));

        username.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameText.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameText.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        password.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordText.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordText.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        formPanel.add(username);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(usernameText);

        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(password);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(passwordText);
        formPanel.add(registerLink);

        //Tombol Login
        JButton login = new RoundedButton("LOGIN", 20);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBackground(Color.decode("#ffffff"));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 60, 0));
        login.setFont(new Font("Segoe UI", Font.BOLD, 15));
        login.setBackground(Color.decode("#8c0101"));
        login.setForeground(Color.WHITE);
        login.setBorder(BorderFactory.createEmptyBorder(12, 60, 12, 60));
        login.setFocusPainted(false);

        login.addActionListener(e -> {
            //belum kelar, tinggal sesuain database usernya
            home(frame);
            frame.dispose();
        });

        btnPanel.add(login);
        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(btnPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    //home page
    private static void home(JFrame parent){
        JFrame frame = new JFrame("Home");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 700);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.decode("#ffffff"));
        frame.setLocationRelativeTo(parent);

        //Judul dashboard
        JLabel judul = new JLabel(
                "<html>" +
                        "<span style='color:#8c0101;'>UMM</span> " +
                        "<span style='color:#9a9e99;'>SHOP</span>" +
                        "</html>",
                SwingConstants.LEFT
        );

        judul.setFont(new Font("Impact", Font.BOLD, 30));
        judul.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 0));
        frame.add(judul, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        formPanel.setBackground(Color.decode("#f0f0f0"));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //bikin card barang dengan method card yang udah dibuat
        formPanel.add(createProductCard(frame,"Asus Vivobook", 7500000, "src/main/resources/images/Asus Vivobook.png"));
        formPanel.add(createProductCard(frame,"Logitech Superlight Mouse", 2700000, "src/main/resources/images/Logitech Mouse.png"));
        formPanel.add(createProductCard(frame,"Keyboard Mechanical", 450000, "src/main/resources/images/Keyboard Mechanical.png"));
        formPanel.add(createProductCard(frame,"Tangzu Xuan Nv", 1700000, "src/main/resources/images/Tangzu Xuan Nv.png"));
        formPanel.add(createProductCard(frame,"Kefine Klean", 800000, "src/main/resources/images/Kefine Klean.png"));
        formPanel.add(createProductCard(frame,"RAM 16 GB", 1000000, "src/main/resources/images/RAM 16 Gb.png"));
        formPanel.add(createProductCard(frame,"Ipad Pro", 15000000, "src/main/resources/images/Ipad Pro.png"));

        //Biar bisa discroll halamannya
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);

    }

    //Checkout page
    private static void checkout(JFrame parent, String nama, int harga, String imagePath) {
        //Library waktu untuk bikin estimasi waktu barang sampai
        LocalDate today = LocalDate.now();
        LocalDate estimasi = today.plusDays(3); // estimasi 3 hari

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        String estimasiTanggal = estimasi.format(formatter);

        JFrame frame = new JFrame("Checkout");
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(parent);

        JLabel title = new JLabel("Checkout", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        ImageIcon icon = new ImageIcon(imagePath);
        Image img = icon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
        JLabel lblImage = new JLabel(new ImageIcon(img));
        lblImage.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNama = new JLabel(nama);
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblNama.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblHarga = new JLabel("Harga: Rp " + harga);
        lblHarga.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblHarga.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnBayar = new RoundedButton("BAYAR", 15);
        btnBayar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnBayar.setBackground(Color.decode("#8c0101"));
        btnBayar.setForeground(Color.WHITE);

        btnBayar.addActionListener(e -> {

            // ===== FORM POPUP ===== bagian ini mau lu rapihin lagi juga bisa biar lebih menarik desainnya:)
            JTextArea txtAlamat = new JTextArea(4, 20);
            txtAlamat.setLineWrap(true);
            txtAlamat.setWrapStyleWord(true);

            JTextField txtBayar = new JTextField(10);

            JPanel popupPanel = new JPanel();
            popupPanel.setLayout(new BoxLayout(popupPanel, BoxLayout.Y_AXIS));

            popupPanel.add(new JLabel("Alamat Pengiriman:"));
            popupPanel.add(new JScrollPane(txtAlamat));
            popupPanel.add(Box.createVerticalStrut(10));

            popupPanel.add(new JLabel("Nominal Pembayaran (Rp):"));
            popupPanel.add(txtBayar);

            int result = JOptionPane.showConfirmDialog(
                    frame,
                    popupPanel,
                    "Checkout",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) return;

            // ===== VALIDASI =====
            String alamat = txtAlamat.getText().trim();
            if (alamat.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Alamat tidak boleh kosong",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int bayar;
            try {
                bayar = Integer.parseInt(txtBayar.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Nominal pembayaran harus angka",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (bayar < harga) {
                JOptionPane.showMessageDialog(frame,
                        "Uang tidak mencukupi",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ===== TANGGAL TRANSAKSI =====
            LocalDateTime transaksi = LocalDateTime.now();
            DateTimeFormatter formatterWaktu =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy, HH:mm");

            String tanggalTransaksi = transaksi.format(formatterWaktu);

            int kembalian = bayar - harga;

            // ===== NOTA =====
            JOptionPane.showMessageDialog(frame,
                    "TRANSAKSI BERHASIL\n\n" +
                            "Produk        : " + nama + "\n" +
                            "Harga         : Rp " + harga + "\n" +
                            "Bayar         : Rp " + bayar + "\n" +
                            "Kembali       : Rp " + kembalian + "\n\n" +
                            "Tanggal Beli  : " + tanggalTransaksi + "\n" +
                            "Estimasi Tiba : " + estimasiTanggal + "\n" +
                            "Alamat        : " + alamat,
                    "Nota Pembayaran",
                    JOptionPane.INFORMATION_MESSAGE
            );

            frame.dispose();
        });

        JLabel lblTanggal = new JLabel("Estimasi Pengiriman: " + estimasiTanggal);
        lblTanggal.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblTanggal.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(lblImage);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblNama);
        panel.add(lblHarga);
        panel.add(lblTanggal);
        panel.add(Box.createVerticalStrut(20));
        panel.add(btnBayar);

        frame.add(title, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    /*private static void tablePesanan(JFrame parent){
        JFrame frame = new JFrame("Daftar Pesanan");
        frame.setSize(700, 400);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(parent);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        /*lanjutin tabel pesanan ini bekas kode task pemlan tinggal diganti disesuain sama
        * online shop
        * */


        /*String[] kolom = {"Film", "Kursi", "Jam", "Jumlah", "Total"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);

        List<Pesanan> data = PesananJson.load();

        for (Pesanan pesanan : data) {
            model.addRow(new Object[]{pesanan.film, pesanan.kursi, pesanan.jam, pesanan.jumlah, pesanan.total});
        }

        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Courier New", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 15));
        table.getTableHeader().setBackground(Color.decode("#11a4c2"));
        table.getTableHeader().setForeground(Color.BLACK);
        table.setBackground(Color.decode("#d4d6d6"));
        table.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);

        //button
        JButton btnPesanKembali = new RoundedButton("Pesan Kembali", 20);
        JButton btnEdit = new RoundedButton("Edit",20);
        JButton btnHapus = new RoundedButton("Hapus", 20);

        for(JButton btn: new JButton[]{btnPesanKembali, btnEdit, btnHapus}){
            btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
            btn.setBackground(Color.decode("#e3ba4b"));
            btn.setForeground(Color.BLACK);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(12, 60, 12, 60));
        }

        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelButton.setBackground(Color.decode("#2f4d1a"));
        panelButton.add(btnPesanKembali);
        panelButton.add(btnEdit);
        panelButton.add(btnHapus);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panelButton, BorderLayout.SOUTH);
        frame.setVisible(true);
    }*/

}