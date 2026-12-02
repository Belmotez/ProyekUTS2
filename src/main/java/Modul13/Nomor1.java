/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; // Menentukan package modul13

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Nomor1 { // Mendefinisikan class Nomor1
    public static void main(String[] args) { // Method utama untuk menjalankan program
        int liter = 1; // Jumlah liter awal
        int hargaPerLiter = 6500; // Harga bensin per liter
        int harga; // Menyimpan total harga
        
        System.out.println("Harga per liter Rp " + hargaPerLiter); // Menampilkan harga per liter
        System.out.printf("%-20s %s%n", "Jumlah liter", "harga (Rp)"); // Menampilkan judul kolom
        
        System.out.println("==============================="); // Menampilkan garis pemisah tabel
        
        while (liter <= 20){ // Mengulang sampai 20 liter
            harga = liter * hargaPerLiter; // Menghitung total harga
            System.out.printf("%-20s %d%n", liter, harga); // Menampilkan liter dan harga
            liter = liter + 1; // Menambah liter
        } // Mengakhiri while
        System.out.println("==============================="); // Menampilkan garis penutup tabel
    } // Mengakhiri method main
} // Mengakhiri class Nomor1