package com.mycompany.warunguah.model;

public class Minuman extends Menu {

    public Minuman(int id, String nama, int harga) {
        super(id, nama, harga);
    }

    @Override
    public String getJenis() {
        return "Minuman";
    }
}