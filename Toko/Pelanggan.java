package com.Toko;

import java.util.ArrayList;
import java.util.List;
import com.Member.All.*;
import com.Produk.*;

/**
 * Kelas Pelanggan merepresentasikan pembeli dalam sistem toko kacamata.
 * Setiap pelanggan memiliki nama, saldo, daftar keranjang, dan status member.
 * Konsep OOP: enkapsulasi (mengatur akses atribut dengan getter & setter)
 */
public class Pelanggan {
    private String nama;
    private double saldo;
    private List<Produk> keranjang;
    private MemberAbs member;

    public Pelanggan(String nama, double saldo) {
        this.nama = nama;
        this.saldo = saldo;
        this.keranjang = new ArrayList<>();
        this.member = new NonMember("Non Member", 0.0); // default non member
    }

    // ===============================
    // Getter & Setter
    // ===============================
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public List<Produk> getKeranjang() {
        return keranjang;
    }

    public MemberAbs getMember() {
        return member;
    }

    public void setMember(MemberAbs member) {
        this.member = member;
    }

    // ===============================
    // Metode Tambahan
    // ===============================
    public void tampilkanKeranjang() {
        System.out.println("\n=== Keranjang Belanja " + nama + " ===");
        if (keranjang.isEmpty()) {
            System.out.println("(Keranjang kosong)");
        } else {
            for (Produk p : keranjang) {
                System.out.println(" - " + p);
            }
        }
    }

    @Override
    public String toString() {
        return "Pelanggan: " + nama + " | Saldo: Rp" + saldo + " | Status: " + member.getClass().getSimpleName();
    }
}
