/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12; // Menentukan package modul12
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class JumlahHari { // Mendefinisikan class JumlahHari
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int bulan; // Menyimpan nomor bulan
        int jumlahHari; // Menyimpan jumlah hari
        System.out.println("Masukkan nomor bulan (1-12) : "); // Meminta input bulan
        bulan = input.nextInt(); // Membaca nomor bulan
        switch (bulan) { // Menentukan jumlah hari
            case 1: // Januari
            case 3: // Maret
            case 5: // Mei
            case 7: // Juli
            case 8: // Agustus
            case 10: // Oktober
            case 12: // Desember
                jumlahHari = 31; // Menetapkan 31 hari
                break; // Menghentikan switch
            case 4: // April
            case 6: // Juni
            case 9: // September
            case 11: // November
                jumlahHari = 30; // Menetapkan 30 hari
                break; // Menghentikan switch
            case 2: // Februari
                jumlahHari = 28; // Menentapkan 28 hari
                break; // Menghentikan switch
            default: // Jika input tidak valid
                jumlahHari = 0; // Menetapkan nilai tidak valid
                break; // Menghentikan switch
        } // Mengakhiri switch (bulan)
        if (jumlahHari == 0) { // Memeriksa input tidak valid  
            System.out.println("Bulan tidak valid."); // Menampilkan bulan tidak valid
            System.out.println("Jumlah hari = " + jumlahHari); // Menampilkan jumlah hari
        } else { // Jika input valid           
            System.out.println("Jumlah hari = " + jumlahHari); // Menampilkan jumlah hari
        } // Mengakhiri if-else setelah switch (bulan)
    } // Mengakhiri method main
} // Mengakhiri class JumlahHari
