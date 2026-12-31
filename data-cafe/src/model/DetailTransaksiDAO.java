/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetailTransaksiDAO {
    public void insert(DetailTransaksi detail) throws SQLException {
        String sql = "INSERT INTO detail_transaksi (id_transaksi, id_menu, qty, harga_satuan, subtotal) VALUES (?,?,?,?,?)";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, detail.getIdTransaksi());
            pst.setInt(2, detail.getIdMenu());
            pst.setInt(3, detail.getQty());
            pst.setInt(4, detail.getHargaSatuan());
            pst.setInt(5, detail.getSubtotal());
            pst.executeUpdate();
        }
    }

    public List<DetailTransaksi> getByTransaksi(int idTransaksi) throws SQLException {
        List<DetailTransaksi> listDetail = new ArrayList<>();
        String sql = "SELECT * FROM detail_transaksi WHERE id_transaksi=?";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, idTransaksi);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    DetailTransaksi detail = new DetailTransaksi();
                    detail.setIdDetail(rs.getInt("id_detail"));
                    detail.setIdTransaksi(rs.getInt("id_transaksi"));
                    detail.setIdMenu(rs.getInt("id_menu"));
                    detail.setQty(rs.getInt("qty"));
                    detail.setHargaSatuan(rs.getInt("harga_satuan"));
                    detail.setSubtotal(rs.getInt("subtotal"));
                    listDetail.add(detail);
                }
            }
        }
        return listDetail;
    }

    public void delete(int idDetail) throws SQLException {
        String sql = "DELETE FROM detail_transaksi WHERE id_detail=?";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, idDetail);
            pst.executeUpdate();
        }
    }
}
