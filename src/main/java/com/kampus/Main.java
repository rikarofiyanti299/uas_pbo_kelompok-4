package com.kampus;

import com.kampus.controller.KegiatanController;
import com.kampus.controller.PendaftaranController;
import com.kampus.dao.DBConnection;
import com.kampus.dao.KegiatanDAO;
import com.kampus.dao.PendaftaranDAO;
import com.kampus.view.MainFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) { }
                try {
                    DBConnection.get();   // cek koneksi database lebih dulu
                } catch (RuntimeException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "Koneksi Database", JOptionPane.ERROR_MESSAGE);
                    System.exit(1);
                }
                KegiatanDAO kDao = new KegiatanDAO();
                PendaftaranDAO pDao = new PendaftaranDAO();
                KegiatanController kc = new KegiatanController(kDao, pDao);
                PendaftaranController pc = new PendaftaranController(kDao, pDao);
                new MainFrame(kc, pc).setVisible(true);
            }
        });
    }
}
