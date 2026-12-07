
package com.mycompany.warunguah.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Transaksi {

    private String idTransaksi;
    private String namaPelanggan;
    private LocalDate tanggal;

    private ArrayList<Menu> daftarMenu;
    private ArrayList<Integer> daftarJumlah;
    private ArrayList<Integer> daftarHarga;

    // Constructor untuk transaksi baru
    public Transaksi(String idTransaksi, String namaPelanggan) {
        this(idTransaksi, namaPelanggan, LocalDate.now());
    }

    // Constructor untuk membaca transaksi dari CSV
    public Transaksi(String idTransaksi, String namaPelanggan,
                     LocalDate tanggal) {

        this.idTransaksi = idTransaksi;
        this.namaPelanggan = namaPelanggan;
        this.tanggal = tanggal;

        this.daftarMenu = new ArrayList<>();
        this.daftarJumlah = new ArrayList<>();
        this.daftarHarga = new ArrayList<>();
    }

    // Menambahkan pesanan menggunakan harga menu saat ini
    public void tambahPesanan(Menu menu, int jumlah) {
        tambahPesanan(menu, jumlah, menu.getHarga());
    }

    // Menambahkan pesanan dengan harga yang sudah tersimpan
    public void tambahPesanan(Menu menu, int jumlah, int harga) {
        daftarMenu.add(menu);
        daftarJumlah.add(jumlah);
        daftarHarga.add(harga);
    }

    // Menghitung subtotal berdasarkan indeks menu
    public int hitungSubtotal(int index) {
        return daftarHarga.get(index) * daftarJumlah.get(index);
    }

    // Menghitung total seluruh pesanan
    public int hitungTotal() {
        int total = 0;

        for (int i = 0; i < daftarMenu.size(); i++) {
            total += hitungSubtotal(i);
        }

        return total;
    }

    // Getter
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public ArrayList<Menu> getDaftarMenu() {
        return daftarMenu;
    }

    public ArrayList<Integer> getDaftarJumlah() {
        return daftarJumlah;
    }

    public ArrayList<Integer> getDaftarHarga() {
        return daftarHarga;
    }
}
