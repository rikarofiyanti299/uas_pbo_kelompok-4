package com.kampus.view;

import com.kampus.controller.PendaftaranController;
import com.kampus.model.Kegiatan;
import com.kampus.model.Pendaftaran;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PendaftaranPanel extends JPanel {
    private final PendaftaranController ctrl;
    private final JComboBox<Kegiatan> cbKegiatan = new JComboBox<>();
    private final JTextField tNama = new JTextField(), tNim = new JTextField(),
            tJurusan = new JTextField(), tEmail = new JTextField();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Kegiatan", "Nama", "NIM", "Jurusan", "Email"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private int selectedId = -1;
    private boolean loading = false;

    public PendaftaranPanel(PendaftaranController ctrl) {
        this.ctrl = ctrl;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(5, 2, 6, 6));
        form.add(new JLabel("Kegiatan")); form.add(cbKegiatan);
        form.add(new JLabel("Nama Mahasiswa")); form.add(tNama);
        form.add(new JLabel("NIM")); form.add(tNim);
        form.add(new JLabel("Jurusan")); form.add(tJurusan);
        form.add(new JLabel("Email")); form.add(tEmail);

        JButton bTambah = new JButton("Daftar"), bUbah = new JButton("Ubah"),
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
            if (loading || e.getValueIsAdjusting() || r < 0) return;
            selectedId = (int) model.getValueAt(r, 0);
            String namaKeg = (String) model.getValueAt(r, 1);
            for (int i = 0; i < cbKegiatan.getItemCount(); i++)
                if (cbKegiatan.getItemAt(i).getNama().equals(namaKeg)) cbKegiatan.setSelectedIndex(i);
            tNama.setText((String) model.getValueAt(r, 2));
            tNim.setText((String) model.getValueAt(r, 3));
            tJurusan.setText((String) model.getValueAt(r, 4));
            tEmail.setText((String) model.getValueAt(r, 5));
        });

        bTambah.addActionListener(e -> aksi(() -> {
            ctrl.tambah((Kegiatan) cbKegiatan.getSelectedItem(), tNama.getText(), tNim.getText(), tJurusan.getText(), tEmail.getText());
            msg("Pendaftaran berhasil.");
        }));
        bUbah.addActionListener(e -> aksi(() -> {
            ctrl.ubah(selectedId, (Kegiatan) cbKegiatan.getSelectedItem(), tNama.getText(), tNim.getText(), tJurusan.getText(), tEmail.getText());
            msg("Data pendaftaran berhasil diubah.");
        }));
        bHapus.addActionListener(e -> {
            if (selectedId < 0) { err("Pilih data pada tabel terlebih dahulu."); return; }
            if (JOptionPane.showConfirmDialog(this, "Hapus data pendaftaran ini?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                aksi(() -> { ctrl.hapus(selectedId); msg("Data pendaftaran berhasil dihapus."); });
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
        tNama.setText(""); tNim.setText(""); tJurusan.setText(""); tEmail.setText("");
        table.clearSelection();
    }

    public void refresh() {
        loading = true;
        Kegiatan sel = (Kegiatan) cbKegiatan.getSelectedItem();
        cbKegiatan.removeAllItems();
        for (Kegiatan k : ctrl.getKegiatan()) {
            cbKegiatan.addItem(k);
            if (sel != null && sel.getId() == k.getId()) cbKegiatan.setSelectedItem(k);
        }
        model.setRowCount(0);
        for (Pendaftaran p : ctrl.getAll())
            model.addRow(new Object[]{p.getId(), ctrl.namaKegiatan(p.getKegiatanId()), p.getNama(), p.getNim(), p.getJurusan(), p.getEmail()});
        loading = false;
    }
}
