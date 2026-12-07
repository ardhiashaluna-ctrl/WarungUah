
package com.mycompany.warunguah.model;

import java.io.*;
import java.util.ArrayList;

public class PengelolaMenu {

    private static final String FILE_MENU = "menu.csv";

    public static void simpanMenu(ArrayList<Menu> daftarMenu) {

        try (PrintWriter output = new PrintWriter(
                new FileWriter(FILE_MENU))) {

            output.println("ID;Nama;Jenis;Harga");

            for (Menu menu : daftarMenu) {
                output.println(
                        menu.getId() + ";"
                        + menu.getNama() + ";"
                        + menu.getJenis() + ";"
                        + menu.getHarga()
                );
            }

        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    public static ArrayList<Menu> bacaMenu() {

        ArrayList<Menu> daftarMenu = new ArrayList<>();
        File file = new File(FILE_MENU);

        if (!file.exists()) {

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

            simpanMenu(daftarMenu);
            return daftarMenu;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String baris;
            reader.readLine();

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(";", -1);

                if (data.length != 4) {
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String nama = data[1];
                String jenis = data[2];
                int harga = Integer.parseInt(data[3]);

                if (jenis.equals("Makanan")) {
                    daftarMenu.add(new Makanan(id, nama, harga));
                } else if (jenis.equals("Minuman")) {
                    daftarMenu.add(new Minuman(id, nama, harga));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal membaca menu: " + e.getMessage());
        }

        return daftarMenu;
    }
}
