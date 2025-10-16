package com.Member.All;

/**
 * Kelas Member merepresentasikan pelanggan yang terdaftar dengan diskon tertentu.
 * Biasanya diskon sebesar 25% (0.25).
 */
public class Member extends MemberAbs {

    public Member(String nama, double diskon) {
        super(nama, diskon);
    }

    @Override
    public String toString() {
        return "Member Premium [" + nama + "] - Diskon " + (diskon * 100) + "%";
    }
}
