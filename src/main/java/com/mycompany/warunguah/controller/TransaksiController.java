
package com.mycompany.warunguah.controller;

import com.mycompany.warunguah.model.Menu;
import com.mycompany.warunguah.model.Transaksi;
import com.mycompany.warunguah.model.PengelolaRiwayat;
import com.mycompany.warunguah.model.PengelolaTransaksi;

import java.util.ArrayList;

public class TransaksiController {

    private ArrayList<Transaksi> daftarTransaksi;
    private Transaksi transaksiAktif;

    public TransaksiController() {

        daftarTransaksi = PengelolaRiwayat.bacaTransaksi();

        // Memperbarui nomor transaksi berdasarkan riwayat CSV
        PengelolaTransaksi.perbaruiNomorTransaksi();

        transaksiAktif = null;
    }

    // Memulai transaksi baru
    public void mulaiTransaksi(String namaPelanggan) {

        String id = PengelolaTransaksi.buatIdTransaksi();

        transaksiAktif = new Transaksi(id, namaPelanggan);
    }

    // Menambahkan menu ke transaksi
    public boolean tambahPesanan(Menu menu, int jumlah) {

        if (transaksiAktif == null
                || menu == null
                || jumlah <= 0) {
            return false;
        }

        transaksiAktif.tambahPesanan(menu, jumlah);

        return true;
    }

    // Menyimpan transaksi
    public boolean simpanTransaksi() {

        if (transaksiAktif == null
                || transaksiAktif.getDaftarMenu().isEmpty()) {
            return false;
        }

        PengelolaRiwayat.simpanTransaksi(transaksiAktif);

        daftarTransaksi.add(transaksiAktif);

        transaksiAktif = null;

        return true;
    }

    // Membatalkan transaksi yang sedang dibuat
    public void batalkanTransaksi() {
        transaksiAktif = null;
    }

    // Mengambil transaksi yang sedang dibuat
    public Transaksi getTransaksiAktif() {
        return transaksiAktif;
    }

    // Mengambil seluruh riwayat transaksi
    public ArrayList<Transaksi> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    // Menghitung total pesanan sementara
    public int getTotalPesanan() {

        if (transaksiAktif == null) {
            return 0;
        }

        return transaksiAktif.hitungTotal();
    }
}
