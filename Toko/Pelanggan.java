package com.Toko;

import com.Member.*;
import com.Member.All.*;
import com.Produk.*;
import com.Util.OpticUtil;
import java.util.ArrayList;
import java.util.List;

/**
 * Kelas Pelanggan mewakili pembeli di toko.
 * Konsep: Komposisi (memiliki list produk & member)
 */
public class Pelanggan {
    private String nama;
    private double saldo;
    private List<Produk> keranjang;
    private IMember member;

    public Pelanggan(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
        this.keranjang = new ArrayList<>();
        this.member = new NonMember(nama);
    }

    public String getNama() { return nama; }
    public double getSaldo() { return saldo; }
    public List<Produk> getKeranjang() { return keranjang; }
    public IMember getMember() { return member; }
    public void setMember(IMember member) { this.member = member; }

    public void bayar(double jumlah) { saldo -= jumlah; }

    public void tampilkanKeranjang() {
        System.out.println("--- Isi Keranjang ---");
        if (keranjang.isEmpty()) System.out.println("Keranjang kosong.");
        else {
            for (Produk p : keranjang) System.out.println(p);
        }
        System.out.println("Saldo: " + OpticUtil.formatRupiah(saldo));
    }
}
