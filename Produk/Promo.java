package com.Produk;

import com.Member.MemberType;

/**
 * Promo hanya berlaku bagi Member
 */
public class Promo {
    private double memberDiscount;

    public Promo(double memberDiscount) {
        this.memberDiscount = memberDiscount;
    }

    public double getDiscount(MemberType tipe) {
        return (tipe == MemberType.MEMBER) ? memberDiscount : 0.0;
    }
}
