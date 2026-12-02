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
public class BonusKaryawan { // Mendefinisikan class BonusKaryawan
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int golongan; // Menyimpan golongan karyawan
        int masaKerja; // Menyimpan masa kerja
        double gajiPokok; // Menyimpan gaji pokok
        double persenBonus = 0; // Menyimpan persentase bonus
        double bonus; // Menyimpan jumlah bonus
        System.out.println("Masukkan golongan (1-4) : "); // Meminta golongan
        golongan = input.nextInt(); // Membaca golongan
        System.out.println("Masukkan masa kerja (tahun) : "); // Meminta masa kerja
        masaKerja = input.nextInt(); // Membaca masa kerja
        System.out.println("Masukkan gaji pokok : "); // Meminta gaji pokok
        gajiPokok = input.nextDouble(); // Membaca gaji pokok
        switch (golongan) { // Menentukan bonus berdasarkan golongan
            case 1 : // Golongan 1
                if (masaKerja >= 0 && masaKerja <= 10) { // Memeriksa masa kerja 0-10 tahun
                    persenBonus = 0.50; // Bonus 50%
                } else if (masaKerja <= 20) { // Memeriksa masa kerja 11-20 tahun
                    persenBonus = 0.60; // Bonus 60%
                } else if (masaKerja <= 30) { // Memeriksa masa kerja 21-30 tahun
                    persenBonus = 0.70; // Bonus 70%
                } // Mengakhiri if setelah case 1
                break; // Menghentikan switch
            case 2 : // Golongan 2
                if (masaKerja >= 0 && masaKerja <= 10) { // Memeriksa masa kerja 0-10 tahun
                    persenBonus = 0.60; // Bonus 60%
                } else if (masaKerja <= 20) { // Memeriksa masa kerja 11-20 tahun
                    persenBonus = 0.70; // Bonus 70%
                } else if (masaKerja <= 30) { // Memeriksa masa kerja 21-30 tahun
                    persenBonus = 0.80; // Bonus 80%
                } // Mengakhiri if setelah case 2
                break; // Menghentikan switch
            case 3 : // Golongan 3
                if (masaKerja >= 0 && masaKerja <= 10) { // Memeriksa masa kerja 0-10 tahun
                    persenBonus = 0.70; // Bonus 70%
                } else if (masaKerja <= 20) { // Memeriksa masa kerja 11-20 tahun
                    persenBonus = 0.80; // Bonus 80%
                } else if (masaKerja <= 30) { // Memeriksa masa kerja 21-30 tahun
                    persenBonus = 0.90; // Bonus 90%
                } // Mengakhiri if setelah case 3
                break; // Menghentikan switch
            case 4 : // Golongan 4
                if (masaKerja >= 0 && masaKerja <= 10) { // Memeriksa masa kerja 0-10 tahun
                    persenBonus = 0.80; // Bonus 80%
                } else if (masaKerja <= 20) { // Memeriksa masa kerja 11-20 tahun
                    persenBonus = 0.90; // Bonus 90%
                } else if (masaKerja <= 30) { // Memeriksa masa kerja 21-30 tahun
                    persenBonus = 1.00; // Bonus 100%
                } // Mengakhiri if setelah case 4
                break; // Menghentikan switch
            default: // Jika golongan tidak valid
                System.out.println("Golongan tidak valid."); // Menampilkan golongan tidak valid
                return; // Mengakhiri program
            } // Mengakhiri case 1-4
        if (persenBonus == 0) { // Memeriksa masa kerja
            System.out.println("Masa kerja tidak valid."); // Menampilkan masa kerja tidak valid
        } else { // Jika data valid 
            bonus = gajiPokok * persenBonus; // Menghitung Bonus
            System.out.println("Persentase bonus = " + (persenBonus * 100) + "%"); // Menampilkan persentase bonus
            System.out.println("Bonus karyawan = Rp" + bonus); // Menampilkan bonus karyawan
        } // Mengakhiri switch (golongan)
    } // Mengakhiri method main
} // Mengakhiri class BonusKaryawan
