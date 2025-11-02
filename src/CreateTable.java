
import java.sql.Connection;
import java.sql.Statement;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Pongo
 */
public class CreateTable {
    public static void buatTabelKontak() {

        String sql = "CREATE TABLE IF NOT EXISTS kontak ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nama TEXT NOT NULL,"
                + "telepon TEXT NOT NULL,"
                + "kategori TEXT NOT NULL"
                + ");";

        try (Connection conn = Koneksi.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabel kontak siap digunakan.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
