package com.kampus.model;

public class Kegiatan {
    private int id;
    private String nama, tanggal, lokasi;
    private int jumlah;

    public Kegiatan(int id, String nama, String tanggal, String lokasi, int kuota) {
        this.id = id; this.nama = nama; this.tanggal = tanggal; this.lokasi = lokasi; this.jumlah = jumlah;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public String getTanggal() { return tanggal; }
    public String getLokasi() { return lokasi; }
    public int getKuota() { return jumlah; }
    @Override public String toString() { return nama; }
}
