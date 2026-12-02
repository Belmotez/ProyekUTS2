/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10; // Menentukan package Modul10

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SegiEmpatNo5 { // Awal dari kelas SegiEmpatNo5
    public static void main (String [] args) { // TODO code application logic here
        int panjang, lebar; // Deklarasi variabel panjang dan lebar bertipe interger
        int luas, keliling; // Deklarasi variabel luas dan keliling bertipe interger
        
        panjang = 15; // Mengisi nilai panjang
        lebar = 10; // Mengisi nilai lebar
        
        luas = panjang * lebar; // Menghitung Luas SegiEmpat
        keliling = 2 * (panjang * lebar); // Menghitung Keliling SegiEmpat
        
        System.out.println("luas segi empat = " + luas); // Menampilkan hasil Luas SegiEmpat
        System.out.println("Keliling segi empat = " + keliling); // Menampilkan hasil Keliling SegiEmpat
    }
}
