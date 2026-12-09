-- ============================================================
--  Database : kampus_event
--  Sistem Pendaftaran Kegiatan Kampus
--  Cara pakai: XAMPP > Start MySQL > phpMyAdmin > tab Import
--              > pilih file ini > klik Import
-- ============================================================

CREATE DATABASE IF NOT EXISTS kampus_event
  CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE kampus_event;

-- Hapus tabel lama (urutan: anak dulu, baru induk)
DROP TABLE IF EXISTS pendaftaran;
DROP TABLE IF EXISTS kegiatan;

-- ------------------------------------------------------------
--  Tabel 1 : kegiatan
-- ------------------------------------------------------------
CREATE TABLE kegiatan (
  id      INT          NOT NULL AUTO_INCREMENT,
  nama    VARCHAR(150) NOT NULL,
  tanggal DATE         NOT NULL,
  lokasi  VARCHAR(150) NOT NULL,
  kuota   INT          NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
--  Tabel 2 : pendaftaran (relasi ke kegiatan)
-- ------------------------------------------------------------
CREATE TABLE pendaftaran (
  id          INT          NOT NULL AUTO_INCREMENT,
  kegiatan_id INT          NOT NULL,
  nama        VARCHAR(100) NOT NULL,
  nim         VARCHAR(30)  NOT NULL,
  jurusan     VARCHAR(100) NOT NULL,
  email       VARCHAR(100) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uq_kegiatan_nim (kegiatan_id, nim),
  CONSTRAINT fk_pendaftaran_kegiatan FOREIGN KEY (kegiatan_id)
    REFERENCES kegiatan (id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------------------------------------
--  Data contoh (boleh dihapus)
-- ------------------------------------------------------------
INSERT INTO kegiatan (nama, tanggal, lokasi, kuota) VALUES
  ('Seminar Nasional AI',       '2026-12-20', 'Aula Utama',       100),
  ('Workshop Pemrograman Java', '2026-12-27', 'Lab Komputer 2',    30),
  ('Lomba Futsal Antar Jurusan','2027-01-10', 'Lapangan Kampus',   50);

INSERT INTO pendaftaran (kegiatan_id, nama, nim, jurusan, email) VALUES
  (1, 'Budi Santoso', '2201001', 'Teknik Informatika', 'budi@mail.com'),
  (1, 'Siti Aminah',  '2201002', 'Sistem Informasi',   'siti@mail.com'),
  (2, 'Andi Wijaya',  '2201003', 'Teknik Informatika', 'andi@mail.com');
