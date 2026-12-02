/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12; // Menentukan package modul12
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class HargaKaos { // Mendefinisikan class HargaKaos
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        String ukuran; // Menyimpan ukuran kaos
        int jumlah; // Menyimpan jumlah kaos
        int harga = 0; // Menyimpan harga kaos
        int total; // Menyimpan total harga
        System.out.println("Masukkan ukuran kaos (S/M/L/XL/XXL) : "); // Meminta ukuran kaos
        ukuran = input.nextLine().toUpperCase(); // Membaca ukuran kaos
        System.out.println("Masukkan jumlah kaos : "); // Meminta jumlah kaos
        jumlah = input.nextInt(); // Membaca jumlah kaos
        switch (ukuran) { // Menentukan harga berdasarkan ukuran
            case "S" : // Jika ukuran S
                harga = 30000; // Menetapkan harga S
                break; // Menghentikan switch
            case "M" : // Jika ukuran M
                harga = 38000; // Menetapkan harga M
                break; // Menghentikan switch
            case "L" : // Jika ukuran L
                harga = 45000; // Menetapkan harga L
                break; // Menghentikan switch
            case "XL" : // Jika ukuran XL
                harga = 50000; // Menetapkan harga XL
                break; // Menghentikan switch
            case "XXL" : // Jika ukuran XXL
                harga = 60000; // Menetapkan harga XXL
                break; // Menghentikan switch
            default : // Jika ukuran tidak valid
                System.out.println("Ukuran tidak valid"); // Menampilkan ukuran tidak valid
                return; // Mengakhiri program
        } // Mengakhiri switch (ukuran)
        total = harga * jumlah; // Menghitung total harga
        System.out.println("Harga per buah = Rp " + harga); // Menampilkan harga per buah
        System.out.println("Jumlah kaos = " + jumlah); // Menampilkan jumlah kaos
        System.out.println("Total yang harus dibayar = Rp " + total); // Menampilkan total yang harus dibayar
    } // Mengakhiri method main
} // Mengakhiri class HargaKaos
