/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package halisaharezervasyonsistemi;

/**
 *
 * @author kiraz
 */
public class HaliSahaRezervasyonSistemi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         javax.swing.SwingUtilities.invokeLater(() -> {

        javax.swing.JFrame pencere = new javax.swing.JFrame("Halı Saha Rezervasyon Sistemi");

        HaliSaha form = new HaliSaha();

        pencere.setContentPane(form);
        pencere.setSize(1200, 750);
        pencere.setLocationRelativeTo(null);
        pencere.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        pencere.setVisible(true);

    });
    }
    
}
