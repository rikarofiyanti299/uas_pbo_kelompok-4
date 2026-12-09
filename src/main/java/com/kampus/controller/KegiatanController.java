package com.kampus.controller;

import com.kampus.dao.KegiatanDAO;
import com.kampus.dao.PendaftaranDAO;
import com.kampus.model.Kegiatan;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class KegiatanController {
    private final KegiatanDAO dao;
    private final PendaftaranDAO pDao;

    public KegiatanController(KegiatanDAO dao, PendaftaranDAO pDao) { this.dao = dao; this.pDao = pDao; }

    public List<Kegiatan> getAll() { return dao.findAll(); }
    public int jumlahPeserta(int id) { return pDao.countByKegiatan(id); }

    private Kegiatan validasi(int id, String nama, String tanggal, String lokasi, int kuota) {
        if (nama.isBlank() || tanggal.isBlank() || lokasi.isBlank())
            throw new IllegalArgumentException("Nama, tanggal, dan lokasi wajib diisi.");
        try { LocalDate.parse(tanggal.trim()); }
        catch (DateTimeParseException e) { throw new IllegalArgumentException("Format tanggal harus yyyy-MM-dd (contoh 2026-12-25)."); }
        if (kuota < 1) throw new IllegalArgumentException("Kuota minimal 1.");
        return new Kegiatan(id, nama.trim(), tanggal.trim(), lokasi.trim(), kuota);
    }

    public void tambah(String nama, String tanggal, String lokasi, int kuota) {
        dao.insert(validasi(0, nama, tanggal, lokasi, kuota));
    }

    public void ubah(int id, String nama, String tanggal, String lokasi, int kuota) {
        if (id < 0) throw new IllegalArgumentException("Pilih data pada tabel terlebih dahulu.");
        if (kuota < jumlahPeserta(id))
            throw new IllegalArgumentException("Kuota tidak boleh kurang dari jumlah peserta terdaftar (" + jumlahPeserta(id) + ").");
        dao.update(validasi(id, nama, tanggal, lokasi, kuota));
    }

    public void hapus(int id) {
        if (id < 0) throw new IllegalArgumentException("Pilih data pada tabel terlebih dahulu.");
        pDao.deleteByKegiatan(id);
        dao.delete(id);
    }
}
