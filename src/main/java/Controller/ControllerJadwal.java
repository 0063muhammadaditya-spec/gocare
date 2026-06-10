package Controller;

import Koneksi.koneksi;
import Model.ModelJadwal;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerJadwal {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelJadwal jadwal) {

        try {

            String sql = "INSERT INTO jadwal VALUES('"
                    + jadwal.getId_jadwal() + "','"
                    + jadwal.getId_perawat() + "','"
                    + jadwal.getJam() + "','"
                    + jadwal.getStatus() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil ditambahkan");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void edit(ModelJadwal jadwal) {

        try {

            String sql = "UPDATE jadwal SET "
                    + "id_perawat='" + jadwal.getId_perawat() + "', "
                    + "jam='" + jadwal.getJam() + "', "
                    + "status='" + jadwal.getStatus() + "' "
                    + "WHERE id_jadwal='" + jadwal.getId_jadwal() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil diubah");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void hapus(String id_jadwal) {

        try {

            String sql = "DELETE FROM jadwal "
                    + "WHERE id_jadwal='" + id_jadwal + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM jadwal";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_jadwal"),
                    rs.getString("id_perawat"),
                    rs.getString("jam"),
                    rs.getString("status")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }
}