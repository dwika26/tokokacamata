package com.Toko;

import com.Util.OpticUtil;

/**
 * Menyimpan data transaksi (nama pelanggan dan total belanja)
 */
public class History {
    private String namaPelanggan;
    private double total;

    public History(String nama, double total) {
        this.namaPelanggan = nama;
        this.total = total;
    }

    @Override
    public String toString() {
        return "Pelanggan: " + namaPelanggan + " | Total: " + OpticUtil.formatRupiah(total);
    }
}
