/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10; // Menentukan package Modul10

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Lingkaran { // Awal dari kelas Lingkaran
    public static void main (String [] args) { // TODO code application logic here
        int r; // Deklarasi variabel r bertipe interger
        double keliling, luas; // Deklarasi variabel keliling dan luas bertipe double
        
        r = 21; // Mengisi nilai r
        
        keliling = 2 * 3.14 * r; // Menghitung Keliling lingkaran
        luas = 3.14 * r * r; // Menghitung Luas lingkaran
        
        System.out.println("Keliling lingkaran = " + keliling); // Menampilkan hasil Keliling lingkaran
        System.out.println("Luas lingkaran = " + luas); // Menampilkan hasil luas lingkaran
    }
}
