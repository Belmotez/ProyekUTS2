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
public class Nomor2 { // Mendefinisikan class Nomor2
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        
        System.out.print("Banyak data yang akan diproses = "); // Meminta jumlah data
        int n = input.nextInt(); // Menyimpan jumlah data
        
        double jumlah = 0; // Nilai awal jumlah
        double bilangan; // Nilai awal bilangan
        int ulang = 1; // Nomor data awal
        
        while (ulang <= n){ // Mengulang sesuai banyak data
            System.out.print("Data ke-" + ulang + " : "); // Meminta bilangan
            bilangan = input.nextDouble(); // Membaca bilangan
            
            jumlah = jumlah + bilangan; // Menambahkan bilangan
            ulang++; // Berpindah ke data berikutnya
        } // Mengakhiri while
        double rataRata = jumlah / n; // Menghitung rata-rata
        
        System.out.printf("Rata-rata data adalah %.0f%n", rataRata); // Menampilkan rata-rata
        
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Nomor2
