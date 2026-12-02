/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18; // Menentukan package modul18
import java.util.Scanner; // Mengimpor Scanner untuk membaca input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Tugas3 { // Membuat kelas Tugas3
    public static void main(String[] args) { // Awal program utama

        Scanner input = new Scanner(System.in); // Membuat objek Scanner
        int n; // Menyimpan jumlah data
        double[] hitung; // Membuat variabel array bertipe double
        double jumlah = 0; // Menyimpan jumlah seluruh data
        double maksimum; // Menyimpan nilai terbesar
        double minimum; // Menyimpan nilai terkecil
        double rataRata; // Menyimpan rata-rata

        System.out.print("Masukkan jumlah data: "); // Meminta jumlah data
        n = input.nextInt(); // Membaca jumlah data

        if (n <= 0) { // Memeriksa jumlah data
            System.out.println("Jumlah data harus lebih dari 0"); // Menampilkan pesan kesalahan
            input.close(); // Menutup Scanner
            return; // Menghentikan program
        } // Akhir kondisi

        hitung = new double[n]; // Membuat array sesuai jumlah data

        for (int i = 0; i < n; i++) { // Mengulang sebanyak N kali
            System.out.print("Data ke-" + (i + 1) + " : "); // Meminta data
            hitung[i] = input.nextDouble(); // Menyimpan data ke array
        } // Akhir perulangan input

        maksimum = hitung[0]; // Menganggap data pertama sebagai maksimum
        minimum = hitung[0]; // Menganggap data pertama sebagai minimum

        for (int i = 0; i < n; i++) { // Mengulang untuk mengolah data
            jumlah += hitung[i]; // Menjumlahkan seluruh data

            if (hitung[i] > maksimum) { // Memeriksa nilai terbesar
                maksimum = hitung[i]; // Memperbarui nilai maksimum
            } // Akhir kondisi maksimum

            if (hitung[i] < minimum) { // Memeriksa nilai terkecil
                minimum = hitung[i]; // Memperbarui nilai minimum
            } // Akhir kondisi minimum
        } // Akhir perulangan pengolahan

        rataRata = jumlah / n; // Menghitung rata-rata

        System.out.println("\nIsi array:"); // Menampilkan judul array

        for (int i = 0; i < n; i++) { // Mengulang untuk menampilkan data
            System.out.println("Data ke-" + (i + 1) + " : " + hitung[i]); // Menampilkan isi array
        } // Akhir perulangan tampilan

        System.out.println("Jumlah elemen : " + n); // Menampilkan jumlah elemen
        System.out.println("Jumlah data   : " + jumlah); // Menampilkan total data
        System.out.println("Rata-rata     : " + rataRata); // Menampilkan rata-rata
        System.out.println("Nilai maksimum: " + maksimum); // Menampilkan nilai terbesar
        System.out.println("Nilai minimum : " + minimum); // Menampilkan nilai terkecil

        input.close(); // Menutup Scanner
    } // Akhir main
} // Akhir kelas