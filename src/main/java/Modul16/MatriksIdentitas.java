/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16; // Menentukan package modul16
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class MatriksIdentitas { // Mendefinisikan class MatriksIdentitas
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.print("Masukkan ukuran matriks N : "); // Meminta ukuran matriks
        int n = input.nextInt(); // Membaca ukuran matriks
        for (int i = 0; i < n; i++) { // Mengulang baris
            for (int j = 0; j < n; j++) { // Mengulang kolom
                if (i == j) { // Memeriksa diagonal utama
                    System.out.print("1    "); // Menampilkan angka 1
                } else { // Awal else
                    System.out.print("0    "); // Menampilkan angka 0
                } // Akhir else
            } // Mengakhiri perulangan kolom
            System.out.println(); // Pindah baris
        } // Mengakhiri perulangan baris
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class MatriksIdentitas
