package com.kampus.view;

import com.kampus.controller.KegiatanController;
import com.kampus.model.Kegiatan;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class KegiatanPanel extends JPanel {
    private final KegiatanController ctrl;
    private final JTextField tNama = new JTextField(), tTanggal = new JTextField(), tLokasi = new JTextField();
    private final JSpinner sJumlah = new JSpinner(new SpinnerNumberModel(50, 1, 100000, 1));
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Kegiatan", "Tanggal", "Lokasi", "Kuota", "Terdaftar"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private int selectedId = -1;

    public KegiatanPanel(KegiatanController ctrl) {
        this.ctrl = ctrl;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
        form.add(new JLabel("Nama Kegiatan")); form.add(tNama);
        form.add(new JLabel("Tanggal (yyyy-MM-dd)")); form.add(tTanggal);
        form.add(new JLabel("Lokasi")); form.add(tLokasi);
        form.add(new JLabel("Jumlah")); form.add(sJumlah);

        JButton bTambah = new JButton("Tambah"), bUbah = new JButton("Ubah"),
                bHapus = new JButton("Hapus"), bBersih = new JButton("Bersihkan");
        JPanel btn = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btn.add(bTambah); btn.add(bUbah); btn.add(bHapus); btn.add(bBersih);

        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.add(form, BorderLayout.CENTER);
        top.add(btn, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (e.getValueIsAdjusting() || r < 0) return;
            selectedId = (int) model.getValueAt(r, 0);
            tNama.setText((String) model.getValueAt(r, 1));
            tTanggal.setText((String) model.getValueAt(r, 2));
            tLokasi.setText((String) model.getValueAt(r, 3));
            sJumlah.setValue(model.getValueAt(r, 4));
        });

        bTambah.addActionListener(e -> aksi(() -> {
            ctrl.tambah(tNama.getText(), tTanggal.getText(), tLokasi.getText(), (int) sJumlah.getValue());
            msg("Kegiatan berhasil ditambahkan.");
        }));
        bUbah.addActionListener(e -> aksi(() -> {
            ctrl.ubah(selectedId, tNama.getText(), tTanggal.getText(), tLokasi.getText(), (int) sJumlah.getValue());
            msg("Kegiatan berhasil diubah.");
        }));
        bHapus.addActionListener(e -> {
            if (selectedId < 0) { err("Pilih data pada tabel terlebih dahulu."); return; }
            if (JOptionPane.showConfirmDialog(this, "Hapus kegiatan beserta seluruh pendaftarnya?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                aksi(() -> { ctrl.hapus(selectedId); msg("Kegiatan berhasil dihapus."); });
        });
        bBersih.addActionListener(e -> bersihkan());
        refresh();
    }

    private void aksi(Runnable r) {
        try { r.run(); bersihkan(); refresh(); }
        catch (IllegalArgumentException ex) { err(ex.getMessage()); }
        catch (RuntimeException ex) { err("Terjadi kesalahan: " + ex.getMessage()); }
    }

    private void msg(String s) { JOptionPane.showMessageDialog(this, s); }
    private void err(String s) { JOptionPane.showMessageDialog(this, s, "Peringatan", JOptionPane.WARNING_MESSAGE); }

    private void bersihkan() {
        selectedId = -1;
        tNama.setText(""); tTanggal.setText(""); tLokasi.setText(""); sJumlah.setValue(50);
        table.clearSelection();
    }

    public void refresh() {
        model.setRowCount(0);
        for (Kegiatan k : ctrl.getAll())
            model.addRow(new Object[]{k.getId(), k.getNama(), k.getTanggal(), k.getLokasi(), k.getKuota(), ctrl.jumlahPeserta(k.getId())});
    }
}
