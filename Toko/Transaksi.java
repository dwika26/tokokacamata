package com.Toko;

import com.Member.All.*;
import com.Produk.*;
import com.Util.OpticUtil;
import java.util.*;

/**
 * Kelas Transaksi merepresentasikan sistem pembayaran dan riwayat pembelian.
 *
 * Konsep PBO:
 * - Komposisi: Transaksi berisi Pelanggan dan Produk
 * - Polimorfisme: Produk bisa berupa Frame atau Lensa
 * - Enkapsulasi: Data diatur melalui method publik (tidak langsung diakses)
 */
public class Transaksi {
    private String namaToko;
    private List<Produk> daftarProduk;
    private List<String> riwayat;
    private Promo promo;

    public Transaksi(String namaToko, Promo promo) {
        this.namaToko = namaToko;
        this.promo = promo;
        this.daftarProduk = new ArrayList<>();
        this.riwayat = new ArrayList<>();
    }

    public String getNama() {
        return namaToko;
    }

    // Menambahkan produk ke dalam daftar toko
    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    // Menampilkan semua produk yang tersedia di toko
    public void tampilkanProduk() {
        for (Produk p : daftarProduk) {
            System.out.println(p);
        }
    }

    // Tambahkan produk ke keranjang pelanggan berdasarkan ID
    public void tambahKeKeranjang(Pelanggan pelanggan, int id) {
        for (Produk p : daftarProduk) {
            if (p.getId() == id) {
                pelanggan.getKeranjang().add(p);
                System.out.println(p.getNama() + " telah ditambahkan ke keranjang!");
                return;
            }
        }
        System.out.println("Produk tidak ditemukan!");
    }

    // Tambah lensa dinamis berdasarkan input pengguna
    public void tambahLensaDinamis(Pelanggan pelanggan, Scanner input) {
        System.out.println("=== Tambah Lensa ===");
        System.out.println("Jenis lensa yang bisa dipilih: ");
        System.out.println("1. Minus");
        System.out.println("2. Plus");
        System.out.println("3. Silinder");

        System.out.print("Berapa jenis lensa yang ingin dibuat? ");
        int jumlah = Integer.parseInt(input.nextLine());

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Pilih jenis ke-" + i + " (1=Minus, 2=Plus, 3=Silinder): ");
            int jenis = Integer.parseInt(input.nextLine());

            String nama = switch (jenis) {
                case 1 -> "Lensa Minus";
                case 2 -> "Lensa Plus";
                case 3 -> "Lensa Silinder";
                default -> "Lensa Tidak Dikenal";
            };

            System.out.print("Masukkan ukuran (1–20): ");
            int ukuran = Integer.parseInt(input.nextLine());
            if (ukuran < 1 || ukuran > 20) ukuran = 1;

            double harga = ukuran * 100000;
            pelanggan.getKeranjang().add(new Lensa(jenis, nama + " " + ukuran, harga, "Ukuran " + ukuran));
        }
    }

    // Proses pembelian interaktif (pembayaran + member)
    public void prosesPembelianInteraktif(Pelanggan pelanggan, Scanner input) {
        if (pelanggan.getKeranjang().isEmpty()) {
            System.out.println("Keranjang kosong. Tambahkan produk terlebih dahulu!");
            return;
        }

        // Tanya nama dan status member
        System.out.print("Apakah ingin menjadi member? (y/n): ");
        String jawab = input.nextLine();

        System.out.print("Masukkan nama Anda: ");
        String nama = input.nextLine();
        pelanggan.setNama(nama); // update nama pelanggan

        if (jawab.equalsIgnoreCase("y")) {
            pelanggan.setMember(new Member(nama, 0.25));
            System.out.println("Selamat! Anda terdaftar sebagai Member Premium (Diskon 25%).");
        } else {
            pelanggan.setMember(new NonMember(nama, 0.0));
            System.out.println("Anda melanjutkan sebagai Non-Member.");
        }

        // Hitung total belanja
        double total = 0;
        System.out.println("\n=== Ringkasan Pembelian ===");
        System.out.println("Nama: " + pelanggan.getNama());
        System.out.println("Barang dibeli:");
        for (Produk p : pelanggan.getKeranjang()) {
            System.out.println(" - " + p.getNama() + " (" + OpticUtil.formatRupiah(p.getHarga()) + ")");
            total += p.getHarga();
        }

        // Terapkan diskon jika member
        double diskon = total * pelanggan.getMember().getDiskon();
        double totalBayar = total - diskon;

        System.out.println("Subtotal: " + OpticUtil.formatRupiah(total));
        System.out.println("Diskon Member (" + (pelanggan.getMember().getDiskon() * 100) + "%): -" + OpticUtil.formatRupiah(diskon));
        System.out.println("Total Bayar: " + OpticUtil.formatRupiah(totalBayar));

        // Simpan ke riwayat
        riwayat.add("Transaksi oleh " + pelanggan.getNama() + " sebesar " + OpticUtil.formatRupiah(totalBayar));

        // Kosongkan keranjang setelah bayar
        pelanggan.getKeranjang().clear();

        System.out.println("\nTransaksi berhasil!");
    }

    // Menampilkan daftar riwayat transaksi
    public void tampilkanRiwayat() {
        System.out.println("\n=== RIWAYAT TRANSAKSI ===");
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada transaksi.");
        } else {
            for (String s : riwayat) {
                System.out.println(s);
            }
        }
    }
}
