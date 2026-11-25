
package com.mycompany.warunguah;

public class Transaksi {
    private String namaPelanggan;
    private Menu menu;
    private int jumlah;

    public Transaksi(Menu menu, int jumlah) {
        this.namaPelanggan = "-";
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public Transaksi(String namaPelanggan, Menu menu, int jumlah) {
        this.namaPelanggan = namaPelanggan;
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public Menu getMenu() {
        return menu;
    }

    public int getJumlah() {
        return jumlah;
    }
}
