/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16; // Menentukan package modul16

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class StopWatch { // Mendefinisikan class StopWatch
    public static void main(String[] args) { // Method utama untuk menjalankan program
        for (int jam = 0; jam < 12; jam++) { // Mengulang perhitungan jam
            for (int menit = 1; menit <= 60; menit++) { // Mengulang perhitungan menit
                System.out.print("Detik : "); // Menampilkan label detik
                for (int detik = 1; detik <= 60; detik++) { // Mengulang perhitungan detik
                    System.out.print(detik + " "); // Menampilkan angka detik
                } // Mengakhiri perulangan perhitungan detik
                System.out.println("\nMenit : " + menit); // Menampilkan menit
            } // Mengakhiri perulangan perhitungan menit
            System.out.println("Jam : " + (jam + 1)); // Menampilkan jam
        } // Mengakhiri perulangan perhitungan jam
        System.out.println("Stopwatch selesai."); // Menampilkan pesan selesai
    } // Mengakhiri method main
} // Mengakhiri class StopWatch
