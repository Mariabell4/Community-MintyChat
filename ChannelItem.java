package com.example.mintychat;

public class ChannelItem {
    private final String teks;
    private final boolean adalahHeader;
    private final String namaChannel;

    public ChannelItem(String teks, boolean adalahHeader, String namaChannel) {
        this.teks = teks;
        this.adalahHeader = adalahHeader;
        this.namaChannel = namaChannel;
    }

    public String getTeks() {
        return teks;
    }

    public boolean isAdalahHeader() {
        return adalahHeader;
    }

    public String getNamaChannel() {
        return namaChannel;
    }
}
