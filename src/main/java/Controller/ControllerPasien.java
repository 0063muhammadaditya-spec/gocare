package Controller;

import Koneksi.koneksi;
import Model.ModelPasien;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPasien {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPasien pasien) {

        try {

            String sql = "INSERT INTO pasien VALUES('"
                    + pasien.getId_pasien() + "','"
                    + pasien.getNik() + "','"
                    + pasien.getNama_pasien() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil ditambahkan"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void edit(ModelPasien pasien) {

        try {

            String sql = "UPDATE pasien SET "
                    + "nik='" + pasien.getNik() + "', "
                    + "nama_pasien='" + pasien.getNama_pasien() + "' "
                    + "WHERE id_pasien='" + pasien.getId_pasien() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(
                    null,
                    "Data berhasil diubah"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void hapus(String id_pasien) {

        try {

            String sql = "DELETE FROM pasien "
                    + "WHERE id_pasien='" + id_pasien + "'";

            cn.createStatement().executeUpdate(sql);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {

            String sql = "SELECT * FROM pasien";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {

                Object[] data = {
                    rs.getString("id_pasien"),
                    rs.getString("nik"),
                    rs.getString("nama_pasien")
                };

                model.addRow(data);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );
        }
    }
}