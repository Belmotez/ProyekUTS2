/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19; // Menentukan package modul19
import java.util.Arrays; // Menggunakan Arrays untuk menampilkan isi array
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SortingLab3 { // Membuat class SortingLab3
    static int perbandingan = 0; // Menghitung jumlah perbandingan
    static int pergerakan = 0; // Menghitung jumlah pertukaran atau pergeseran

    // Method untuk mengurutkan data menggunakan Bubble Sort
    static void bubbleSort(int[] data) {
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Mengulang proses pengurutan
            boolean ditukar = false; // Menandai apakah terjadi pertukaran

            for (int j = 0; j < n - 1 - i; j++) { // Membandingkan elemen berdekatan
                perbandingan++; // Menambah jumlah perbandingan

                if (data[j] > data[j + 1]) { // Memeriksa apakah elemen perlu ditukar
                    int sementara = data[j]; // Menyimpan nilai sementara
                    data[j] = data[j + 1]; // Memindahkan elemen berikutnya
                    data[j + 1] = sementara; // Menempatkan nilai sementara
                    pergerakan++; // Menambah jumlah pertukaran
                    ditukar = true; // Menandai bahwa pertukaran terjadi
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (!ditukar) { // Memeriksa apakah tidak ada pertukaran
                break; // Menghentikan pengurutan jika data sudah terurut
            } // Akhir kondisi if
        } // Akhir perulangan luar
    } // Akhir method Bubble Sort

    // Method untuk mengurutkan data menggunakan Selection Sort
    static void selectionSort(int[] data) {
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Menentukan posisi elemen
            int indeksMinimum = i; // Menyimpan indeks nilai terkecil

            for (int j = i + 1; j < n; j++) { // Mencari nilai terkecil
                perbandingan++; // Menambah jumlah perbandingan

                if (data[j] < data[indeksMinimum]) { // Membandingkan nilai elemen
                    indeksMinimum = j; // Memperbarui indeks nilai terkecil
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (indeksMinimum != i) { // Memeriksa apakah posisi minimum berubah
                int sementara = data[i]; // Menyimpan nilai sementara
                data[i] = data[indeksMinimum]; // Memindahkan nilai terkecil
                data[indeksMinimum] = sementara; // Menempatkan nilai sebelumnya
                pergerakan++; // Menambah jumlah pertukaran
            } // Akhir kondisi if
        } // Akhir perulangan luar
    } // Akhir method Selection Sort

    // Method untuk mengurutkan data menggunakan Insertion Sort
    static void insertionSort(int[] data) {
        for (int i = 1; i < data.length; i++) { // Mengulang elemen mulai indeks kedua
            int kunci = data[i]; // Menyimpan nilai yang akan disisipkan
            int j = i - 1; // Memeriksa elemen sebelumnya

            while (j >= 0) { // Memeriksa apakah indeks masih valid
                perbandingan++; // Menambah perbandingan nilai elemen

                if (data[j] > kunci) { // Memeriksa apakah elemen lebih besar dari kunci
                    data[j + 1] = data[j]; // Menggeser elemen ke kanan
                    pergerakan++; // Menambah jumlah pergeseran
                    j--; // Bergerak ke elemen sebelumnya
                } else {
                    break; // Berhenti jika posisi kunci sudah tepat
                } // Akhir kondisi if-else
            } // Akhir perulangan while

            data[j + 1] = kunci; // Menyisipkan kunci pada posisi yang tepat
        } // Akhir perulangan for
    } // Akhir method Insertion Sort

    // Method untuk menampilkan isi array
    static void tampilkanArray(int[] data) {
        System.out.println(Arrays.toString(data)); // Menampilkan seluruh elemen array
    } // Akhir method tampilkanArray

    // Method untuk menguji ketiga algoritma pada satu jenis data
    static void ujiPengurutan(String nama, int[] dataAwal) {
        System.out.println("\nJenis Data: " + nama); // Menampilkan nama jenis data
        System.out.println("Data Awal : " + Arrays.toString(dataAwal)); // Menampilkan data awal

        int[] a = dataAwal.clone(); // Menyalin data untuk Bubble Sort
        int[] b = dataAwal.clone(); // Menyalin data untuk Selection Sort
        int[] c = dataAwal.clone(); // Menyalin data untuk Insertion Sort

        // Menguji Bubble Sort
        perbandingan = 0; // Mengatur ulang penghitung perbandingan
        pergerakan = 0; // Mengatur ulang penghitung pertukaran
        bubbleSort(a); // Menjalankan Bubble Sort

        System.out.print("Bubble Sort    : "); // Menampilkan nama algoritma
        tampilkanArray(a); // Menampilkan hasil pengurutan
        System.out.println("Jumlah Perbandingan: " + perbandingan
                + ", Jumlah Pertukaran: " + pergerakan); // Menampilkan jumlah operasi

        // Menguji Selection Sort
        perbandingan = 0; // Mengatur ulang penghitung perbandingan
        pergerakan = 0; // Mengatur ulang penghitung pertukaran
        selectionSort(b); // Menjalankan Selection Sort

        System.out.print("Selection Sort : "); // Menampilkan nama algoritma
        tampilkanArray(b); // Menampilkan hasil pengurutan
        System.out.println("Jumlah Perbandingan: " + perbandingan
                + ", Jumlah Pertukaran: " + pergerakan); // Menampilkan jumlah operasi

        // Menguji Insertion Sort
        perbandingan = 0; // Mengatur ulang penghitung perbandingan
        pergerakan = 0; // Mengatur ulang penghitung pergeseran
        insertionSort(c); // Menjalankan Insertion Sort

        System.out.print("Insertion Sort : "); // Menampilkan nama algoritma
        tampilkanArray(c); // Menampilkan hasil pengurutan
        System.out.println("Jumlah Perbandingan: " + perbandingan
                + ", Jumlah Pergeseran: " + pergerakan); // Menampilkan jumlah operasi
    } // Akhir method ujiPengurutan

    // Method utama untuk menjalankan seluruh pengujian
    public static void main(String[] args) {

        int[] acak = {7, 2, 5, 1, 9}; // Data dengan urutan acak
        int[] terurut = {1, 2, 3, 4, 5}; // Data yang sudah terurut
        int[] terbalik = {5, 4, 3, 2, 1}; // Data dengan urutan terbalik
        int[] duplikat = {4, 2, 4, 1, 2}; // Data yang memiliki nilai sama
        int[] hampirTerurut = {1, 2, 4, 3, 5}; // Data yang hampir terurut

        ujiPengurutan("Data Acak", acak); // Menguji data acak
        ujiPengurutan("Data Terurut", terurut); // Menguji data terurut
        ujiPengurutan("Data Terbalik", terbalik); // Menguji data terbalik
        ujiPengurutan("Data Duplikat", duplikat); // Menguji data duplikat
        ujiPengurutan("Data Hampir Terurut", hampirTerurut); // Menguji data hampir terurut

    } // Akhir method main
} // Akhir class SortingLab3