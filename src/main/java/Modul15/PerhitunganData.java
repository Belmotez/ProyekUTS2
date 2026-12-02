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
public class PerhitunganData { // Mendefinisikan class PerhitunganData
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int n; // Menyimpan banyaknya data
        double data; // Menyimpan nilai data
        double jumlahKuadrat = 0; // Menyimpan jumlah kuadrat data
        double jumlahAkar = 0; // Menyimpan jumlah akar data
        double jumlahKebalikan = 0; // Menyimpan jumlah kebalikan data
        System.out.print("Masukkan banyak data : "); // Meminta jumlah data
        n = input.nextInt(); // Membaca jumlah data
        for (int i = 1; i <= n; i++) { // Mengulang sebanyak jumlah data
            do { // Memulai perulangan
                System.out.print("Masukkan data ke - " + i + " : "); // Meminta nilai data
                data = input.nextDouble(); // Membaca nilai data
            } while (data < 0); // Mengulang jika data negatif
            jumlahKuadrat = jumlahKuadrat + data * data; // Menghitung jumlah kuadrat
            jumlahAkar = jumlahAkar + Math.sqrt(data); // Menghitung jumlah akar
            if (data != 0) { // Memeriksa agar data tidak sama dengan nol
                jumlahKebalikan = jumlahKebalikan + (1 / data); // Menghitung kebalikan data
            } // Mengakhiri if
        } // Mengakhiri for
        System.out.println("\nHasil Perhitungan : "); // Menampilkan judul hasil
        System.out.printf("Jumlah kuadrat data = %.0f%n", jumlahKuadrat); // Menampilkan jumlah kuadrat
        System.out.printf("Jumlah akar data = %.0f%n", jumlahAkar); // Menampilkan jumlah akar
        System.out.printf("Jumlah kebalikan data = %.4f%n", jumlahKebalikan); // Menampilkan jumlah kebalikan
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class PerhitunganData
