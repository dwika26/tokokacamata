package com.App;

import com.Produk.*;
import com.Toko.*;
import com.Member.*;
import com.Member.All.*;
import java.util.Scanner;

public class TokoKacamataDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1) Buat TOKO dulu
        Transaksi toko = new Transaksi("Optic Vision");

        // 2) Baru set PROMO (25% khusus member)
        Promo promo = new Promo(0.25);
        toko.setPromo(promo);

        // 3) Tambahkan produk (frame; lensa kustom lewat menu)
        toko.tambahProduk(new Frame(1, "Frame Metal", 250_000, "Bahan logam ringan"));
        toko.tambahProduk(new Frame(2, "Frame Kayu", 350_000, "Gaya klasik natural"));
        toko.tambahProduk(new Frame(3, "Frame Titanium", 550_000, "Premium, super ringan"));

        // 4) Pelanggan default
        Pelanggan pelanggan = new Pelanggan("User", 5_000_000);

        // 5) Tampilkan pembuka (katalog + info lensa + promo)
        toko.tampilanPembuka();

        // 6) Menu
        while (true) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Frame ke Keranjang");
            System.out.println("3. Tambah Lensa Kustom (Minus/Plus/Silinder)");
            System.out.println("4. Lihat Keranjang");
            System.out.println("5. Bayar");
            System.out.println("6. Lihat Riwayat Transaksi");
            System.out.println("7. Keluar");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input bukan angka.");
                continue;
            }

            switch (pilih) {
                case 1 -> toko.tampilkanProduk();
                case 2 -> {
                    toko.tampilkanProduk();
                    System.out.print("Masukkan ID frame: ");
                    try {
                        int id = Integer.parseInt(input.nextLine().trim());
                        toko.tambahKeKeranjang(pelanggan, id);
                    } catch (NumberFormatException e) {
                        System.out.println("ID tidak valid.");
                    }
                }
                case 3 -> toko.tambahLensaKustom(pelanggan, input);
                case 4 -> pelanggan.tampilkanKeranjang();
                case 5 -> {
                    boolean keluar = toko.prosesPembayaranDenganOpsMember(pelanggan, input);
                    if (keluar) {
                        System.out.println("Terima kasih telah berbelanja di " + toko.getNama() + "!");
                        return;
                    }
                }
                case 6 -> toko.tampilkanRiwayat();
                case 7 -> {
                    System.out.println("Terima kasih telah berbelanja di " + toko.getNama() + "!");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
