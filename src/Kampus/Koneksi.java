/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kampus;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Axioo
 */
public class Koneksi {
    private static Connection mysqlconfig;

    public static Connection configDB() {
        try {
            if (mysqlconfig == null || mysqlconfig.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/db_mahasiswa?useSSL=false&serverTimezone=Asia/Jakarta";
                String user = "root";
                String pass = "";

                Class.forName("com.mysql.cj.jdbc.Driver");
                mysqlconfig = DriverManager.getConnection(url, user, pass);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver MySQL Connector/J tidak ditemukan di Libraries!\n" + e.getMessage(),
                    "Error Driver", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Koneksi ke db_mahasiswa gagal! Pastikan MySQL di XAMPP sudah Start.\n" + e.getMessage(),
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return mysqlconfig;
    }

    public static boolean isConnected() {
        try {
            Connection conn = configDB();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
    
}
