/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.DetailTransaksi;
import model.DetailTransaksiDAO;
import model.Menu;
import model.MenuDAO;
import model.Transaksi;
import model.TransaksiDAO;
import view.form_menu;
import view.form_transaksi;

public class Controller {
    private form_menu view;
    private form_transaksi transaksiView;
    private final MenuDAO menuDAO;
    private final TransaksiDAO transaksiDAO;
    private final DetailTransaksiDAO detailDAO;

    private int selectedMenuId = -1;
    private List<Menu> daftarMenuCache = new ArrayList<>();
    private final List<DetailTransaksi> keranjang = new ArrayList<>();

    public Controller(form_menu view, MenuDAO menuDAO) {
        this(view, menuDAO, new TransaksiDAO(), new DetailTransaksiDAO());
    }

    public Controller(
            form_menu view,
            MenuDAO menuDAO,
            TransaksiDAO transaksiDAO,
            DetailTransaksiDAO detailDAO
    ) {
        this.view = view;
        this.transaksiView = null;
        this.menuDAO = menuDAO;
        this.transaksiDAO = transaksiDAO;
        this.detailDAO = detailDAO;

        this.view.getBtnSimpan().addActionListener(e -> simpanMenu());
        this.view.getBtnUbah().addActionListener(e -> ubahMenu());
        this.view.getBtnHapus().addActionListener(e -> hapusMenu());
        this.view.getBtnClear().addActionListener(e -> kosongkanForm());

        this.view.getTblMenu().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });

        tampilkanData();
        kosongkanForm();
    }

    public Controller(
            form_transaksi view,
            MenuDAO menuDAO,
            TransaksiDAO transaksiDAO,
            DetailTransaksiDAO detailDAO
    ) {
        this.view = null;
        this.transaksiView = view;
        this.menuDAO = menuDAO;
        this.transaksiDAO = transaksiDAO;
        this.detailDAO = detailDAO;

        muatComboMenu();
        tampilkanRiwayatTransaksi();
        kosongkanTransaksi();

        this.transaksiView.getBtnTambah().addActionListener(e -> tambahKeKeranjang());
        this.transaksiView.getBtnHapus().addActionListener(e -> hapusItemKeranjang());
        this.transaksiView.getBtnClear().addActionListener(e -> kosongkanTransaksi());
        this.transaksiView.getBtnSimpan().addActionListener(e -> simpanTransaksi());
    }

    // ================= CRUD MENU =================

    private void kosongkanForm() {
        selectedMenuId = -1;
        view.getTxIdMenu().setEditable(false);
        view.getTxIdMenu().setText("");
        view.getTxMenu().setText("");
        if (view.getCbKategori().getItemCount() > 0) {
            view.getCbKategori().setSelectedIndex(0);
        }
        view.getTxHarga().setText("");
    }

    private void tampilkanData() {
        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.addColumn("No");
        tableModel.addColumn("ID");
        tableModel.addColumn("Nama Menu");
        tableModel.addColumn("Kategori");
        tableModel.addColumn("Harga");

        try {
            List<Menu> daftarMenu = menuDAO.getAll();
            int no = 1;
            for (Menu menu : daftarMenu) {
                tableModel.addRow(new Object[]{
                    no++,
                    menu.getIdMenu(),
                    menu.getNamaMenu(),
                    menu.getKategori(),
                    menu.getHarga()
                });
            }
            view.getTblMenu().setModel(tableModel);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal memuat data: " + e.getMessage());
        }
    }

    private void simpanMenu() {
        if (view.getTxMenu().getText().trim().isEmpty() || view.getTxHarga().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama menu dan harga wajib diisi!");
            return;
        }

        try {
            Menu menu = new Menu();
            menu.setNamaMenu(view.getTxMenu().getText().trim());
            menu.setKategori(view.getCbKategori().getSelectedItem().toString());
            menu.setHarga(Integer.parseInt(view.getTxHarga().getText().trim()));

            menuDAO.insert(menu);
            JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
            tampilkanData();
            kosongkanForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Harga harus berupa angka!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    private void isiFormDariTabel() {
        int baris = view.getTblMenu().getSelectedRow();
        if (baris != -1) {
            selectedMenuId = Integer.parseInt(view.getTblMenu().getValueAt(baris, 1).toString());
            view.getTxIdMenu().setText(view.getTblMenu().getValueAt(baris, 1).toString());
            view.getTxIdMenu().setEditable(false);
            view.getTxMenu().setText(view.getTblMenu().getValueAt(baris, 2).toString());
            view.getCbKategori().setSelectedItem(view.getTblMenu().getValueAt(baris, 3).toString());
            view.getTxHarga().setText(view.getTblMenu().getValueAt(baris, 4).toString());
        }
    }

    private void ubahMenu() {
        if (selectedMenuId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data pada tabel terlebih dahulu!");
            return;
        }
        if (view.getTxMenu().getText().trim().isEmpty() || view.getTxHarga().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama menu dan harga wajib diisi!");
            return;
        }

        try {
            Menu menu = new Menu();
            menu.setIdMenu(selectedMenuId);
            menu.setNamaMenu(view.getTxMenu().getText().trim());
            menu.setKategori(view.getCbKategori().getSelectedItem().toString());
            menu.setHarga(Integer.parseInt(view.getTxHarga().getText().trim()));

            menuDAO.update(menu);
            JOptionPane.showMessageDialog(view, "Data berhasil diubah!");
            tampilkanData();
            kosongkanForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Harga harus berupa angka!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Gagal mengubah data: " + e.getMessage());
        }
    }

    private void hapusMenu() {
        if (selectedMenuId == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data pada tabel terlebih dahulu!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus menu ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                menuDAO.delete(selectedMenuId);
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
                tampilkanData();
                kosongkanForm();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(view, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }

    // ================= TRANSAKSI & DETAIL =================

    private void muatComboMenu() {
        try {
            daftarMenuCache = menuDAO.getAll();
            transaksiView.getCbMenu().removeAllItems();
            for (Menu menu : daftarMenuCache) {
                transaksiView.getCbMenu().addItem(menu.getNamaMenu());
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(transaksiView, "Gagal memuat daftar menu: " + e.getMessage());
        }
    }

    private Menu cariMenuByNama(String namaMenu) {
        for (Menu menu : daftarMenuCache) {
            if (menu.getNamaMenu().equals(namaMenu)) {
                return menu;
            }
        }
        return null;
    }

    private void tambahKeKeranjang() {
        Object selected = transaksiView.getCbMenu().getSelectedItem();
        if (selected == null) {
            JOptionPane.showMessageDialog(transaksiView, "Pilih menu terlebih dahulu!");
            return;
        }

        Menu menu = cariMenuByNama(selected.toString());
        if (menu == null) {
            JOptionPane.showMessageDialog(transaksiView, "Menu tidak ditemukan!");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(transaksiView.getTxQty().getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(transaksiView, "Qty harus berupa angka!");
            return;
        }

        if (qty <= 0) {
            JOptionPane.showMessageDialog(transaksiView, "Qty harus lebih dari 0!");
            return;
        }

        DetailTransaksi item = new DetailTransaksi();
        item.setIdMenu(menu.getIdMenu());
        item.setQty(qty);
        item.setHargaSatuan(menu.getHarga());
        item.setSubtotal(menu.getHarga() * qty);
        keranjang.add(item);

        refreshKeranjang();
        transaksiView.getTxQty().setText("");
    }

    private void hapusItemKeranjang() {
        int baris = transaksiView.getTblKeranjang().getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(transaksiView, "Pilih item di keranjang terlebih dahulu!");
            return;
        }
        keranjang.remove(baris);
        refreshKeranjang();
    }

    private void refreshKeranjang() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No");
        model.addColumn("Menu");
        model.addColumn("Qty");
        model.addColumn("Harga");
        model.addColumn("Subtotal");

        int no = 1;
        for (DetailTransaksi item : keranjang) {
            String namaMenu = String.valueOf(item.getIdMenu());
            for (Menu m : daftarMenuCache) {
                if (m.getIdMenu() == item.getIdMenu()) {
                    namaMenu = m.getNamaMenu();
                    break;
                }
            }
            model.addRow(new Object[]{
                no++,
                namaMenu,
                item.getQty(),
                item.getHargaSatuan(),
                item.getSubtotal()
            });
        }
        transaksiView.getTblKeranjang().setModel(model);
    }

    private void simpanTransaksi() {
        String kodeNota = transaksiView.getTxKodeNota().getText().trim();
        Object selectedMetode = transaksiView.getCbMetodeBayar().getSelectedItem();
        String metodeBayar = selectedMetode == null ? "" : selectedMetode.toString().trim();

        if (kodeNota.isEmpty() || metodeBayar.isEmpty() || keranjang.isEmpty()) {
            JOptionPane.showMessageDialog(
                    transaksiView,
                    "Isi kode nota, metode bayar, dan minimal 1 item!"
            );
            return;
        }

        try {
            int totalBayar = 0;
            for (DetailTransaksi item : keranjang) {
                totalBayar += item.getSubtotal();
            }

            Transaksi trx = new Transaksi();
            trx.setKodeNota(kodeNota);
            trx.setMetodeBayar(metodeBayar);
            trx.setTotalBayar(totalBayar);

            transaksiDAO.insert(trx);

            List<Transaksi> semuaTrx = transaksiDAO.getAll();
            int idTransaksiBaru = semuaTrx.get(0).getIdTransaksi();

            for (DetailTransaksi item : keranjang) {
                item.setIdTransaksi(idTransaksiBaru);
                detailDAO.insert(item);
            }

            JOptionPane.showMessageDialog(transaksiView, "Transaksi berhasil disimpan!");
            tampilkanRiwayatTransaksi();
            kosongkanTransaksi();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(transaksiView, "Gagal menyimpan transaksi: " + e.getMessage());
        }
    }

    private void tampilkanRiwayatTransaksi() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No");
        model.addColumn("Kode Nota");
        model.addColumn("Metode Bayar");
        model.addColumn("Total Bayar");

        try {
            List<Transaksi> listTrx = transaksiDAO.getAll();
            int no = 1;
            for (Transaksi trx : listTrx) {
                model.addRow(new Object[]{
                    no++,
                    trx.getKodeNota(),
                    trx.getMetodeBayar(),
                    trx.getTotalBayar()
                });
            }
            transaksiView.getTblRiwayatTransaksi().setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(transaksiView, "Gagal memuat riwayat: " + e.getMessage());
        }
    }

    private void kosongkanTransaksi() {
        keranjang.clear();
        transaksiView.getTxKodeNota().setText("");
        transaksiView.getCbMetodeBayar().setSelectedIndex(0);
        transaksiView.getTxQty().setText("");
        if (transaksiView.getCbMenu().getItemCount() > 0) {
            transaksiView.getCbMenu().setSelectedIndex(0);
        }
        refreshKeranjang();
    }
}