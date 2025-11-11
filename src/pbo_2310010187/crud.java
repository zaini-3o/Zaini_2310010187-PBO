/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_2310010187;
import java.sql.*;
/**
 *
 * @author ZAINI
 */
public class crud {
    public static Connection conn;

    // ==== KONEKSI DATABASE ====
    public static void connect() {
        try {
            String url = "jdbc:mysql://localhost:3306/pbo_2310010187";
            String user = "root";
            String pass = "";
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }

    // ==== CRUD BARANG ====
    public static void simpanBarang(String nama, double harga, int stok) throws SQLException {
        String sql = "INSERT INTO barang (nama_barang, harga, stok) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nama);
        ps.setDouble(2, harga);
        ps.setInt(3, stok);
        ps.executeUpdate();
    }

    public static void ubahBarang(int id, String nama, double harga, int stok) throws SQLException {
        String sql = "UPDATE barang SET nama_barang=?, harga=?, stok=? WHERE id_barang=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nama);
        ps.setDouble(2, harga);
        ps.setInt(3, stok);
        ps.setInt(4, id);
        ps.executeUpdate();
    }

    public static void hapusBarang(int id) throws SQLException {
        String sql = "DELETE FROM barang WHERE id_barang=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // ==== CRUD KONSUMEN ====
    public static void simpanKonsumen(String nama, String alamat, String hp) throws SQLException {
        String sql = "INSERT INTO konsumen (nama_konsumen, alamat, no_hp) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, nama);
        ps.setString(2, alamat);
        ps.setString(3, hp);
        ps.executeUpdate();
    }

    public static void hapusKonsumen(int id) throws SQLException {
        String sql = "DELETE FROM konsumen WHERE id_konsumen=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
