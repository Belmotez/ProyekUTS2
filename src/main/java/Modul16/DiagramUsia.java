/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16; // Menentukan package modul16
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class DiagramUsia { // Mendefinisikan class DiagramUsia
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int kelompok1 = 0; // Menghitung usia 0-20
        int kelompok2 = 0; // Menghitung usia 21-40
        int kelompok3 = 0; // Menghitung usia 41-60
        int kelompok4 = 0; // Menghitung usia 61-80
        int kelompok5 = 0; // Menghitung usia 81-100
        System.out.print("Masukkan jumlah penduduk : "); // Meminta jumlah penduduk
        int n = input.nextInt(); // Membaca jumlah penduduk
        for (int i = 1; i <= n; i++) { // Mengulang data penduduk
            System.out.print("Usia warga " + i + " : ");// Meminta usia
            int usia = input.nextInt(); // Membaca usia
            if (usia >= 0 && usia <= 20) { // Memeriksa usia 0-20
                kelompok1++; // Menambah kelompok 1
            } else if (usia<= 40 && usia >= 21) { // Memeriksa usia 21-40
                kelompok2++; // Menambah kelompok 2
            } else if (usia<= 60 && usia >= 41) { // Memeriksa usia 41-60
                kelompok3++; // Menambah kelompok 3
            } else if (usia<= 80 && usia >= 61) { // Memeriksa usia 61-80
                kelompok4++; // Menambah kelompok 4
            } else if (usia<= 100 && usia >= 81) { // Memeriksa usia 81-100
                kelompok5++; // Menambah kelompok 5
            } else { // Awal else
                System.out.println("Usia tidak valid!"); // Menampilkan pesan kesalahan
                i--; // Mengulang input usia
            } // Akhir else
        } // Mengakhiri perulangan data penduduk
        System.out.println("\nDistribusi usia penduduk : "); // Menampilkan judul diagram
        System.out.print("\n0 - 20      : "); // Menampilkan kelompok 1
        for (int i = 0; i < kelompok1; i++) { // Mengulang sesuai jumlah penduduk
            System.out.print("*"); // Menampilkan bintang
        } // Mengakhiri perulangan sesuai jumlah penduduk
        System.out.print("\n21 - 40     : "); // Menampilkan kelompok 2
        for (int i = 0; i < kelompok2; i++) { // Mengulang sesuai jumlah penduduk
            System.out.print("*"); // Menampilkan bintang
        } // Mengakhiri perulangan sesuai jumlah penduduk
        System.out.print("\n41 - 60     : "); // Menampilkan kelompok 3
        for (int i = 0; i < kelompok3; i++) { // Mengulang sesuai jumlah penduduk
            System.out.print("*"); // Menampilkan bintang
        } // Mengakhiri perulangan sesuai jumlah penduduk
        System.out.print("\n61 - 80     : "); // Menampilkan kelompok 4
        for (int i = 0; i < kelompok4; i++) { // Mengulang sesuai jumlah penduduk
            System.out.print("*"); // Menampilkan bintang
        } // Mengakhiri perulangan sesuai jumlah penduduk
        System.out.print("\n81 - 100    : "); // Menampilkan kelompok 5
        for (int i = 0; i < kelompok5; i++) { // Mengulang sesuai jumlah penduduk
            System.out.print("*"); // Menampilkan bintang
        } // Mengakhiri perulangan sesuai jumlah penduduk
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class DiagramUsia
