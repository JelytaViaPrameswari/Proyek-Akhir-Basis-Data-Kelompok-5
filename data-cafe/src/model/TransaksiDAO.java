/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class TransaksiDAO {
    public void insert(Transaksi trx) throws SQLException {
    String sql = "INSERT INTO transaksi (kode_nota, metode_bayar, total_bayar) VALUES (?,?,?)";
    try (Connection conn = Koneksi.getKoneksi();
         PreparedStatement pst = conn.prepareStatement(sql)) {
        pst.setString(1, trx.getKodeNota());
        pst.setString(2, trx.getMetodeBayar());
        pst.setInt(3, trx.getTotalBayar());
        pst.executeUpdate();
    }
}

    public List<Transaksi> getAll() throws SQLException {
        List<Transaksi> listTrx = new ArrayList<>();
        String sql = "SELECT * FROM transaksi ORDER BY id_transaksi DESC";
        try (Connection conn = Koneksi.getKoneksi();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Transaksi trx = new Transaksi();
                trx.setIdTransaksi(rs.getInt("id_transaksi"));
                trx.setKodeNota(rs.getString("kode_nota"));
                trx.setTanggalTransaksi(rs.getTimestamp("tanggal_transaksi"));
                trx.setMetodeBayar(rs.getString("metode_bayar"));
                trx.setTotalBayar(rs.getInt("total_bayar"));
                listTrx.add(trx);
            }
        }
        return listTrx;
    }

    public void delete(int idTransaksi) throws SQLException {
        String sql = "DELETE FROM transaksi WHERE id_transaksi=?";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, idTransaksi);
            pst.executeUpdate();
        }
    }
}
