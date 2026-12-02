/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15; // Menentukan package modul15
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class TahananResistor { // Mendefinisikan class TahananResistor
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int n; // Menyimpan jumlah resistor
        double r, total = 0; // Menyimpan nilai resistor dan total hambatan
        double jumlahKebalikan = 0; // Menyimpan jumlah kebalikan resistor
        String susunan; // Menyimpan jenis susunan resistor
        System.out.print("Masukkan jumlah resistor : "); // Meminta jumlah resistor
        n = input.nextInt(); // Membaca jumlah resistor
        System.out.print("Susunan resistor (seri/paralel) : "); // Meminta jenis susunan
        susunan = input.next(); // Membaca jenis susunan
        for (int i = 1; i <= n; i++) { // Mengulang sesuai jumlah resistor
            System.out.print("Masukkan resistor ke - " + i + " : "); // Meminta nilai resistor
            r = input.nextDouble(); // Membaca nilai resistor
            if (susunan.equalsIgnoreCase("seri")) { // Memeriksa apakah susunan seri
                total = total + r; // Menjumlahkan semua hambatan seri
            } else { // Jika bukan seri
                jumlahKebalikan = jumlahKebalikan + (1 / r); // Menjumlahkan kebalikan hambatan
            } // Mengakhiri else
        } // Mengakhiri if
        if (susunan.equalsIgnoreCase("paralel")) { // Memeriksa apakah susunan paralel
            total = 1 / jumlahKebalikan; // Menghitung total hambatan paralel
        } // Mengakhiri if
        System.out.printf("Tahanan total = %.2f%n", total); // Menampilkan total hambatan
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class TahananResistor
