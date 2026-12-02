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
public class SortingLab2 { // Membuat kelas SortingLab2
    static int comparison; // Menghitung jumlah perbandingan
    static int movement; // Menghitung jumlah pertukaran atau pergeseran

    // 1. Method Bubble Sort
    static void bubbleSort(int[] data) {
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Mengulang proses pengurutan
            boolean swapped = false; // Menandai apakah terjadi pertukaran

            for (int j = 0; j < n - 1 - i; j++) { // Membandingkan elemen bersebelahan
                comparison++; // Menambah jumlah perbandingan

                if (data[j] > data[j + 1]) { // Memeriksa apakah elemen kiri lebih besar
                    int temp = data[j]; // Menyimpan nilai sementara
                    data[j] = data[j + 1]; // Memindahkan elemen kanan ke kiri
                    data[j + 1] = temp; // Memindahkan nilai sementara ke kanan
                    movement++; // Menambah jumlah pertukaran
                    swapped = true; // Menandai bahwa pertukaran terjadi
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (!swapped) { // Memeriksa apakah tidak ada pertukaran
                break; // Menghentikan proses jika data sudah terurut
            } // Akhir kondisi if
        } // Akhir perulangan luar
    } // Akhir method Bubble Sort

    // 2. Method Selection Sort
    static void selectionSort(int[] data) {
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Menentukan posisi elemen terkecil
            int minIndex = i; // Menyimpan indeks nilai terkecil

            for (int j = i + 1; j < n; j++) { // Mencari nilai terkecil berikutnya
                comparison++; // Menambah jumlah perbandingan

                if (data[j] < data[minIndex]) { // Membandingkan nilai elemen
                    minIndex = j; // Memperbarui indeks nilai terkecil
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (minIndex != i) { // Memeriksa apakah posisi minimum berubah
                int temp = data[i]; // Menyimpan nilai sementara
                data[i] = data[minIndex]; // Memindahkan nilai terkecil
                data[minIndex] = temp; // Menempatkan nilai sebelumnya
                movement++; // Menambah jumlah pertukaran
            } // Akhir kondisi if
        } // Akhir perulangan luar
    } // Akhir method Selection Sort

    // 3. Method Insertion Sort
    static void insertionSort(int[] data) {
        for (int i = 1; i < data.length; i++) { // Mengulang elemen mulai indeks kedua
            int key = data[i]; // Menyimpan nilai yang akan disisipkan
            int j = i - 1; // Memeriksa elemen sebelumnya

            while (j >= 0) { // Memeriksa apakah indeks masih berada dalam array
                comparison++; // Menghitung perbandingan nilai elemen

                if (data[j] > key) { // Memeriksa apakah elemen lebih besar dari key
                    data[j + 1] = data[j]; // Menggeser elemen ke kanan
                    movement++; // Menambah jumlah pergeseran
                    j--; // Berpindah ke elemen sebelumnya
                } else { // Jika elemen tidak lebih besar dari key
                    break; // Menghentikan pergeseran
                } // Akhir kondisi if-else
            } // Akhir perulangan while

            data[j + 1] = key; // Menyisipkan key pada posisi yang tepat
        } // Akhir perulangan for
    } // Akhir method Insertion Sort

    // 4. Method untuk menampilkan array
    static void printArray(int[] data) {
        System.out.println(Arrays.toString(data)); // Menampilkan isi array
    } // Akhir method printArray

    // 5. Method utama program
    public static void main(String[] args) {
        int[] data = {1, 2, 5, 7, 9}; // Menentukan data awal

        int[] a = data.clone(); // Membuat salinan untuk Bubble Sort
        int[] b = data.clone(); // Membuat salinan untuk Selection Sort
        int[] c = data.clone(); // Membuat salinan untuk Insertion Sort

        // Menjalankan Bubble Sort
        comparison = 0; // Mengatur ulang jumlah perbandingan
        movement = 0; // Mengatur ulang jumlah pertukaran
        bubbleSort(a); // Memanggil method Bubble Sort

        System.out.print("Bubble Sort    : "); // Menampilkan nama algoritma
        printArray(a); // Menampilkan hasil pengurutan
        System.out.println("Comparison     : " + comparison); // Menampilkan jumlah perbandingan
        System.out.println("Swap           : " + movement); // Menampilkan jumlah pertukaran

        // Menjalankan Selection Sort
        comparison = 0; // Mengatur ulang jumlah perbandingan
        movement = 0; // Mengatur ulang jumlah pertukaran
        selectionSort(b); // Memanggil method Selection Sort

        System.out.print("\nSelection Sort : "); // Menampilkan nama algoritma
        printArray(b); // Menampilkan hasil pengurutan
        System.out.println("Comparison     : " + comparison); // Menampilkan jumlah perbandingan
        System.out.println("Swap           : " + movement); // Menampilkan jumlah pertukaran

        // Menjalankan Insertion Sort
        comparison = 0; // Mengatur ulang jumlah perbandingan
        movement = 0; // Mengatur ulang jumlah pergeseran
        insertionSort(c); // Memanggil method Insertion Sort

        System.out.print("\nInsertion Sort : "); // Menampilkan nama algoritma
        printArray(c); // Menampilkan hasil pengurutan
        System.out.println("Comparison     : " + comparison); // Menampilkan jumlah perbandingan
        System.out.println("Shift          : " + movement); // Menampilkan jumlah pergeseran
    } // Akhir method main
} // Akhir class SortingLab2