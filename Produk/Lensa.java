package com.Produk;

public class Lensa extends Produk {
    public enum Jenis { MINUS, PLUS, SILINDER }

    private final Jenis jenis;
    private final double ukuran; // 0.5 .. 20.0 (kelipatan 0.5)

    /** Harga lensa: ukuran × 100.000 (proporsional untuk pecahan) */
    public static int hargaUntuk(double ukuran) {
        return (int) Math.round(ukuran * 100_000);
    }

    public Lensa(int id, Jenis jenis, double ukuran) {
        super(id,
                namaLensa(jenis, ukuran),
                hargaUntuk(ukuran),
                deskripsiLensa(jenis, ukuran));
        this.jenis = jenis;
        this.ukuran = ukuran;
    }

    private static String fmtUkuran(double u) {
        // tampilkan tanpa .0 jika bulat, atau dengan .5 / .0x sesuai input
        if (Math.abs(u - Math.rint(u)) < 1e-9) {
            return String.valueOf((long) Math.rint(u));
        }
        // Tampilkan maksimum 2 digit desimal agar 2.5 tidak jadi 2.50
        String s = String.valueOf(u);
        // rapikan trailing zero
        if (s.contains(".")) s = s.replaceAll("0+$", "").replaceAll("\\.$", "");
        return s;
    }

    private static String namaLensa(Jenis j, double u) {
        String su = fmtUkuran(u);
        return switch (j) {
            case MINUS -> "Lensa Minus -" + su;
            case PLUS ->  "Lensa Plus +"  + su;
            case SILINDER -> "Lensa Silinder " + su;
        };
    }

    private static String deskripsiLensa(Jenis j, double u) {
        String su = fmtUkuran(u);
        return switch (j) {
            case MINUS -> "Lensa MINUS " + su;
            case PLUS  -> "Lensa PLUS " + su;
            case SILINDER -> "Lensa SILINDER " + su;
        };
    }

    public Jenis getJenis() { return jenis; }
    public double getUkuran() { return ukuran; }

    @Override
    public String getKategori() { return "Lensa"; }
}
