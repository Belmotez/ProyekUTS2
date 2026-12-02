/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14; // Menentukan package modul14
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class NilaiFinal { // Mendefinisikan class NilaiFinal
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        double uts1, uts2, uas, total; // Menyimpan nilai ujian dan nilai total
        String nilaiFinal; // Menyimpan nilai akhir dalam huruf
        do { // Memulai perulangan
            System.out.print("Masukkan nilai UTS 1 : "); // Meminta nilai UTS pertama
            uts1 = input.nextDouble(); // Membaca nilai UTS pertama
        } while (uts1 < 0); // Mengulang jika nilai negatif
        do { // Memulai perulangan
            System.out.print("Masukkan nilai UTS 2 : "); // Meminta nilai UTS kedua
            uts2 = input.nextDouble(); // Membaca nilai UTS kedua
        } while (uts2 < 0); // Mengulang jika nilai negatif
        do { // Memulai perulangan
            System.out.print("Masukkan nilai UAS : "); // Meminta nilai UAS
            uas = input.nextDouble(); // Membaca nilai UAS
        } while (uas < 0); // Mengulang jika nilai negatif
        total = 0.3 * uts1 + 0.3 * uts2 + 0.4 * uas; // Menghitung nilai berdasarkan bobot
        if (total >= 80) { // Memeriksa nilai minimal 80
            nilaiFinal = "A"; // Memberikan nilai A
        } else if (total >= 65) { // Memeriksa nilai minimal 65
            nilaiFinal = "B"; // Memberikan nilai B
        } else if (total >= 55) { // Memeriksa nilai minimal 55
            nilaiFinal = "C"; // Memberikan nilai C
        } else if (total >= 50) { // Memeriksa nilai minimal 50
            nilaiFinal = "D"; // Memberikan nilai D
        } else { // Jika nilai kurang dari 50
            nilaiFinal = "E"; // Memberikan nilai E
        } // Mengakhiri else
        System.out.printf("\nNilai total = %.0f%n", total); // Menampilkan nilai total
        System.out.println("Nilai final : " + nilaiFinal); // Menampilkan nilai huruf
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class NilaiFinal
