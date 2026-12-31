/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import controller.Controller;
import javax.swing.SwingUtilities;
import model.DetailTransaksiDAO;
import model.MenuDAO;
import model.TransaksiDAO;
import view.form_menu;
import view.form_transaksi;

public class app {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuDAO menuDAO = new MenuDAO();
            TransaksiDAO transaksiDAO = new TransaksiDAO();
            DetailTransaksiDAO detailDAO = new DetailTransaksiDAO();

            form_menu menuView = new form_menu();
            new Controller(menuView, menuDAO, transaksiDAO, detailDAO);
            menuView.setLocation(60, 60);
            menuView.setVisible(true);

            form_transaksi trxView = new form_transaksi();
            new Controller(trxView, menuDAO, transaksiDAO, detailDAO);
            trxView.setLocation(520, 120);
            trxView.setVisible(true);
        });
    }
}
