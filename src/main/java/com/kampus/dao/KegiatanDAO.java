package com.kampus.dao;

import com.kampus.model.Kegiatan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KegiatanDAO {

    private Kegiatan map(ResultSet rs) throws SQLException {
        return new Kegiatan(rs.getInt("id"), rs.getString("nama"), rs.getString("tanggal"),
                rs.getString("lokasi"), rs.getInt("kuota"));
    }

    public List<Kegiatan> findAll() {
        List<Kegiatan> list = new ArrayList<>();
        try (Statement st = DBConnection.get().createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM kegiatan ORDER BY id")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { throw new RuntimeException("Gagal membaca kegiatan: " + e.getMessage(), e); }
        return list;
    }

    public Kegiatan findById(int id) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement("SELECT * FROM kegiatan WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? map(rs) : null; }
        } catch (SQLException e) { throw new RuntimeException("Gagal membaca kegiatan: " + e.getMessage(), e); }
    }

    public void insert(Kegiatan k) {
        String sql = "INSERT INTO kegiatan (nama, tanggal, lokasi, kuota) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.get().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getTanggal());
            ps.setString(3, k.getLokasi());
            ps.setInt(4, k.getKuota());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { if (keys.next()) k.setId(keys.getInt(1)); }
        } catch (SQLException e) { throw new RuntimeException("Gagal menyimpan kegiatan: " + e.getMessage(), e); }
    }

    public void update(Kegiatan k) {
        String sql = "UPDATE kegiatan SET nama = ?, tanggal = ?, lokasi = ?, kuota = ? WHERE id = ?";
        try (PreparedStatement ps = DBConnection.get().prepareStatement(sql)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getTanggal());
            ps.setString(3, k.getLokasi());
            ps.setInt(4, k.getKuota());
            ps.setInt(5, k.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException("Gagal mengubah kegiatan: " + e.getMessage(), e); }
    }

    public void delete(int id) {
        try (PreparedStatement ps = DBConnection.get().prepareStatement("DELETE FROM kegiatan WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException("Gagal menghapus kegiatan: " + e.getMessage(), e); }
    }
}
