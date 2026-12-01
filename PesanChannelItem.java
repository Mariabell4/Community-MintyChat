package com.example.mintychat;

public class PesanChannelItem {
    private final String namaPengirim;
    private final String isiPesan;
    private final boolean online;

    public PesanChannelItem(String namaPengirim, String isiPesan, boolean online) {
        this.namaPengirim = namaPengirim;
        this.isiPesan = isiPesan;
        this.online = online;
    }

    public String getNamaPengirim() {
        return namaPengirim;
    }

    public String getIsiPesan() {
        return isiPesan;
    }

    public boolean isOnline() {
        return online;
    }
}
