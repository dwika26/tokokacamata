package com.App;

import com.Produk.*;
import com.Toko.*;
import com.Member.*;
import com.Member.All.*;
import java.util.Scanner;

/**
 * Kelas utama yang menjalankan program toko kacamata.
 *
 * Konsep PBO yang digunakan:
 * - Enkapsulasi: semua interaksi toko dilakukan lewat method publik
 * - Komposisi: Toko memiliki Produk, Pelanggan, dan Transaksi
 * - Polimorfisme: Produk dapat berupa Frame atau Lensa
 * - Abstraksi: detail perhitungan disembunyikan di kelas Transaksi dan Promo
 */
public class TokoKacamataDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ======================================
        // 1️⃣ Membuat objek toko terlebih dahulu
        // ======================================
        TokoKacamata toko = new TokoKacamata("Optik Vision");
        // Objek ini mewakili toko utama yang menampung semua produk dan transaksi

        // ======================================
        // 2️⃣ Tambahkan produk awal toko
        // ======================================
        toko.tambahProduk(new Frame(1, "Frame Metal", 250000, "Ringan dan kokoh"));
        toko.tambahProduk(new Frame(2, "Frame Kayu", 350000, "Gaya klasik natural"));
        toko.tambahProduk(new Frame(3, "Frame Titanium", 550000, "Premium ringan"));
        toko.tambahProduk(new Lensa(4, "Lensa Minus", 100000, "Untuk mata minus"));
        toko.tambahProduk(new Lensa(5, "Lensa Plus", 100000, "Untuk mata plus"));
        toko.tambahProduk(new Lensa(6, "Lensa Silinder", 100000, "Untuk mata silinder"));

        // ======================================
        // 3️⃣ Informasi pembuka dan promo
        // ======================================
        System.out.println("=== SELAMAT DATANG DI " + toko.getNama().toUpperCase() + " ===");
        System.out.println("\nDaftar produk awal kami:\n");
        toko.tampilkanProduk();

        System.out.println("\n=== INFO PROMO ===");
        System.out.println("Member Premium mendapatkan diskon 25% untuk semua pembelian!");

        // ======================================
        // 4️⃣ Membuat pelanggan baru (default)
        // ======================================
        Pelanggan pelanggan = new Pelanggan("User", 5000000);
        // saldo 5 juta untuk simulasi pembelian

        // ======================================
        // 5️⃣ Menu interaktif utama
        // ======================================
        while (true) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Pilih Frame");
            System.out.println("2. Tambah Lensa");
            System.out.println("3. Lihat Keranjang");
            System.out.println("4. Bayar");
            System.out.println("5. Lihat Riwayat Transaksi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            int pilih = Integer.parseInt(input.nextLine());

            switch (pilih) {
                case 1 -> {
                    toko.tampilkanProduk();
                    System.out.print("Masukkan ID frame: ");
                    int id = Integer.parseInt(input.nextLine());
                    toko.tambahKeKeranjang(pelanggan, id);
                }
                case 2 -> toko.tambahLensaDinamis(pelanggan, input);
                case 3 -> pelanggan.tampilkanKeranjang();
                case 4 -> toko.prosesPembelianInteraktif(pelanggan, input);
                case 5 -> toko.tampilkanRiwayat();
                case 6 -> {
                    System.out.println("Terima kasih telah berbelanja di " + toko.getNama() + "!");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
