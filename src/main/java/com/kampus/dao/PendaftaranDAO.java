package com.kampus.dao;

import com.kampus.model.Pendaftaran;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PendaftaranDAO {

    public List<Pendaftaran> findAll() {
        List<Pendaftaran> list = new ArrayList<>();
        try (Statement st = DBConnection.get().createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM pendaftaran ORDER BY id")) {
            while (rs.next())
                list.add(new Pendaftaran(rs.getInt("id"), rs.getInt("kegiatan_id"), rs.getString("nama"),
                        rs.getString("nim"), rs.getString("jurusan"), rs.getString("email")));
        } catch (SQLException e) { throw new RuntimeException("Gagal membaca pendaftaran: " + e.getMessage(), e); }
        return list;
    }

    public int countByKegiatan(int kegiatanId) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement(
                "SELECT COUNT(*) FROM pendaftaran WHERE kegiatan_id = ?")) {
            ps.setInt(1, kegiatanId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getInt(1) : 0; }
        } catch (SQLException e) { throw new RuntimeException("Gagal menghitung peserta: " + e.getMessage(), e); }
    }

    public boolean exists(int kegiatanId, String nim, int exceptId) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement(
                "SELECT 1 FROM pendaftaran WHERE kegiatan_id = ? AND LOWER(nim) = LOWER(?) AND id <> ?")) {
            ps.setInt(1, kegiatanId);
            ps.setString(2, nim);
            ps.setInt(3, exceptId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        } catch (SQLException e) { throw new RuntimeException("Gagal memeriksa NIM: " + e.getMessage(), e); }
    }

    public void insert(Pendaftaran p) {
        String sql = "INSERT INTO pendaftaran (kegiatan_id, nama, nim, jurusan, email) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.get().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getKegiatanId());
            ps.setString(2, p.getNama());
            ps.setString(3, p.getNim());
            ps.setString(4, p.getJurusan());
            ps.setString(5, p.getEmail());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { if (keys.next()) p.setId(keys.getInt(1)); }
        } catch (SQLException e) { throw new RuntimeException("Gagal menyimpan pendaftaran: " + e.getMessage(), e); }
    }

    public void update(Pendaftaran p) {
        String sql = "UPDATE pendaftaran SET kegiatan_id = ?, nama = ?, nim = ?, jurusan = ?, email = ? WHERE id = ?";
        try (PreparedStatement ps = DBConnection.get().prepareStatement(sql)) {
            ps.setInt(1, p.getKegiatanId());
            ps.setString(2, p.getNama());
            ps.setString(3, p.getNim());
            ps.setString(4, p.getJurusan());
            ps.setString(5, p.getEmail());
            ps.setInt(6, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException("Gagal mengubah pendaftaran: " + e.getMessage(), e); }
    }

    public void delete(int id) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement("DELETE FROM pendaftaran WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException("Gagal menghapus pendaftaran: " + e.getMessage(), e); }
    }

    public void deleteByKegiatan(int kegiatanId) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement("DELETE FROM pendaftaran WHERE kegiatan_id = ?")) {
            ps.setInt(1, kegiatanId);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException("Gagal menghapus pendaftaran: " + e.getMessage(), e); }
    }
}
