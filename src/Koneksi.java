
import java.sql.Connection;
import java.sql.DriverManager;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Pongo
 */
public class Koneksi {
      public static Connection getConnection() {
        try {
            String url = "jdbc:sqlite:kontak.db"; // ← simpan di root project
            return DriverManager.getConnection(url);
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
