/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12;
import java.util.Scanner;
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double hargaAwal;
        double diskon;
        double hargaAkhir;
        
        System.out.println("Masukkan total belanja: ");
        hargaAwal = input.nextDouble();
        if (hargaAwal >= 100000 && hargaAwal <= 200000) {
            diskon = hargaAwal * 0.10;
        } else if (hargaAwal > 200000 && hargaAwal <= 300000) {
            diskon = hargaAwal * 0.20;
        } else {
            diskon = 0;
        }
        hargaAkhir = hargaAwal - diskon;
        System.out.println("Diskon : Rp" + diskon);
        System.out.println("Uang yang harus dibayar : Rp" + hargaAkhir);
    }
}
