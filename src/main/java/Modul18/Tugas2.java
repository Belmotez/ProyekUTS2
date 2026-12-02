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
public class Tugas2 { // Membuat kelas Tugas2
    public static void main(String[] args) { // Awal program utama

        Scanner input = new Scanner(System.in); // Membuat objek Scanner
        int[] hitung = new int[5]; // Membuat array berukuran 5
        int jumlah = 0; // Menyimpan jumlah seluruh data
        int maksimum; // Menyimpan nilai terbesar
        int minimum; // Menyimpan nilai terkecil
        double rataRata; // Menyimpan nilai rata-rata

        System.out.println("Masukkan 5 data bilangan bulat"); // Menampilkan instruksi

        for (int i = 0; i < hitung.length; i++) { // Mengulang sesuai jumlah elemen
            System.out.print("Data ke-" + (i + 1) + " : "); // Meminta data
            hitung[i] = input.nextInt(); // Menyimpan data ke array
        } // Akhir perulangan input

        maksimum = hitung[0]; // Menganggap data pertama sebagai maksimum
        minimum = hitung[0]; // Menganggap data pertama sebagai minimum

        for (int i = 0; i < hitung.length; i++) { // Mengulang untuk mengolah data
            jumlah += hitung[i]; // Menambahkan data ke jumlah

            if (hitung[i] > maksimum) { // Memeriksa nilai terbesar
                maksimum = hitung[i]; // Memperbarui nilai maksimum
            } // Akhir kondisi maksimum

            if (hitung[i] < minimum) { // Memeriksa nilai terkecil
                minimum = hitung[i]; // Memperbarui nilai minimum
            } // Akhir kondisi minimum
        } // Akhir perulangan pengolahan

        rataRata = (double) jumlah / hitung.length; // Menghitung rata-rata

        System.out.println("\nIsi array:"); // Menampilkan judul array

        for (int i = 0; i < hitung.length; i++) { // Mengulang untuk menampilkan data
            System.out.println("Data ke-" + (i + 1) + " : " + hitung[i]); // Menampilkan isi array
        } // Akhir perulangan tampilan

        System.out.println("Jumlah elemen : " + hitung.length); // Menampilkan jumlah elemen
        System.out.println("Jumlah data   : " + jumlah); // Menampilkan total data
        System.out.println("Rata-rata     : " + rataRata); // Menampilkan rata-rata
        System.out.println("Nilai maksimum: " + maksimum); // Menampilkan nilai terbesar
        System.out.println("Nilai minimum : " + minimum); // Menampilkan nilai terkecil

        input.close(); // Menutup Scanner
    } // Akhir main
} // Akhir kelas