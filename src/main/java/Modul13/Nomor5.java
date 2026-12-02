/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13; // Menentukan package modul13
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Nomor5 { // Mendefinisikan class Nomor5
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        
        System.out.print("Banyak mangga yang diproses : "); // Meminta jumlah mangga
        int n = input.nextInt(); // Menyimpan jumlah mangga
        int kecil = 0; // Jumlah harga mangga kecil
        int sedang = 0; // Jumlah harga mangga sedang
        int besar = 0; // Jumlah harga mangga besar
        int ulang = 1; // Nomor mangga awal
        
        while (ulang <= n){ // Mengulang sesuai jumlah mangga
            System.out.print("Berat mangga " + ulang + " : "); // Meminta berat mangga
            double berat = input.nextDouble(); // Membaca berat mangga
            if (berat < 200){ // Memeriksa mangga kecil
                kecil++; // Menambah jumlah mangga kecil
            } else if (berat < 600){ // Memeriksa mangga sedang
                sedang++; // Menambah jumlah mangga sedang
            } else { // Jika berat 600 gram atau lebih
                besar++; // Menambah jumlah mangga besar
            } // Mengakhiri if-else
            ulang++; // Berpindah ke mangga berikutnya
        } // Mengakhiri while 
        System.out.println(); // Tampilan untuk membuat jarak pada output
        System.out.println("Dari " + n + " mangga yang ditimbang : "); // Menampilkan jumlah data
        System.out.println("Kecil : " + kecil + " buah"); // Menampilkan jumlah mangga kecil
        System.out.println("Sedang : " + sedang + " buah"); // Menampilkan jumlah mangga sedang
        System.out.println("Besar : " + besar + " buah"); // Menampilkan jumlah mangga besar
        
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Nomor5
