import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/akademik";
        String username = "root";
        String password = "";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();

//latihan 1
            String updateMhs = "UPDATE mahasiswa SET NIM = '255150701111031', nama = 'Muhammad Fathur Rizqi', angkatan = 2026 WHERE nama = 'Fathur'";
            stmt.executeUpdate(updateMhs);

            System.out.println("=== DATA MAHASISWA SETELAH UPDATE ===");
            ResultSet rsMhs = stmt.executeQuery("SELECT * FROM mahasiswa");
            while (rsMhs.next()) {
                System.out.println(
                        rsMhs.getString("NIM") + " | " + rsMhs.getString("nama") + " | " + rsMhs.getInt("angkatan"));
            }


 //latihan 2
            System.out.println("\n=== DATA PROGRAM STUDI ===");
            ResultSet rsProdi = stmt.executeQuery("SELECT * FROM program_studi");
            while (rsProdi.next()) {
                System.out.println(rsProdi.getInt("ID_Program_Studi") + " | " + rsProdi.getString("Program_Studi"));
            }

            conn.close();
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
    }
}