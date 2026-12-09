package com.kampus.controller;

import com.kampus.dao.KegiatanDAO;
import com.kampus.dao.PendaftaranDAO;
import com.kampus.model.Kegiatan;
import com.kampus.model.Pendaftaran;
import java.util.List;

public class PendaftaranController {
    private final KegiatanDAO kDao;
    private final PendaftaranDAO dao;

    public PendaftaranController(KegiatanDAO kDao, PendaftaranDAO dao) { this.kDao = kDao; this.dao = dao; }

    public List<Pendaftaran> getAll() { return dao.findAll(); }
    public List<Kegiatan> getKegiatan() { return kDao.findAll(); }

    public String namaKegiatan(int id) {
        Kegiatan k = kDao.findById(id);
        return k == null ? "-" : k.getNama();
    }

    private Pendaftaran validasi(int id, Kegiatan k, String nama, String nim, String jurusan, String email) {
        if (k == null) throw new IllegalArgumentException("Pilih kegiatan terlebih dahulu (buat dulu di tab Kegiatan).");
        if (nama.isBlank() || nim.isBlank() || jurusan.isBlank() || email.isBlank())
            throw new IllegalArgumentException("Semua field wajib diisi.");
        if (!email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
            throw new IllegalArgumentException("Format email tidak valid.");
        if (dao.exists(k.getId(), nim.trim(), id))
            throw new IllegalArgumentException("NIM tersebut sudah terdaftar pada kegiatan ini.");
        return new Pendaftaran(id, k.getId(), nama.trim(), nim.trim(), jurusan.trim(), email.trim());
    }

    public void tambah(Kegiatan k, String nama, String nim, String jurusan, String email) {
        Pendaftaran p = validasi(0, k, nama, nim, jurusan, email);
        if (dao.countByKegiatan(k.getId()) >= k.getKuota())
            throw new IllegalArgumentException("Kuota kegiatan sudah penuh.");
        dao.insert(p);
    }

    public void ubah(int id, Kegiatan k, String nama, String nim, String jurusan, String email) {
        if (id < 0) throw new IllegalArgumentException("Pilih data pada tabel terlebih dahulu.");
        dao.update(validasi(id, k, nama, nim, jurusan, email));
    }

    public void hapus(int id) {
        if (id < 0) throw new IllegalArgumentException("Pilih data pada tabel terlebih dahulu.");
        dao.delete(id);
    }
}
