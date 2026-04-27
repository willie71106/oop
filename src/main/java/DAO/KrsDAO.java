/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Krs;

public class KrsDAO {

    // INSERT KRS
    public int insert(Krs krs) {
        int idKrs = 0;

        try {
            String sql = "INSERT INTO krs (id_user, tanggal_krs, tahun_ajaran, semester, status) "
                    + "VALUES (?, ?, ?, ?, ?)";

            Connection conn = Database.getConnection();

            PreparedStatement ps = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, krs.getIdUser());
            ps.setString(2, krs.getTanggalKrs());
            ps.setString(3, krs.getTahunAjaran());
            ps.setInt(4, krs.getSemester());
            ps.setString(5, krs.getStatus());

            ps.executeUpdate();

            // ambil id_krs yang baru dibuat
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idKrs = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return idKrs;
    }

    public boolean sudahAda(int idUser, String string, int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public java.util.List<Object[]> getKrsByUser(int idUser) {
    java.util.List<Object[]> list = new java.util.ArrayList<>();

    try {
        String sql = "SELECT jm.id_jadwal, mk.nama_matkul, u.nama AS nama_dosen, "
                + "jm.hari, jm.jam_mulai, jm.jam_selesai, jm.ruang, k.status "
                + "FROM krs k "
                + "JOIN detail_krs dk ON k.id_krs = dk.id_krs "
                + "JOIN jadwal_matkul jm ON dk.id_jadwal = jm.id_jadwal "
                + "JOIN mata_kuliah mk ON jm.id_matkul = mk.id_matkul "
                + "JOIN dosen d ON jm.id_dosen = d.id_user "
                + "JOIN users u ON d.id_user = u.id_user "
                + "WHERE k.id_user = ?";

        java.sql.Connection conn = config.Database.getConnection();
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idUser);

        java.sql.ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("id_jadwal"),
                rs.getString("nama_matkul"),
                rs.getString("nama_dosen"),
                rs.getString("hari"),
                rs.getString("jam_mulai"),
                rs.getString("jam_selesai"),
                rs.getString("ruang"),
                rs.getString("status")
            });
        }

        System.out.println("Jumlah data KRS tampil: " + list.size());

    } catch (Exception e) {
        e.printStackTrace();
    }

    System.out.println("Jumlah data: " + list.size());
    return list;
}
}


