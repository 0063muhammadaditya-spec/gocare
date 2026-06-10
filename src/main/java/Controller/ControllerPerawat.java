package Controller;

import Koneksi.koneksi;
import Model.ModelPerawat;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPerawat {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPerawat perawat) {

        try {

            String sql = "INSERT INTO perawat VALUES('"
                    + perawat.getId_perawat() + "','"
                    + perawat.getNama_perawat() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil ditambahkan");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void edit(ModelPerawat perawat) {

        try {

            String sql = "UPDATE perawat SET "
                    + "nama_perawat='" + perawat.getNama_perawat() + "' "
                    + "WHERE id_perawat='" + perawat.getId_perawat() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data berhasil diubah");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void hapus(String id_perawat) {

        try {

            String sql = "DELETE FROM perawat "
                    + "WHERE id_perawat='" + id_perawat + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM perawat";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_perawat"),
                    rs.getString("nama_perawat")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());
        }
    }
}