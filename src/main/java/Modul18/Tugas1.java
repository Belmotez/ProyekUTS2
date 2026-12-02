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
public class Tugas1 { // Membuat kelas Tugas1
    public static void main(String[] args) { // Awal program utama

        Scanner input = new Scanner(System.in); // Membuat objek Scanner
        int[] hitung = new int[5]; // Membuat array hitung berukuran 5
        int[] cadangan = new int[5]; // Membuat array cadangan berukuran 5

        System.out.println("Masukkan 5 data bilangan bulat"); // Menampilkan instruksi

        for (int i = 0; i < 5; i++) { // Mengulang sebanyak 5 kali
            System.out.print("Data ke-" + (i + 1) + " : "); // Meminta data
            hitung[i] = input.nextInt(); // Menyimpan input ke array hitung
        } // Akhir perulangan input

        for (int i = 0; i < 5; i++) { // Mengulang untuk menyalin data
            cadangan[i] = hitung[i]; // Menyalin isi hitung ke cadangan
        } // Akhir perulangan penyalinan

        System.out.println("\nIsi array hitung:"); // Menampilkan judul array hitung

        for (int i = 0; i < 5; i++) { // Mengulang untuk menampilkan hitung
            System.out.println("Data ke-" + (i + 1) + " : " + hitung[i]); // Menampilkan data
        } // Akhir perulangan

        System.out.println("\nIsi array cadangan:"); // Menampilkan judul array cadangan

        for (int i = 0; i < 5; i++) { // Mengulang untuk menampilkan cadangan
            System.out.println("Data ke-" + (i + 1) + " : " + cadangan[i]); // Menampilkan data
        } // Akhir perulangan

        input.close(); // Menutup Scanner
    } // Akhir main
} // Akhir kelas