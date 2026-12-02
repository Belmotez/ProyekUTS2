/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18; // Menentukan package modul18

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Tugas4 { // Membuat kelas Tugas4
    public static void main(String[] args) { // Awal program utama

        int[] usia1 = {18, 39, 45, 50, 65, 70, 90}; // Membuat array usia pertama
        int[] usia2 = {20, 32, 54, 66, 75, 80, 85, 89, 90, 95, 96}; // Membuat array usia kedua
        int[] usiaGabung = new int[usia1.length + usia2.length]; // Menyiapkan array gabungan

        int i = 0; // Indeks untuk array usia1
        int j = 0; // Indeks untuk array usia2
        int k = 0; // Indeks untuk array usiaGabung

        while (i < usia1.length && j < usia2.length) { // Membandingkan kedua array

            if (usia1[i] <= usia2[j]) { // Memeriksa nilai yang lebih kecil
                usiaGabung[k] = usia1[i]; // Memasukkan nilai dari usia1
                i++; // Berpindah ke elemen usia1 berikutnya
            } else { // Jika nilai usia2 lebih kecil
                usiaGabung[k] = usia2[j]; // Memasukkan nilai dari usia2
                j++; // Berpindah ke elemen usia2 berikutnya
            } // Akhir kondisi perbandingan

            k++; // Berpindah ke posisi array gabungan berikutnya
        } // Akhir perulangan perbandingan

        while (i < usia1.length) { // Memeriksa sisa elemen usia1
            usiaGabung[k] = usia1[i]; // Memasukkan sisa data usia1
            i++; // Berpindah ke elemen berikutnya
            k++; // Berpindah ke posisi gabungan berikutnya
        } // Akhir perulangan usia1

        while (j < usia2.length) { // Memeriksa sisa elemen usia2
            usiaGabung[k] = usia2[j]; // Memasukkan sisa data usia2
            j++; // Berpindah ke elemen berikutnya
            k++; // Berpindah ke posisi gabungan berikutnya
        } // Akhir perulangan usia2

        System.out.println("Isi array usiaGabung:"); // Menampilkan judul hasil

        for (int x = 0; x < usiaGabung.length; x++) { // Mengulang seluruh elemen gabungan
            System.out.print(usiaGabung[x] + " "); // Menampilkan setiap nilai
        } // Akhir perulangan tampilan

    } // Akhir main
} // Akhir kelas