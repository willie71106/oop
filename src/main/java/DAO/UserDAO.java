/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;

/**
 *
 * @author HP
 */
public class UserDAO {

    public User login(String email, String password) {
        User user = null;

        try {
            String sql = "SELECT u.id_user, u.nama, u.email, u.password, r.nama_role "
                    + "FROM users u "
                    + "JOIN user_role ur ON u.id_user = ur.id_user "
                    + "JOIN role r ON ur.id_role = r.id_role "
                    + "WHERE u.email = ? AND u.password = ?";

            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setIdUser(rs.getInt("id_user"));
                user.setNama(rs.getString("nama"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("nama_role"));               
                user.setSemester(rs.getInt("semester"));
                user.setAngkatan(rs.getInt("angkatan"));
                user.setProdi(rs.getString("prodi"));
                user.setTahunAjaran(rs.getString("tahun_ajaran"));
                user.setRole(rs.getString("nama_role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}
