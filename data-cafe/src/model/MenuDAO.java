/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuDAO {

    public void insert(Menu menu) throws SQLException {
        String sql = "INSERT INTO menu (nama_menu, kategori, harga) VALUES (?,?,?)";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, menu.getNamaMenu());
            pst.setString(2, menu.getKategori());
            pst.setInt(3, menu.getHarga());
            pst.executeUpdate();
        }
    }

    public List<Menu> getAll() throws SQLException {
        List<Menu> listMenu = new ArrayList<>();
        String sql = "SELECT * FROM menu ORDER BY id_menu ASC";
        try (Connection conn = Koneksi.getKoneksi();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Menu menu = new Menu();
                menu.setIdMenu(rs.getInt("id_menu"));
                menu.setNamaMenu(rs.getString("nama_menu"));
                menu.setKategori(rs.getString("kategori"));
                menu.setHarga(rs.getInt("harga"));
                listMenu.add(menu);
            }
        }
        return listMenu;
    }

    public void update(Menu menu) throws SQLException {
        String sql = "UPDATE menu SET nama_menu=?, kategori=?, harga=? WHERE id_menu=?";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, menu.getNamaMenu());
            pst.setString(2, menu.getKategori());
            pst.setInt(3, menu.getHarga());
            pst.setInt(4, menu.getIdMenu());
            pst.executeUpdate();
        }
    }

    public void delete(int idMenu) throws SQLException {
        String sql = "DELETE FROM menu WHERE id_menu=?";
        try (Connection conn = Koneksi.getKoneksi();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, idMenu);
            pst.executeUpdate();
        }
    }
}