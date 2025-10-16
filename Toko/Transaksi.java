package com.Toko;

import java.util.*;
import com.Member.*;
import com.Member.All.*;
import com.Produk.*;
import com.Produk.Lensa.Jenis;
import com.Util.OpticUtil;

public class Transaksi {
    private String nama;
    private double kas;
    private Promo promo; // bisa diset belakangan
    private List<Produk> daftarProduk = new ArrayList<>();
    private List<History> daftarHistory = new ArrayList<>();
    private int nextId = 1000; // ID item dinamis

    public Transaksi(String nama) {
        this.nama = nama;
        this.promo = new Promo(0.0);
    }
    public Transaksi(String nama, Promo promo) {
        this.nama = nama;
        this.promo = (promo != null) ? promo : new Promo(0.0);
    }
    public void setPromo(Promo promo) { this.promo = (promo != null) ? promo : new Promo(0.0); }
    public String getNama() { return nama; }

    /** Tampilkan pembuka: katalog + info lensa & promo. */
    public void tampilanPembuka() {
        System.out.println("=== SELAMAT DATANG DI " + nama.toUpperCase() + " ===");
        tampilkanProduk();
        System.out.println("\n--- Informasi Lensa Kustom ---");
        System.out.println("* Tersedia jenis: MINUS, PLUS, SILINDER");
        System.out.println("* Ukuran 0,5–20,0 (kelipatan 0,5). Harga = ukuran × Rp100.000");
        System.out.println("* Contoh: Minus 8 = Rp800.000; Silinder 4,5 = Rp450.000");
        System.out.println("\n=== INFO PROMO ===");
        System.out.println("Member mendapatkan diskon 25% untuk semua pembelian!");
    }

    public void tambahProduk(Produk p) { daftarProduk.add(p); }

    public void tampilkanProduk() {
        System.out.println("\n--- Daftar Produk (Frame) ---");
        for (Produk p : daftarProduk) System.out.println(p);
        System.out.println("\n--- Info Lensa Kustom ---");
        System.out.println("MINUS/PLUS/SILINDER | Ukuran 0,5–20,0 | Harga=ukuran×Rp100.000");
    }

    public void tambahKeKeranjang(Pelanggan pelanggan, int id) {
        for (Produk p : daftarProduk) {
            if (p.getId() == id) {
                pelanggan.getKeranjang().add(p);
                System.out.println(p.getNama() + " ditambahkan ke keranjang.");
                return;
            }
        }
        System.out.println("Produk dengan ID tersebut tidak ditemukan.");
    }

    /** Tambah lensa kustom: bisa banyak jenis & ukuran (0.5 step). */
    public void tambahLensaKustom(Pelanggan pelanggan, Scanner in) {
        System.out.println("\n=== Tambah Lensa Kustom ===");
        System.out.println("Ketik 'selesai' untuk berhenti menambah lensa.");
        while (true) {
            System.out.print("Pilih jenis (minus/plus/silinder) atau 'selesai': ");
            String jenisStr = in.nextLine().trim().toLowerCase();
            if (jenisStr.equals("selesai")) break;

            Jenis jenis = switch (jenisStr) {
                case "minus" -> Jenis.MINUS;
                case "plus" -> Jenis.PLUS;
                case "silinder", "cyl" -> Jenis.SILINDER;
                default -> null;
            };
            if (jenis == null) {
                System.out.println("Jenis tidak dikenal.");
                continue;
            }

            System.out.print("Masukkan ukuran (0,5–20,0; kelipatan 0,5): ");
            double ukuran;
            try {
                String raw = in.nextLine().trim().replace(',', '.'); // dukung koma
                ukuran = Double.parseDouble(raw);
            } catch (NumberFormatException e) {
                System.out.println("Ukuran tidak valid.");
                continue;
            }

            if (ukuran < 0.5 || ukuran > 20.0) {
                System.out.println("Ukuran harus di antara 0,5 sampai 20,0.");
                continue;
            }
            // validasi kelipatan 0.5 → ukuran*2 harus bilangan bulat
            double duaKali = ukuran * 2.0;
            if (Math.abs(duaKali - Math.rint(duaKali)) > 1e-9) {
                System.out.println("Ukuran harus kelipatan 0,5 (contoh: 0,5 / 1,0 / 1,5 / 2,0 / ...).");
                continue;
            }

            Lensa lensa = new Lensa(nextId++, jenis, ukuran);
            pelanggan.getKeranjang().add(lensa);
            System.out.println(lensa.getNama() + " : " + OpticUtil.formatRupiah(lensa.getHarga()) + " ditambahkan.");
        }
    }

