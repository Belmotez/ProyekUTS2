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
public class SegitigaPascal { // Mendefinisikan class SegitigaPascal
    static long faktorial (int n) { // Method menghitung faktorial
        long hasil = 1; // Menyimpan hasil faktorial
        
        for (int i = 1; i <= n; i++) { // Mengulang dari 1 sampai n
            hasil *= i; // Mengalikan hasil dengan i
        } // Mengakhiri perulangan dari 1 sampai n
        return hasil; // Mengembalikan hasil faktorial
    } // Mengakhiri method menghitung faktorial
    static long kombinasi (int n, int r) { // Method menghitung kombinasi
        return faktorial(n) / (faktorial(n - r) * faktorial (r)); // Menghitung rumus kombinasi
    } // Mengakhiri method menghitung kombinasi
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner (System.in); // Membuat objek Scanner untuk membaca input
        
        System.out.print("Masukkan nilai n : "); // Meminta nilai n
        int n = input.nextInt(); // Membaca nilai n
        
        if (n < 0 || n > 20) { // Memeriksa nilai n
            System.out.println("Input tidak valid!"); // Menampilkan pesan kesalahan
        } else { // Akhir pemeriksaan dan awal else
            System.out.println("Bilangan Segitiga Pascal : "); // Menampilkan judul
            
            for (int r = 0; r <= n; r++) { // Mengulang dari r = 0 sampai n
                System.out.print(kombinasi (n, r) + " "); // Menampilkan hasil kombinasi
            } // Mengakhiri perulangan dari r = 0 sampai n
            System.out.println(); // Pindah ke baris berikutnya
        } // Mengakhiri else
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class SegitigaPascal