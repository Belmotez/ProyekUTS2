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
public class Nomor5 { // Mendefinisikan class Nomor5
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("Masukkan nilai UTS 1 : "); // Meminta pengguna memasukkan nilai UTS 1
        double uts1 = input.nextDouble(); // Menyimpan nilai UTS 1 ke variabel uts1
        System.out.println("Masukkan nilai UTS 2 : "); // Meminta pengguna memasukkan nilai UTS 2
        double uts2 = input.nextDouble (); // Menyimpan nilai UTS 2 ke variabel uts2
        System.out.println("Masukkan nilai UAS : "); // Meminta pengguna memasukkan nilai UAS
        double uas = input.nextDouble(); // Menyimpan nilai UAS ke variabel uas
        double nilaiTotal = (0.30 * uts1) + (0.30 * uts2) + (0.40 * uas); // Menghitung nilai total
        String nilaiFinal; // Mendeklarasikan variabel untuk menyimpan nilai huruf
        if (nilaiTotal >= 80) { // Mengecek apakah nilai total minimal 80
            nilaiFinal = "A"; // Memberikan nilai akhir A
        } else if (nilaiTotal >= 65) { // Mengecek apakah nilai total minimal 65
            nilaiFinal = "B"; // Memberi nilai akhir B
        } else if (nilaiTotal >= 55) { // Mengecek apakah nilai total minimal 55
            nilaiFinal = "C"; // Memberi nilai akhir C
        } else if (nilaiTotal >= 50) { // Mengecek apakah nilai total minimal 50
            nilaiFinal = "D"; // Memberikan nilai akhir D
        } else { // Jika nilai total kurang dari 50
            nilaiFinal = "E"; // Memberikan nilai akhir E
        } // Mengakhiri percabangan penentuan nilai
        System.out.println("Nilai total = " + nilaiTotal); // Menampilkan nilai total mahasiswa
        System.out.println("Nilai final = " + nilaiFinal); // Menampilkan nilai final dalam bentuk huruf
    } // Mengakhiri method main
} // Mengakhiri class Nomor5
