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
public class AkarPersamaanKuadrat { // Mendefinisikan class AkarPersamaanKuadrat
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        double a, b, c; // Menyimpan nilai koefisien persamaan
        double diskriminan; // Menyimpan nilai diskriminan
        double akar1, akar2; // Menyimpan kedua akar persamaan
        double real, imajiner; // Menyimpan bagian real dan imajiner
        do { // Memulai perulangan
            System.out.print("Masukkan nilai a : "); // Meminta nilai a
            a = input.nextDouble(); // Membaca nilai a
        } while (a == 0); // Mengulang jika nilai a sama dengan nol
        System.out.print("Masukkan nilai b : "); // Meminta nilai b
        b = input.nextDouble(); // Membaca nilai b
        System.out.print("Masukkan nilai c : "); // Meminta nilai c
        c = input.nextDouble(); // Membaca nilai c
        diskriminan = b * b - 4 * a * c; // Menghitung diskriminan
        System.out.println("\nHasil Persamaan Kuadrat"); // Menampilkan judul hasil
        if (diskriminan > 0) { // Memeriksa apakah diskriminan positif
            akar1 = (-b + Math.sqrt(diskriminan)) / (2 * a); // Menghitung akar pertama
            akar2 = (-b - Math.sqrt(diskriminan)) / (2 * a); // Menghitung akar kedua
            System.out.println("Jenis akar : Dua akar real berbeda"); // Menampilkan jenis akar
            System.out.printf("Akar pertama : %.2f%n", akar1); // Menampilkan akar pertama
            System.out.printf("Akar kedua %.2f%n", akar2); // Menampilkan akar kedua
        } else if (diskriminan == 0) { // Memeriksa apakah diskriminan nol 
            akar1 = -b / (2 * a); // Menghitung akar kembar
            System.out.println("Jenis akar : Dua akar real sama"); // Menampilkan jenis akar
            System.out.printf("Nilai akar : %.2f%n", akar1); // Menampilkan nilai akar
        } else { // Jika diskriminan negatif
            real = -b / (2 *a); // Menghitung bagian real
            imajiner = Math.sqrt(-diskriminan) / Math.abs (2 * a); // Menghitung bagian imajiner
            System.out.println("Jenis akar : Dua akar kompleks"); // Menampilkan jenis akar
            System.out.printf("Akar pertama : %.2f + %.2fi%n", real, imajiner); // Menampilkan akar pertama
            System.out.printf("Akar kedua : %.2f - %.2fi%n", real, imajiner); // Menampilkan akar kedua
        } // Mengakhiri else
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class AkarPersamaanKuadrat
