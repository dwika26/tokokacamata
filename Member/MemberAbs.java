package com.Member;

import com.Produk.Promo;

/**
 * Kelas abstrak untuk semua tipe member.
 * Menyediakan perilaku umum (poin dan hitung diskon)
 */
public abstract class MemberAbs implements IMember {
    protected String nama;
    protected int poin;

    public MemberAbs(String nama, int poin) {
        this.nama = nama;
        this.poin = poin;
    }

    public void tambahPoin(int p) { poin += p; }

    public double hitungTotal(double harga, Promo promo) {
        double diskon = promo.getDiscount(getType()) * harga;
        return harga - diskon;
    }

    public String toString() {
        return "Nama: " + nama + ", Poin: " + poin + ", Tipe: " + getType();
    }
}