    /** Checkout — SELALU tanya status member tiap transaksi. Return true jika user memilih keluar. */
    public boolean prosesPembayaranDenganOpsMember(Pelanggan pelanggan, Scanner in) {
        if (pelanggan.getKeranjang().isEmpty()) {
            System.out.println("Keranjang masih kosong.");
            return false;
        }

        double subtotal = pelanggan.getKeranjang().stream().mapToDouble(Produk::getHarga).sum();

        // --- Perubahan di sini: selalu tanya status member ---
        System.out.print("Apakah Anda sudah menjadi member? (ya/tidak): ");
        boolean jawabMember = in.nextLine().trim().equalsIgnoreCase("ya");

        String namaUntukStruk;
        boolean jadiMember;

        if (jawabMember) {
            System.out.print("Masukkan nama member: ");
            String nm = in.nextLine().trim();
            if (nm.isEmpty()) nm = pelanggan.getNama();
            pelanggan.setMember(new Member(nm, 0));
            namaUntukStruk = nm;
            jadiMember = true;
        } else {
            System.out.print("Masukkan nama untuk struk: ");
            String nm = in.nextLine().trim();
            if (nm.isEmpty()) nm = pelanggan.getNama();
            pelanggan.setMember(new NonMember(nm)); // pastikan status transaksi ini non-member
            namaUntukStruk = nm;
            jadiMember = false;
        }

        double diskon = jadiMember ? subtotal * promo.getDiscount(MemberType.MEMBER) : 0.0;
        double totalBayar = subtotal - diskon;

        if (pelanggan.getSaldo() < totalBayar) {
            System.out.println("Saldo tidak cukup. Total: " + OpticUtil.formatRupiah(totalBayar));
            return false;
        }

        // Ringkasan
        System.out.println("\n=== RINGKASAN PEMBELIAN ===");
        System.out.println("Nama       : " + namaUntukStruk + (jadiMember ? " (Member)" : " (Non-member)"));
        System.out.println("Item dibeli:");
        for (Produk p : pelanggan.getKeranjang()) {
            System.out.println(" - " + p.getNama() + " : " + OpticUtil.formatRupiah(p.getHarga()));
        }
        System.out.println("-------------------------------");
        System.out.println("Subtotal   : " + OpticUtil.formatRupiah(subtotal));
        if (jadiMember) System.out.println("Diskon 25% : -" + OpticUtil.formatRupiah(diskon));
        System.out.println("Total Bayar: " + OpticUtil.formatRupiah(totalBayar));

        System.out.print("Lanjutkan pembayaran? (ya/tidak): ");
        if (!in.nextLine().trim().equalsIgnoreCase("ya")) {
            System.out.println("Pembayaran dibatalkan.");
            return false;
        }

        pelanggan.bayar(totalBayar);
        kas += totalBayar;
        daftarHistory.add(new History(namaUntukStruk, totalBayar, new ArrayList<>(pelanggan.getKeranjang())));

        pelanggan.getKeranjang().clear();
        System.out.println("Transaksi berhasil! Terima kasih.");

        while (true) {
            System.out.print("Kembali ke menu (1) atau keluar (2)? ");
            String pilih = in.nextLine().trim();
            if (pilih.equals("1")) return false;
            if (pilih.equals("2")) return true;
            System.out.println("Pilihan tidak valid.");
        }
    }

    public void tampilkanRiwayat() {
        if (daftarHistory.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("\n--- Riwayat Transaksi ---");
        int i = 1;
        for (History h : daftarHistory) {
            System.out.printf("%d) %s%n", i++, h);
        }
    }
}
