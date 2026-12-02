/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17; // Menentukan package modul17
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Kombinasi { // Mendefinisikan class Kombinasi
    static long faktorial (int n) { // Method menghitung faktorial
        long hasil = 1; // Menyimpan hasil faktorial
        
        for (int i = 1; i <= n; i++) { // Mengulang dari 1 sampai n
            hasil *= i; // Mengalikan hasil dengan i
        } // Mengakhiri perulangan dari 1 sampai n
        return hasil; // Mengembalikan hasil faktorial
    }
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner (System.in); // Membuat objek Scanner untuk membaca input
        
        System.out.print("Masukkan nilai n : "); // Meminta nilai n
        int n = input.nextInt(); // Membaca nilai n
        System.out.print("Masukkan nilai r : "); // Meminta nilai r
        int r = input.nextInt(); // Membaca nilai r
        
        if (n < 0 || r < 0 || r > n || n > 20) { // Memeriksa syarat input
            System.out.println("Input tidak valid!"); // Menampilkan pesan kesalahan
        } else { // Memulai jika tidak
            long hasil = faktorial (n) / (faktorial(n - r) * faktorial (r)); // Menghitung kombinasi
            System.out.println("Hasil kombinasi C("+ n + "," + r + ") = " + hasil); // Menampilkan hasil
        } // Mengakhiri else
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Kombinasi