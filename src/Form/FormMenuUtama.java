/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Form;
import javax.swing.*;
import java.awt.event.*;
/**
 *
 * @author ZAINI
 */
public class FormMenuUtama extends JFrame {

    private JMenuBar menuBar;
    private JMenu menuData, menuTransaksi, menuLaporan;
    private JMenuItem menuBarang, menuKonsumen, menuBooking, menuPesanan, menuKasir, menuLap, menuKeluar;

    public FormMenuUtama() {
        setTitle("Menu Utama - Aplikasi Kasir Pemancingan Simanu");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ==== Membuat komponen menu ====
        menuBar = new JMenuBar();

        menuData = new JMenu("Data");
        menuTransaksi = new JMenu("Transaksi");
        menuLaporan = new JMenu("Laporan");

        menuBarang = new JMenuItem("Data Barang");
        menuKonsumen = new JMenuItem("Data Konsumen");
        menuBooking = new JMenuItem("Data Booking");
        menuPesanan = new JMenuItem("Data Pesanan");
        menuKasir = new JMenuItem("Kasir");
        menuLap = new JMenuItem("Laporan Transaksi");
        menuKeluar = new JMenuItem("Keluar");

        // ==== Menyusun menu ====
        menuData.add(menuBarang);
        menuData.add(menuKonsumen);
        menuData.add(menuBooking);
        menuData.add(menuPesanan);

        menuTransaksi.add(menuKasir);

        menuLaporan.add(menuLap);
        menuLaporan.addSeparator();
        menuLaporan.add(menuKeluar);

        menuBar.add(menuData);
        menuBar.add(menuLaporan);
        setJMenuBar(menuBar);

        // ==== Event klik setiap menu ====
        menuBarang.addActionListener(e -> new FormBarang().setVisible(true));
        menuKonsumen.addActionListener(e -> new FormKonsumen().setVisible(true));
        menuBooking.addActionListener(e -> new FormBooking().setVisible(true));
        menuPesanan.addActionListener(e -> new FormPesanan().setVisible(true));
        menuKasir.addActionListener(e -> new FormKasir().setVisible(true));
        menuLap.addActionListener(e -> new FormLaporan().setVisible(true));
  
        menuKeluar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new FormLogin().setVisible(true);
            }
        });

        // ==== Tampilan sederhana ====
        JLabel label = new JLabel("Selamat Datang di Aplikasi Kasir Pemancingan Simanu", SwingConstants.CENTER);
        add(label);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormMenuUtama().setVisible(true));
    }
}