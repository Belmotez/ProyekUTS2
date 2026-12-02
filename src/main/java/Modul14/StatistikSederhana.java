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
public class StatistikSederhana { // Mendefinisikan class StatistikSederhana
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int n; // Menyimpan banyaknya data
        double data; // Menyimpan nilai data
        double jumlah = 0; // Menyimpan total seluruh data
        double jumlahKuadrat = 0; // Menyimpan total kuadrat data
        double terbesar = 0; // Menyimpan nilai terbesar
        double terkecil = 0; // Menyimpan nilai terkecil
        do { // Memulai perulangan
            System.out.print("Masukkan banyak data yang akan diolah : "); // Meminta jumlah data  
            n = input.nextInt(); // Membaca jumlah data
        } while (n <= 0); // Mengulang jika jumlah data nol atau negatif
        int i = 1; // Memulai urutan dari data pertama
        while (i <= n) { // Mengulang selama data belum selesai dimasukkan
            System.out.print("Masukkan data ke - " + i + " : "); // Meminta nilai data
            data = input .nextDouble(); // Membaca nilai data
            if (i == 1) { // Memeriksa apakah data pertama
                terbesar = data; // Menjadikan data pertama sebagai nilai terbesar
                terkecil = data; // Menjadikan data pertama sebagai nilai terkecil
            } else { // Jika bukan data pertama
                if (data > terbesar) { // Memeriksa apakah data lebih besar
                    terbesar = data; // Mengubah nilai terbesar
                } // Mengakhiri if
                if (data < terkecil) { // Memeriksa apakah data lebih kecil
                    terkecil = data; // Mengubah nilai terkecil
                } // Mengakhiri if
            } // Mengakhiri else
            jumlah = jumlah + data; // Menambahkan data ke total
            jumlahKuadrat = jumlahKuadrat + data * data; // Menambahkan kuadrat data
            i++; // Melanjutkan ke urutan data berikutnya
        } // Mengakhiri while
        double rataRata = jumlah / n; // Menghitung nilai rata-rata
        double rentang = terbesar - terkecil; // Menghitung selisih terbesar dan terkecil
        double variansi = (jumlahKuadrat - n * rataRata * rataRata) / n; // Menghitung variansi
        double deviasi = Math.sqrt(variansi); // Menghitung deviasi standar
        System.out.println("\nHasil Statistik : "); // Menampilkan judul hasil
        System.out.printf("Data terbesar = %.0f%n", terbesar); // Menampilkan data terbesar
        System.out.printf("Data terkecil = %.0f%n", terkecil); // Menampilkan data terkecil
        System.out.printf("Rentang data = %.0f%n", rentang); // Menampilkan rentang data
        System.out.printf("Rata-rata : %.2f%n", rataRata); // Menampilkan rata-rata
        System.out.printf("Variansi : %.2f%n", variansi); // Menampilkan variansi
        System.out.printf("Deviasi standar : %.2f%n", deviasi); // Menampilkan deviasi standar
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class StatistikSederhana
