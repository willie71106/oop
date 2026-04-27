package DAO;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.DetailKrs;

public class DetailKrsDAO {

    public void insert(DetailKrs dk) {
           try {
        String sql = "INSERT INTO detail_krs (id_krs, id_jadwal) VALUES (?, ?)";

        Connection conn = Database.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, dk.getIdKrs());
        ps.setInt(2, dk.getIdJadwal());

        int hasil = ps.executeUpdate();
        System.out.println("Detail KRS inserted: " + hasil);

    } catch (Exception e) {
        e.printStackTrace();
    }}}
