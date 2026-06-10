package Controller;

import Koneksi.koneksi;
import Model.ModelPemesanan;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPemesanan {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPemesanan pemesanan) {

        try {

            String sql = "INSERT INTO pemesanan VALUES('"
                    + pemesanan.getId_pemesanan() + "','"
                    + pemesanan.getId_pasien() + "','"
                    + pemesanan.getId_jadwal() + "','"
                    + pemesanan.getTanggal() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil ditambahkan");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void edit(ModelPemesanan pemesanan) {

        try {

            String sql = "UPDATE pemesanan SET "
                    + "id_pasien='" + pemesanan.getId_pasien() + "', "
                    + "id_jadwal='" + pemesanan.getId_jadwal() + "', "
                    + "tanggal='" + pemesanan.getTanggal() + "' "
                    + "WHERE id_pemesanan='" + pemesanan.getId_pemesanan() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil diubah");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void hapus(String id_pemesanan) {

        try {

            String sql = "DELETE FROM pemesanan "
                    + "WHERE id_pemesanan='" + id_pemesanan + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM pemesanan";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_pemesanan"),
                    rs.getString("id_pasien"),
                    rs.getString("id_jadwal"),
                    rs.getString("tanggal")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }
}