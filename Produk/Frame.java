package com.Produk;

public class Frame extends Produk {
    public Frame(int id, String nama, double harga, String deskripsi) {
        super(id, nama, harga, deskripsi);
    }

    @Override
    public String getKategori() { return "Frame"; }
}
