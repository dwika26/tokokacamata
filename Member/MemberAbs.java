package com.Member.All;

import com.Member.IMember;

/**
 * Kelas abstrak dasar untuk semua tipe member.
 * Menyimpan atribut umum seperti nama dan diskon.
 * Konsep OOP: abstraksi & pewarisan.
 */
public abstract class MemberAbs implements IMember {
    protected String nama;
    protected double diskon; // nilai diskon dalam bentuk desimal, misal 0.25 = 25%

    public MemberAbs(String nama, double diskon) {
        this.nama = nama;
        this.diskon = diskon;
    }

    @Override
    public double getDiskon() {
        return diskon;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public String toString() {
        return nama + " (Diskon: " + (diskon * 100) + "%)";
    }
}
