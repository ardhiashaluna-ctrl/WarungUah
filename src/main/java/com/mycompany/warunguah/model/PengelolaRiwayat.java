
package com.mycompany.warunguah.model;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class PengelolaRiwayat {

    private static final String FILE_RIWAYAT = "transaksi.csv";

    public static void simpanTransaksi(Transaksi transaksi) {

        File file = new File(FILE_RIWAYAT);
        boolean fileBaru = !file.exists() || file.length() == 0;

        try (PrintWriter output = new PrintWriter(
                new FileWriter(file, true))) {

            if (fileBaru) {
                output.println(
                    "ID Transaksi;Nama Pelanggan;Tanggal;ID Menu;"
                    + "Nama Menu;Jenis;Harga;Jumlah"
                );
            }

            for (int i = 0; i < transaksi.getDaftarMenu().size(); i++) {

                Menu menu = transaksi.getDaftarMenu().get(i);

                output.println(
                    transaksi.getIdTransaksi() + ";"
                    + transaksi.getNamaPelanggan() + ";"
                    + transaksi.getTanggal() + ";"
                    + menu.getId() + ";"
                    + menu.getNama() + ";"
                    + menu.getJenis() + ";"
                    + transaksi.getDaftarHarga().get(i) + ";"
                    + transaksi.getDaftarJumlah().get(i)
                );
            }

        } catch (IOException e) {
            System.out.println(
                "Gagal menyimpan riwayat: " + e.getMessage()
            );
        }
    }

    public static ArrayList<Transaksi> bacaTransaksi() {

        LinkedHashMap<String, Transaksi> dataTransaksi =
                new LinkedHashMap<>();

        File file = new File(FILE_RIWAYAT);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String baris;
            reader.readLine();

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(";", -1);

                if (data.length != 8) {
                    continue;
                }

                String idTransaksi = data[0];
                String namaPelanggan = data[1];
                LocalDate tanggal = LocalDate.parse(data[2]);

                int idMenu = Integer.parseInt(data[3]);
                String namaMenu = data[4];
                String jenis = data[5];
                int harga = Integer.parseInt(data[6]);
                int jumlah = Integer.parseInt(data[7]);

                Transaksi transaksi = dataTransaksi.get(idTransaksi);

                if (transaksi == null) {

                    transaksi = new Transaksi(
                        idTransaksi,
                        namaPelanggan,
                        tanggal
                    );

                    dataTransaksi.put(idTransaksi, transaksi);
                }

                Menu menu;

                if (jenis.equals("Makanan")) {
                    menu = new Makanan(idMenu, namaMenu, harga);
                } else {
                    menu = new Minuman(idMenu, namaMenu, harga);
                }

                transaksi.tambahPesanan(menu, jumlah, harga);
            }

        } catch (IOException | NumberFormatException
                 | java.time.format.DateTimeParseException e) {

            System.out.println(
                "Gagal membaca riwayat: " + e.getMessage()
            );
        }

        return new ArrayList<>(dataTransaksi.values());
    }
}
