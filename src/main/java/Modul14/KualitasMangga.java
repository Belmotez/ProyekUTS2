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
public class KualitasMangga { // Mendefinisikan class KualitasMangga
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner (System.in); // Membuat objek Scanner untuk membaca input
        int n; // Menyimpan jumlah mangga
        int biasa = 0, bagus = 0, unggul = 0; // Menghitung jumlah setiap kategori
        double berat; // Menyimpan berat mangga
        System.out.print("Masukkan jumlah mangga : "); // Meminta jumlah mangga
        n = input.nextInt(); // Membaca jumlah mangga
        for (int i = 1; i <= n; i++) { // Mengulang sesuai jumlah mangga
            do { // Memulai perulangan
                System.out.print("Masukkan berat mangga ke - " + i + " : "); // Meminta berat mangga
                berat = input.nextDouble(); // Membaca berat mangga
            } while (berat <= 0); // Mengulang jika berat nol atau negatif
            if (berat < 500) { // Memeriksa berat kurang dari 500 gram
                System.out.println("Kualitas : BIASA"); // Menampilkan kategori biasa
                biasa++; // Menambah jumlah mangga biasa
            } else if (berat < 750) { // Memeriksa berat kurang dari 750 gram
                System.out.println("Kualitas : BAGUS"); // Menampilkan kategori bagus
                bagus++; // Menambah jumlah mangga bagus
            } else if (berat > 750) { // Memeriksa berat lebih dari 750 gram
                System.out.println("Kualitas : UNGGUL"); // Menampilkan kategori unggul
                unggul++; // Menambah jumlah mangga unggul
            } else { // Jika berat tepat 750 gram
                System.out.println("Berat 750 gram belum ditentukan kategorinya."); // Menampilkan keterangan
            } // Mengakhiri else
        } // Mengakhiri for
        System.out.println("\nHasil Kualitas Mangga : "); // Menampilkan judul hasil
        System.out.println("Jumlah BIASA : " + biasa); // Menampilkan jumlah mangga biasa
        System.out.println("Jumlah BAGUS : " + bagus); // Menampilkan jumlah mangga bagus
        System.out.println("Jumlah UNGGUL : " + unggul); // Menampilkan jumlah mangga unggul
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class KualitasMangga
