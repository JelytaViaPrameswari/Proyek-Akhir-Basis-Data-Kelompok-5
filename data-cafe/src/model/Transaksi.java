/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Timestamp;

public class Transaksi {
    private int idTransaksi;
    private String kodeNota;
    private Timestamp tanggalTransaksi;
    private String namaKasir;
    private String metodeBayar;
    private int totalBayar;

    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }

    public String getKodeNota() { return kodeNota; }
    public void setKodeNota(String kodeNota) { this.kodeNota = kodeNota; }

    public Timestamp getTanggalTransaksi() { return tanggalTransaksi; }
    public void setTanggalTransaksi(Timestamp tanggalTransaksi) { this.tanggalTransaksi = tanggalTransaksi; }

    public String getNamaKasir() { return namaKasir; }
    public void setNamaKasir(String namaKasir) { this.namaKasir = namaKasir; }

    public String getMetodeBayar() { return metodeBayar; }
    public void setMetodeBayar(String metodeBayar) { this.metodeBayar = metodeBayar; }

    public int getTotalBayar() { return totalBayar; }
    public void setTotalBayar(int totalBayar) { this.totalBayar = totalBayar; }
}
