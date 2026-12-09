package com.kampus.model;

public class Pendaftaran {
    private int id, kegiatanId;
    private String nama, nim, jurusan, email;

    public Pendaftaran(int id, int kegiatanId, String nama, String nim, String jurusan, String email) {
        this.id = id; this.kegiatanId = kegiatanId; this.nama = nama;
        this.nim = nim; this.jurusan = jurusan; this.email = email;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getKegiatanId() { return kegiatanId; }
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    public String getEmail() { return email; }
}
