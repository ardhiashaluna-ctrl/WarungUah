
package com.mycompany.warunguah.model;

import java.io.File;
import java.util.ArrayList;

public class PengelolaTransaksi {

    private static int nomorTerakhir = 0;

    public static String buatIdTransaksi() {

        nomorTerakhir++;

        return String.format("TR%03d", nomorTerakhir);
    }

    public static void perbaruiNomorTransaksi() {

        ArrayList<Transaksi> daftarTransaksi =
                PengelolaRiwayat.bacaTransaksi();

        int nomorTerbesar = 0;

        for (Transaksi transaksi : daftarTransaksi) {

            String id = transaksi.getIdTransaksi();

            try {
                int nomor = Integer.parseInt(id.substring(2));

                if (nomor > nomorTerbesar) {
                    nomorTerbesar = nomor;
                }

            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                // Mengabaikan ID transaksi yang formatnya tidak sesuai.
            }
        }

        nomorTerakhir = nomorTerbesar;
    }
}

