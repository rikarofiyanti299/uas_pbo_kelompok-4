package com.kampus.view;

import com.kampus.controller.KegiatanController;
import com.kampus.controller.PendaftaranController;
import javax.swing.*;

public class MainFrame extends JFrame {
    public MainFrame(KegiatanController kc, PendaftaranController pc) {
        super("Sistem Pendaftaran Kegiatan Kampus");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        KegiatanPanel kp = new KegiatanPanel(kc);
        PendaftaranPanel pp = new PendaftaranPanel(pc);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Kegiatan", kp);
        tabs.addTab("Pendaftaran Peserta", pp);
        tabs.addChangeListener(e -> { kp.refresh(); pp.refresh(); });
        add(tabs);
    }
}
