package com.Produk;

public class Lensa extends Produk {
    public Lensa(int id, String nama, double harga, String deskripsi) {
        super(id, nama, harga, deskripsi);
    }

    @Override
    public String getKategori() { return "Lensa"; }
}
