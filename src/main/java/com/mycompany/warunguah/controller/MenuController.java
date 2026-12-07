
package com.mycompany.warunguah.controller;

import com.mycompany.warunguah.model.Menu;
import com.mycompany.warunguah.model.Makanan;
import com.mycompany.warunguah.model.Minuman;
import com.mycompany.warunguah.model.PengelolaMenu;

import java.util.ArrayList;

public class MenuController {

    private ArrayList<Menu> daftarMenu;

    public MenuController() {
        daftarMenu = PengelolaMenu.bacaMenu();
    }

    // Mengambil seluruh daftar menu
    public ArrayList<Menu> getDaftarMenu() {
        return daftarMenu;
    }

    // Membuat ID menu otomatis
    private int buatIdMenu() {
        int idTerbesar = 0;

        for (Menu menu : daftarMenu) {
            if (menu.getId() > idTerbesar) {
                idTerbesar = menu.getId();
            }
        }

        return idTerbesar + 1;
    }

    // Menambahkan menu baru
    public boolean tambahMenu(String nama, String jenis, int harga) {

        if (nama == null || nama.trim().isEmpty()
                || harga < 0) {
            return false;
        }

        int id = buatIdMenu();

        Menu menu;

        if (jenis.equals("Makanan")) {
            menu = new Makanan(id, nama.trim(), harga);
        } else if (jenis.equals("Minuman")) {
            menu = new Minuman(id, nama.trim(), harga);
        } else {
            return false;
        }

        daftarMenu.add(menu);
        PengelolaMenu.simpanMenu(daftarMenu);

        return true;
    }

    // Mengedit nama dan harga menu
    public boolean editMenu(int id, String nama, int harga) {

        if (nama == null || nama.trim().isEmpty()
                || harga < 0) {
            return false;
        }

        for (Menu menu : daftarMenu) {

            if (menu.getId() == id) {
                menu.setNama(nama.trim());
                menu.setHarga(harga);

                PengelolaMenu.simpanMenu(daftarMenu);
                return true;
            }
        }

        return false;
    }

    // Menghapus menu
    public boolean hapusMenu(int id) {

        for (int i = 0; i < daftarMenu.size(); i++) {

            if (daftarMenu.get(i).getId() == id) {
                daftarMenu.remove(i);

                PengelolaMenu.simpanMenu(daftarMenu);
                return true;
            }
        }

        return false;
    }
}
