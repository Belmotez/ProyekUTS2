/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10; // Menentukan package Modul10

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SisiMiring { // Awal dari kelas SisiMiring
    public static void main(String[] args) { // TODO code application logic here
        int alas, tinggi; // Deklarasi variabel alas dan tinggi bertipe interger
        double sisiMiring; // Deklarasi variabel sisiMiring bertipe double
        
        alas = 8; // Mengisi nilai alas
        tinggi = 10; // Mengisi nilai tinggi
        
        sisiMiring = Math.sqrt(alas * alas + tinggi * tinggi); // Menghitung sisiMiring
        
        System.out.println("Panjang sisi miring = " + sisiMiring); // Menampilkan hasil Panjang sisi miring
    }
}
