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
public class Nomor4 { // Mendefinisikan class Nomor4
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int ulang = 1; // Nomor data awal
        
        while (ulang <= 10){ // Mengulang sebanyak 10 kali
            System.out.print("Masukkan suhu Celcius ke-" + ulang + " : "); // Meminta suhu
            double celcius = input.nextDouble(); // Membaca suhu celcius
            double reamur = 4.0 / 5.0 * celcius; // Menghitung Reamur
            double fahrenheit = 9.0 / 5.0 * celcius + 32; // Menghitung Fahrenheit
            System.out.printf("Hasil konversi Reamur : %.0f%n", reamur); // Menampilkan Reamur
            System.out.printf("Hasil konversi Fahrenheit : %.0f%n", fahrenheit ); // Menampilkan Fahrenheit
            System.out.println(); // Tampilan untuk membuat jarak pada output
            ulang++; // Berpindah ke data berikutnya
        } // Mengakhiri while
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class Nomor4
