/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package halisaharezervasyonsistemi.veritabani;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author kiraz
 */
public class VeritabaniBaglantisi {
       public static Connection baglan() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/halisaha_db?useSSL=false&serverTimezone=UTC";
        String kullanici = "root";
        String sifre = "";

        return DriverManager.getConnection(url, kullanici, sifre);
    }
}
    

