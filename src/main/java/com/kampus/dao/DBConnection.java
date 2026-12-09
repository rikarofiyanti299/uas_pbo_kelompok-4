package com.kampus.dao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Koneksi ke MySQL/MariaDB bawaan XAMPP.
 * Ubah konstanta di bawah jika setting XAMPP Anda berbeda.
 */
public class DBConnection {
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB   = "kampus_event";
    private static final String USER = "root";
    private static final String PASS = "";      // default XAMPP: kosong

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";

    private static Connection conn;

    public static synchronized Connection get() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASS);
            }
            return conn;
        } catch (Exception e) {
            throw new RuntimeException("Gagal terhubung ke database.\n"
                    + "Pastikan MySQL di XAMPP sudah Start dan file database/kampus_event.sql sudah di-import.\n\n"
                    + e.getMessage(), e);
        }
    }
}
