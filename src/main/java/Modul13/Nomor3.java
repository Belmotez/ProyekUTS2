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
public class Nomor3 { // Mendefinisikan class Nomor3
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        
        System.out.println("Tabel Konversi Celcius ke Reamur dan Fahrenheit"); // Tampilan Tabel pada awal input
        
        System.out.print("Masukkan nilai suhu minimum : "); // Meminta suhu minimum
        int minimum = input.nextInt(); // Menyimpan suhu minimum
        
        System.out.print("Masukkan nilai suhu Maksimum : "); // Meminta suhu maksimum
        int maksimum = input.nextInt(); // Menyimpan suhu maksimum
        
        System.out.print("Masukkan selisih kenaikan : "); // Meminta kenaikan suhu
        int kenaikan = input.nextInt(); // Menyimpan kenaikan suhu
        
        System.out.println(); // Tampilan untuk membuat jarak pada output
        System.out.printf("%-15s %-15s %-15s%n", "Celcius", "Reamur", "Fahrenheit"); // Judul tabel
        
        int celcius = minimum; // Memulai dari suhu minimum
        
        while (celcius <= maksimum){ // Mengulang sampai suhu maksimum
            double reamur = 4.0 / 5.0 * celcius; // Menghitung Reamur
            double fahrenheit = 9.0 / 5.0 * celcius + 32; // Menghitung Fahrenheit
            
            System.out.printf("%-15d %-15.0f %-15.0f%n", celcius, reamur, fahrenheit); // Menampilkan hasil
            celcius = celcius + kenaikan; // Menambah suhu
        } // Mengakhiri while
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Nomor3
