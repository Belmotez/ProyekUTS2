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
public class Nomor3 { // Mendefinisikan class Nomor3
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("Masukkan tinggi badan (cm) : "); // Meminta pengguna memasukkan tinggi badan
        double tinggi = input.nextDouble(); // Menyimpan tinggi badan ke variabel tinggi
        System.out.println("Masukkan berat badan (kg) : "); // Meminta pengguna memasukkan berat badan
        double berat = input.nextDouble(); // Menyimpan berat badan ke variabel berat
        double selisih = tinggi - berat; // Menghitung selisih antara tinggi dan berat badan
        if (selisih >= 90 && selisih <= 110){ // Mengecek apakah selisih berada antara 90 sampai 110
            System.out.println("Berat badan ideal"); // Menampilkan bahwa berat badan ideal
        } else if (selisih < 90) { // Mengecek apakah selisih kurang dari 90
            System.out.println("Terlalu gemuk"); // Menampilkan bahwa berat badan terlalu gemuk
        } else { // Jika kedua kondisi sebelumnya tidak terpenuhi
            System.out.println("Terlalu kurus"); // Menampilkan bahwa berat badan terlalu kurus
        } // Mengakhiri percabangan if-else
    } // Mengakhiri method main
} // Mengakhiri class Nomor3
