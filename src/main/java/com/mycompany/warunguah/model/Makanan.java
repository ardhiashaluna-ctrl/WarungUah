package com.mycompany.warunguah.model;

public class Makanan extends Menu {

    public Makanan(int id, String nama, int harga) {
        super(id, nama, harga);
    }

    @Override
    public String getJenis() {
        return "Makanan";
    }
}