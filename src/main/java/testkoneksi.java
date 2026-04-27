
import config.Database;
import java.sql.Connection;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class testkoneksi {
    public static void main(String[] args) {

        Connection conn = Database.getConnection();

        if (conn != null) {
            System.out.println("TEST: Berhasil konek ke database");
        } else {
            System.out.println("TEST: Gagal konek");
        }
    }
}
