/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10; // Menentukan package Modul10

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class VolumeKotak { // Awal dari kelas VolumeKotak
    public static void main(String[] args){ // TODO code application logic here
        int panjang, lebar, tinggi; // Deklarasi variabel panjang, lebar, dan tinggi bertipe interger
        int volume; // Deklarasi variabel volume bertipe interger
        
        panjang = 10; // Mengisi nilai panjang
        lebar = 15; // Mengisi nilai lebar
        tinggi = 5; // Mengisi nilai tinggi
        
        volume = panjang * lebar * tinggi; // Menghitung volume kotak
        
        System.out.println("volume kotak = " + volume); // Menampilkan hasil volume kotak
    }
}
