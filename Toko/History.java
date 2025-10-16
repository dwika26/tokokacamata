package com.Toko;

import java.util.List;
import com.Produk.Produk;
import com.Util.OpticUtil;

public class History {
    private final String namaPelanggan;
    private final double total;
    private final List<Produk> items;

    public History(String nama, double total, List<Produk> items) {
        this.namaPelanggan = nama;
        this.total = total;
        this.items = items;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Pelanggan: ")
                .append(namaPelanggan)
                .append(" | Total: ")
                .append(OpticUtil.formatRupiah(total))
                .append(" | Items: ");
        for (int i = 0; i < items.size(); i++) {
            sb.append(items.get(i).getNama());
            if (i < items.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}
