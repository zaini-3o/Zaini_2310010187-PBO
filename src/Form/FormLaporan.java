/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Form;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import pbo_2310010187.crud;
import java.io.FileOutputStream;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.pdf.draw.LineSeparator;

/**
 *
 * @author ZAINI
 */
public class FormLaporan extends javax.swing.JFrame {

    /**
     * Creates new form FormLaporan
     */
    public FormLaporan() {
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        crud.connect();
        java.time.LocalDate now = java.time.LocalDate.now();
        txtTglAwal.setText(now.minusDays(7).toString());
        txtTglAkhir.setText(now.toString());
        setLocationRelativeTo(null);
    }

    void tampilkanLaporan() {
        try {
            String tglAwal = txtTglAwal.getText();
            String tglAkhir = txtTglAkhir.getText();

            String sql = "SELECT t.id_transaksi, k.nama_konsumen, b.nama_barang, t.tanggal, t.total_bayar " +
                         "FROM transaksi t " +
                         "JOIN pesanan p ON t.id_pesanan = p.id_pesanan " +
                         "JOIN konsumen k ON p.id_konsumen = k.id_konsumen " +
                         "JOIN barang b ON p.id_barang = b.id_barang " +
                         "WHERE t.tanggal BETWEEN ? AND ?";

            PreparedStatement ps = crud.conn.prepareStatement(sql);
            ps.setString(1, tglAwal);
            ps.setString(2, tglAkhir);

            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"ID Transaksi", "Konsumen", "Barang", "Tanggal", "Total Bayar"}, 0
            );

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id_transaksi"),
                        rs.getString("nama_konsumen"),
                        rs.getString("nama_barang"),
                        rs.getString("tanggal"),
                        rs.getDouble("total_bayar")
                });
            }

            tabel.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan laporan: " + e.getMessage());
        }
    }

    void cetakPDF() {
        try {
            String tglAwal = txtTglAwal.getText();
            String tglAkhir = txtTglAkhir.getText();
            String filePath = "Laporan_Transaksi_" + tglAwal + "_sd_" + tglAkhir + ".pdf";

            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream(filePath));
            doc.open();

            // Judul laporan
            Paragraph judul = new Paragraph("LAPORAN TRANSAKSI PEMANCINGAN SIMANU",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Font.BOLD));
            judul.setAlignment(Element.ALIGN_CENTER);
            doc.add(judul);
            doc.add(new Paragraph("Periode: " + tglAwal + " s.d " + tglAkhir));
            doc.add(new Paragraph(" "));
            doc.add(new Paragraph("-------------------------------------------"));
            doc.add(new Paragraph(" "));


            // Tabel
            PdfPTable pdfTable = new PdfPTable(5);
            pdfTable.setWidthPercentage(100);
            pdfTable.setSpacingBefore(10f);

            // Header tabel
            pdfTable.addCell("ID Transaksi");
            pdfTable.addCell("Konsumen");
            pdfTable.addCell("Barang");
            pdfTable.addCell("Tanggal");
            pdfTable.addCell("Total Bayar");

            // Isi tabel
            String sql = "SELECT t.id_transaksi, k.nama_konsumen, b.nama_barang, t.tanggal, t.total_bayar " +
                         "FROM transaksi t " +
                         "JOIN pesanan p ON t.id_pesanan = p.id_pesanan " +
                         "JOIN konsumen k ON p.id_konsumen = k.id_konsumen " +
                         "JOIN barang b ON p.id_barang = b.id_barang " +
                         "WHERE t.tanggal BETWEEN ? AND ?";
            PreparedStatement ps = crud.conn.prepareStatement(sql);
            ps.setString(1, tglAwal);
            ps.setString(2, tglAkhir);
            ResultSet rs = ps.executeQuery();

            double totalSemua = 0;
            while (rs.next()) {
                pdfTable.addCell(rs.getString("id_transaksi"));
                pdfTable.addCell(rs.getString("nama_konsumen"));
                pdfTable.addCell(rs.getString("nama_barang"));
                pdfTable.addCell(rs.getString("tanggal"));
                pdfTable.addCell(String.valueOf(rs.getDouble("total_bayar")));
                totalSemua += rs.getDouble("total_bayar");
            }

            doc.add(pdfTable);
            doc.add(new Paragraph(" "));
            doc.add(new Paragraph("Total Semua Transaksi: Rp " + totalSemua,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Font.BOLD)));

            doc.close();

            JOptionPane.showMessageDialog(this, "Laporan berhasil dicetak ke file:\n" + filePath);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak PDF: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtTglAwal = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtTglAkhir = new javax.swing.JTextField();
        tampilkan = new javax.swing.JButton();
        cetak = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("FORM LAPORAN TRANSAKSI PEMANCINGAN SIMANU ");

        jLabel2.setText("Tanggal Awal :");

        txtTglAwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTglAwalActionPerformed(evt);
            }
        });

        jLabel3.setText("Tanggal Akhir :");

        txtTglAkhir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTglAkhirActionPerformed(evt);
            }
        });

        tampilkan.setText("TAMPILKAN");
        tampilkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tampilkanActionPerformed(evt);
            }
        });

        cetak.setText("CETAK");
        cetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cetakActionPerformed(evt);
            }
        });

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Konsumen", "Barang", "Tanggal", "Total Bayar"
            }
        ));
        jScrollPane1.setViewportView(tabel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(tampilkan)
                        .addGap(18, 18, 18)
                        .addComponent(cetak))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtTglAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTglAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(77, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTglAwal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTglAkhir, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tampilkan, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cetak, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(160, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTglAwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTglAwalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTglAwalActionPerformed

    private void txtTglAkhirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTglAkhirActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTglAkhirActionPerformed

    private void tampilkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tampilkanActionPerformed
        tampilkanLaporan();
    }//GEN-LAST:event_tampilkanActionPerformed

    private void cetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cetakActionPerformed
        try {
            String tglAwal = txtTglAwal.getText();
            String tglAkhir = txtTglAkhir.getText();

            String sql = "SELECT t.id_transaksi, k.nama_konsumen, b.nama_barang, t.tanggal, t.total_bayar " +
                         "FROM transaksi t " +
                         "JOIN pesanan p ON t.id_pesanan = p.id_pesanan " +
                         "JOIN konsumen k ON p.id_konsumen = k.id_konsumen " +
                         "JOIN barang b ON p.id_barang = b.id_barang " +
                         "WHERE t.tanggal BETWEEN ? AND ?";

            PreparedStatement ps = crud.conn.prepareStatement(sql);
            ps.setString(1, tglAwal);
            ps.setString(2, tglAkhir);
            ResultSet rs = ps.executeQuery();

            // 📂 Simpan otomatis ke folder Downloads user
            String userHome = System.getProperty("user.home");
            String downloadPath = userHome + "\\Downloads\\LaporanTransaksi_" + tglAwal + "_sd_" + tglAkhir + ".pdf";

            // Buat dokumen PDF
            com.itextpdf.text.Document doc = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(downloadPath));
            doc.open();

            // Judul
            doc.add(new com.itextpdf.text.Paragraph("LAPORAN TRANSAKSI PEMANCINGAN SIMANU"));
            doc.add(new com.itextpdf.text.Paragraph("Periode: " + tglAwal + " s.d. " + tglAkhir));
            doc.add(new com.itextpdf.text.Paragraph(" "));
            doc.add(new com.itextpdf.text.Paragraph("-------------------------------------------"));
            doc.add(new com.itextpdf.text.Paragraph(" "));

            // Buat tabel PDF
            com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(5);
            table.addCell("ID Transaksi");
            table.addCell("Konsumen");
            table.addCell("Barang");
            table.addCell("Tanggal");
            table.addCell("Total Bayar");

            while (rs.next()) {
                table.addCell(String.valueOf(rs.getInt("id_transaksi")));
                table.addCell(rs.getString("nama_konsumen"));
                table.addCell(rs.getString("nama_barang"));
                table.addCell(rs.getString("tanggal"));
                table.addCell(String.valueOf(rs.getDouble("total_bayar")));
            }

            doc.add(table);
            doc.close();

            JOptionPane.showMessageDialog(this, 
                "✅ Laporan berhasil dicetak ke folder Downloads!\n\nLokasi file:\n" + downloadPath);

            // 🔓 Buka otomatis file PDF
            java.awt.Desktop.getDesktop().open(new java.io.File(downloadPath));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Gagal mencetak laporan: " + e.getMessage());
        }
    }//GEN-LAST:event_cetakActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormLaporan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormLaporan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormLaporan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormLaporan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormLaporan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cetak;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel;
    private javax.swing.JButton tampilkan;
    private javax.swing.JTextField txtTglAkhir;
    private javax.swing.JTextField txtTglAwal;
    // End of variables declaration//GEN-END:variables
}
