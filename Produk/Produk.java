package com.Produk;

/**
 * Abstraksi produk — superclass untuk semua jenis produk.
 * Menyimpan atribut umum: id, nama, harga, deskripsi
 */
public abstract class Produk {
    protected int id;
    protected String nama;
    protected double harga;
    protected String deskripsi;

    public Produk(int id, String nama, double harga, String deskripsi) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public abstract String getKategori();

    @Override
    public String toString() {
        return "ID[" + id + "], " + nama + " - " + deskripsi + ", Harga: Rp" + harga;
    }
}
