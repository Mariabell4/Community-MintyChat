package com.example.mintychat;

public class ServerItem {
    private final String namaKomunitas;
    private final String jumlahMember;
    private final String ikon;
    private final int badgeCount;
    private final boolean tombolTambah;

    public ServerItem(String namaKomunitas, String jumlahMember, String ikon, int badgeCount, boolean tombolTambah) {
        this.namaKomunitas = namaKomunitas;
        this.jumlahMember = jumlahMember;
        this.ikon = ikon;
        this.badgeCount = badgeCount;
        this.tombolTambah = tombolTambah;
    }

    public String getNamaKomunitas() {
        return namaKomunitas;
    }

    public String getJumlahMember() {
        return jumlahMember;
    }

    public String getIkon() {
        return ikon;
    }

    public int getBadgeCount() {
        return badgeCount;
    }

    public boolean isTombolTambah() {
        return tombolTambah;
    }
}
