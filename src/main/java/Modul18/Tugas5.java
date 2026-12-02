/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18; // Menentukan package modul18

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Tugas5 { // Membuat kelas Tugas5
    public static void main(String[] args) { // Awal program utama

        int[] Bil = {23, 26, 30, 32, 33, 69, 50, 70, 80, 55, 76, 53, 21}; // Membuat array Bil

        int jumlahGenap = 0; // Menghitung banyak bilangan genap
        int jumlahGanjil = 0; // Menghitung banyak bilangan ganjil

        for (int i = 0; i < Bil.length; i++) { // Memeriksa seluruh isi array
            if (Bil[i] % 2 == 0) { // Memeriksa apakah bilangan genap
                jumlahGenap++; // Menambah jumlah bilangan genap
            } else { // Jika bilangan tidak genap
                jumlahGanjil++; // Menambah jumlah bilangan ganjil
            } // Akhir kondisi
        } // Akhir perulangan menghitung

        int[] genap = new int[jumlahGenap]; // Membuat array untuk bilangan genap
        int[] ganjil = new int[jumlahGanjil]; // Membuat array untuk bilangan ganjil

        int g = 0; // Indeks array genap
        int j = 0; // Indeks array ganjil

        for (int i = 0; i < Bil.length; i++) { // Memeriksa kembali seluruh data
            if (Bil[i] % 2 == 0) { // Memeriksa bilangan genap
                genap[g] = Bil[i]; // Menyimpan ke array genap
                g++; // Berpindah ke posisi genap berikutnya
            } else { // Jika bilangan ganjil
                ganjil[j] = Bil[i]; // Menyimpan ke array ganjil
                j++; // Berpindah ke posisi ganjil berikutnya
            } // Akhir kondisi
        } // Akhir perulangan pemisahan

        System.out.println("Bilangan Genap:"); // Menampilkan judul genap

        for (int i = 0; i < genap.length; i++) { // Mengulang isi array genap
            System.out.print(genap[i] + " "); // Menampilkan bilangan genap
        } // Akhir perulangan genap

        System.out.println("\n\nBilangan Ganjil:"); // Menampilkan judul ganjil

        for (int i = 0; i < ganjil.length; i++) { // Mengulang isi array ganjil
            System.out.print(ganjil[i] + " "); // Menampilkan bilangan ganjil
        } // Akhir perulangan ganjil

        System.out.println(); // Membuat baris baru

    } // Akhir main
} // Akhir kelas