/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11; // Menentukan package modul11
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Nomor2 { // Mendefinisikan class Nomor2
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("Masukkan nama : "); // Meminta pengguna memasukkan nama pertama
        String nama1 = input.nextLine(); // Menyimpan nama pertama ke variabel nama1
        System.out.println("Masukkan umur : "); // Meminta pengguna memasukkan umur pertama
        int umur1 = input.nextInt(); // Menyimpan umur pertama ke variabel umur1
        input.nextLine(); // Membersihkan sisa baris input dari keyboard
        System.out.println("Masukkan nama : "); // Meminta pengguna memasukkan nama kedua
        String nama2 = input.nextLine(); // Menyimpan nama kedua ke variabel nama2
        System.out.println("Masukkan umur : "); // Meminta pengguna memasukkan umur kedua
        int umur2 = input.nextInt(); // Menyimpan umur kedua ke variabel umur2
        if (umur1 > umur2) { // Mengecek apakah umur pertama lebih besar
            System.out.println(nama1 + " lebih tua dari " + nama2); // Menampilkan bahwa nama1 lebih tua
        } else if (umur1 < umur2) { // Mengecek apakah umur pertama lebih kecil
            System.out.println(nama1 + " lebih muda dari " + nama2); // Menampilkan bahwa nama1 lebih muda
        } else { // Jika kedua umur sama
            System.out.println(nama1 + " dan " + nama2 + " memiliki umur yang sama "); // Menampilkan bahwa umur mereka sama
        } // Mengakhiri percabangan if-else
    } // Mengakhiri method main
} // Mengakhiri class Nomor2
