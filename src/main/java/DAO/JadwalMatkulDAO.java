package DAO;

import config.Database;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.JadwalMatkul;

public class JadwalMatkulDAO {

    public List<JadwalMatkul> getAll() {
        List<JadwalMatkul> list = new ArrayList<>();

        try {
            String sql = "SELECT jm.id_jadwal, mk.nama_matkul, u.nama AS nama_dosen, "
                    + "jm.hari, jm.jam_mulai, jm.jam_selesai, jm.ruang, "
                    + "jm.tahun_ajaran, jm.semester "
                    + "FROM jadwal_matkul jm "
                    + "JOIN mata_kuliah mk ON jm.id_matkul = mk.id_matkul "
                    + "JOIN dosen d ON jm.id_dosen = d.id_user "
                    + "JOIN users u ON d.id_user = u.id_user";

            Connection conn = Database.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                JadwalMatkul jm = new JadwalMatkul();

                jm.setIdJadwal(rs.getInt("id_jadwal"));
                jm.setNamaMatkul(rs.getString("nama_matkul"));
                jm.setNamaDosen(rs.getString("nama_dosen"));
                jm.setHari(rs.getString("hari"));
                jm.setJamMulai(rs.getString("jam_mulai"));
                jm.setJamSelesai(rs.getString("jam_selesai"));
                jm.setRuang(rs.getString("ruang"));
                jm.setTahunAjaran(rs.getString("tahun_ajaran"));
                jm.setSemester(rs.getInt("semester"));

                list.add(jm);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public JadwalMatkul getById(int id) {
        JadwalMatkul jm = new JadwalMatkul();

        try {
            String sql = "SELECT * FROM jadwal_matkul WHERE id_jadwal = " + id;

            Connection conn = Database.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                jm.setIdJadwal(rs.getInt("id_jadwal"));
                jm.setIdMatkul(rs.getInt("id_matkul"));
                jm.setIdDosen(rs.getInt("id_dosen"));
                jm.setHari(rs.getString("hari"));
                jm.setJamMulai(rs.getString("jam_mulai"));
                jm.setJamSelesai(rs.getString("jam_selesai"));
                jm.setRuang(rs.getString("ruang"));
                jm.setTahunAjaran(rs.getString("tahun_ajaran"));
                jm.setSemester(rs.getInt("semester"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return jm;
    }

    public void insert(JadwalMatkul jm) {
        try {
            String sql = "INSERT INTO jadwal_matkul "
                    + "(id_matkul, id_dosen, hari, jam_mulai, jam_selesai, ruang, tahun_ajaran, semester) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            Connection conn = Database.getConnection();
            java.sql.PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, jm.getIdMatkul());
            ps.setInt(2, jm.getIdDosen());
            ps.setString(3, jm.getHari());
            ps.setString(4, jm.getJamMulai());
            ps.setString(5, jm.getJamSelesai());
            ps.setString(6, jm.getRuang());
            ps.setString(7, jm.getTahunAjaran());
            ps.setInt(8, jm.getSemester());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(JadwalMatkul jm) {
        try {
            String sql = "UPDATE jadwal_matkul SET "
                    + "id_matkul=?, id_dosen=?, hari=?, jam_mulai=?, jam_selesai=?, "
                    + "ruang=?, tahun_ajaran=?, semester=? "
                    + "WHERE id_jadwal=?";

            Connection conn = Database.getConnection();
            java.sql.PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, jm.getIdMatkul());
            ps.setInt(2, jm.getIdDosen());
            ps.setString(3, jm.getHari());
            ps.setString(4, jm.getJamMulai());
            ps.setString(5, jm.getJamSelesai());
            ps.setString(6, jm.getRuang());
            ps.setString(7, jm.getTahunAjaran());
            ps.setInt(8, jm.getSemester());
            ps.setInt(9, jm.getIdJadwal());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
      try {
        String sql = "DELETE FROM jadwal_matkul WHERE id_jadwal=?";

        Connection conn = Database.getConnection();
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }}
}
