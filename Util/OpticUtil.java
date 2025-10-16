package com.Util;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Utility class untuk format angka ke mata uang Rupiah.
 */
public class OpticUtil {
    public static String formatRupiah(double jumlah) {
        Locale localeID = new Locale("id", "ID");
        return NumberFormat.getCurrencyInstance(localeID).format(jumlah);
    }
}
