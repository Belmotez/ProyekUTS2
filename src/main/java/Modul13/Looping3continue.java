/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
import java.util.Scanner;
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Looping3continue {
    public static void main(String[] args) {
        int jumlah = 0, bilangan = 0, maks;
        Scanner dataku = new Scanner (System.in);
        System.out.print("Masukkan maksimum bilangan: ");
        maks = dataku.nextInt();
        while (bilangan <= maks){
            jumlah = jumlah + bilangan;
            bilangan = bilangan + 5;
        }
        System.out.println(" Jumlah dari 5+10+..."+maks+"="+ jumlah);
    }
}
