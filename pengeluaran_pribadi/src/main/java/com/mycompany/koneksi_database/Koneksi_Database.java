/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.koneksi_database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi_Database {

   public static String URL = "jdbc:mysql://localhost:3306/pengeluaranpribadi";
    public static String USER = "root";
    public static String PASSWORD = "";
    
    public static Connection getKoneksi(){
        Connection koneksi = null;
        try {
            koneksi = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Berhasil terkoneksi ke database.");
            return koneksi;
        } catch (SQLException e) {
            System.err.println("Gagal terhubung ke database.");
            return null;
        }
    }
}
