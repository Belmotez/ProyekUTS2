/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11;

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
import java.util.Scanner;

public class ContohKasus1 {
    public static void main (String[] args) {
       Scanner rentalMobil = new Scanner (System.in);
       System.out.print("Masukkan jumlah jam sewa: ");
       int jamSewa = rentalMobil.nextInt();
       System.out.print("Masukkan tarif perjam: ");
       int tarifJam = rentalMobil.nextInt();
       int totalBiaya = jamSewa*tarifJam;
       System.out.println();
       System.out.println("_______________________________");
       System.out.println("Total biaya sewa: "+totalBiaya);
    }
}
