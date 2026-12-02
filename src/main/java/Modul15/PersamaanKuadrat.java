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
public class PersamaanKuadrat { // Mendefinisikan class PersamaanKuadrat
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        double a, b, c; // Menyimpan koefisien persamaan
        double D, x1, x2; // Menyimpan diskriminan dan kedua akar
        double awal, akhir, x, y; // Menyimpan batas X dan hasil Y
        do { // Memulai perulangan
            System.out.print("Masukkan nilai a : "); // Meminta nilai a
            a = input.nextDouble(); // Membaca nilai a
        } while (a == 0); // Mengulang jika nilai a nol
        System.out.print("Masukkan nilai b : "); // eminta nilai b
        b = input.nextDouble(); // Membaca nilai b
        System.out.print("Masukkan nilai c : "); // meminta nilai c
        c = input.nextDouble(); // Membaca nilai c
        D = b * b - 4 * a * c; // Menghitung diskriminan
        if (D > 0) { // Memeriksa apakah ada dua akar real berbeda
            x1 = (-b - Math.sqrt(D)) / (2 * a); // Menghitung akar pertama
            x2 = (-b + Math.sqrt(D)) / (2 * a); // Menghitung akar kedua
            awal = Math.min(x1, x2); // Menentukan akar terkecil
            akhir = Math.max(x1, x2); // Menentukan akar terbesar
            System.out.println("\nAkar pertama : " + x1); // Menampilkan akar pertama
            System.out.println("Akar kedua " + x2); // Menampilkan akar kedua
            System.out.println("\nHasil Perhitungan : "); // Menampilkan judul hasil
            System.out.println("X\t\tY"); // Menampilkan judul kolom X dan Y
            for (x = awal; x <= akhir + 0.0000001; x += 0.25) { // Mengulang X dengan kenaikan 0,25
                y = a * x * x + b * x + c; // Menghitung nilai Y
                System.out.printf("%-8.2f %10.2f%n", x, y); // Menampilkan X dan Y
            } // Mengakhiri for
        } else { // Jika diskriminan tidak positif
            System.out.println("Persamaan tidak memiliki dua akar real berbeda."); // Menampilkan keterangan
        } // Mengakhiri else
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class PersamaanKuadrat
