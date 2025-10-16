package com.Member.All;

/**
 * Kelas NonMember merepresentasikan pelanggan biasa tanpa diskon.
 * Diperlakukan seperti turunan dari MemberAbs agar konsisten dengan sistem member.
 */
public class NonMember extends MemberAbs {

    public NonMember(String nama, double diskon) {
        super(nama, diskon);
    }

    @Override
    public String toString() {
        return "Non Member [" + nama + "]";
    }
}
