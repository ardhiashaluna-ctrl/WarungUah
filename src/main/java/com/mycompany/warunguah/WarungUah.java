
package com.mycompany.warunguah;

import com.mycompany.warunguah.model.Transaksi;
import com.mycompany.warunguah.model.Minuman;
import com.mycompany.warunguah.model.Makanan;
import com.mycompany.warunguah.model.Menu;

import java.util.ArrayList;
import java.util.Scanner;

public class WarungUah {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Menu> daftarMenu = new ArrayList<>();
        ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

        daftarMenu.add(new Makanan(1, "Pecel", 0));
        daftarMenu.add(new Makanan(2, "Soto", 0));
        daftarMenu.add(new Makanan(3, "Rujak Soun", 0));
        daftarMenu.add(new Makanan(4, "Lontong Sayur", 0));
        daftarMenu.add(new Makanan(5, "Nasi Sayur", 0));
        daftarMenu.add(new Makanan(6, "Lontong Kecap", 0));
        daftarMenu.add(new Makanan(7, "Gorengan", 0));
        daftarMenu.add(new Minuman(8, "Es Cendol", 0));
        daftarMenu.add(new Minuman(9, "Es Teh", 0));
        daftarMenu.add(new Minuman(10, "Es Cincau", 0));
        daftarMenu.add(new Minuman(11, "Air Mineral", 0));

        int pilihan;

        do {
            System.out.println("\n=== WARUNGUH ===");
            System.out.println("1. Lihat Menu");
            System.out.println("2. Catat Pembelian");
            System.out.println("3. Lihat Riwayat");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    System.out.println("\n=== DAFTAR MENU ===");

                    for (Menu menu : daftarMenu) {
                        System.out.println(menu.getId() + ". "
                                + menu.getNama() + " - "
                                + menu.getJenis()
                                + " - Rp" + menu.getHarga());
                    }
                    break;

                case 2:
                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String nama = input.nextLine();

                    Transaksi transaksi =
                            new Transaksi("TR" + (daftarTransaksi.size() + 1), nama);

                    String lanjut;

                    do {
                        System.out.print("Masukkan ID menu: ");
                        int id = input.nextInt();

                        Menu menuDipilih = null;

                        for (Menu menu : daftarMenu) {
                            if (menu.getId() == id) {
                                menuDipilih = menu;
                                break;
                            }
                        }

                        if (menuDipilih != null) {
                            System.out.print("Masukkan jumlah: ");
                            int jumlah = input.nextInt();

                            if (jumlah > 0) {
                                transaksi.tambahPesanan(menuDipilih, jumlah);

                                System.out.println("Pesanan berhasil ditambahkan!");
                            } else {
                                System.out.println("Jumlah harus lebih dari 0.");
                            }
                        } else {
                            System.out.println("Menu tidak ditemukan.");
                        }

                        input.nextLine();
                        System.out.print("Tambah menu lain? (y/n): ");
                        lanjut = input.nextLine();

                    } while (lanjut.equalsIgnoreCase("y"));

                    if (!transaksi.getDaftarMenu().isEmpty()) {
                        daftarTransaksi.add(transaksi);

                        System.out.println("\nPesanan berhasil dicatat!");
                        System.out.println("Pelanggan: " + nama);
                        System.out.println("Total: Rp" + transaksi.hitungTotal());
                    } else {
                        System.out.println("Tidak ada pesanan yang dicatat.");
                    }
                    break;

                case 3:
                    System.out.println("\n=== RIWAYAT PEMBELIAN ===");

                    for (Transaksi data : daftarTransaksi) {
                        System.out.println("ID: " + data.getIdTransaksi());
                        System.out.println("Pelanggan: " + data.getNamaPelanggan());
                        System.out.println("Total: Rp" + data.hitungTotal());
                        System.out.println("-------------------------");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah menggunakan WarungUah!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 4);

        input.close();
    }
}
