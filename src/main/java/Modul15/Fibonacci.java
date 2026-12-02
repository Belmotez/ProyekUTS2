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
public class Fibonacci { // Mendefinisikan class Fibonacci
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int n; // Menyimpan jumlah suku Fibonacci
        int angka1 = 1; // Menentukan angka pertama
        int angka2 = 1; // Menentukan angka kedua
        int berikutnya; // Menyimpan angka berikutnya
        System.out.print("Masukkan jumlah suku Fibonacci : "); // Meminta jumlah suku
        n = input.nextInt(); // Membaca jumlah suku
        System.out.println("Deret Fibonacci : "); // Menampilkan judul deret
        for (int i = 1; i <= n; i++) { // Mengulang sesuai jumlah suku
            System.out.print(angka1 + " "); // Menampilkan angka Fibonacci
            berikutnya = angka1 + angka2; // Menjumlahkan dua angka sebelumnya
            angka1 = angka2; // Memindahkan angka kedua ke posisi pertama
            angka2 = berikutnya; // Menyimpan angka berikutnya
        } // Mengakhiri for
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Fibonacci
