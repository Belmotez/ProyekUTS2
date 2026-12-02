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
public class SortingLab { // Membuat kelas SortingLab
    static void bubbleSort(int[] data) { // 1. Method Bubble Sort
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Mengulang proses pengurutan
            boolean swapped = false; // Menandai pertukaran

            for (int j = 0; j < n - 1 - i; j++) { // Membandingkan elemen
                if (data[j] > data[j + 1]) { // Memeriksa urutan elemen
                    int temp = data[j]; // Menyimpan nilai sementara
                    data[j] = data[j + 1]; // Menukar nilai elemen
                    data[j + 1] = temp; // Memindahkan nilai sementara
                    swapped = true; // Menandai pertukaran terjadi
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (!swapped) break; // Berhenti jika tidak ada pertukaran
        } // Akhir perulangan luar
    } // Akhir method Bubble Sort

    static void selectionSort(int[] data) { // 2. Method  Selection Sort
        int n = data.length; // Menghitung jumlah elemen array

        for (int i = 0; i < n - 1; i++) { // Menentukan posisi pengurutan
            int minIndex = i; // Menyimpan indeks nilai terkecil

            for (int j = i + 1; j < n; j++) { // Mencari nilai terkecil
                if (data[j] < data[minIndex]) { // Membandingkan nilai
                    minIndex = j; // Memperbarui indeks terkecil
                } // Akhir kondisi if
            } // Akhir perulangan dalam

            if (minIndex != i) { // Memeriksa perubahan posisi minimum
                int temp = data[i]; // Menyimpan nilai sementara
                data[i] = data[minIndex]; // Memindahkan nilai terkecil
                data[minIndex] = temp; // Menempatkan nilai sebelumnya
            } // Akhir kondisi pertukaran
        } // Akhir perulangan luar
    } // Akhir method Selection Sort

    static void insertionSort(int[] data) { // 3. Method Insertion Sort

        for (int i = 1; i < data.length; i++) { // Mengulang elemen array
            int key = data[i]; // Menyimpan nilai yang disisipkan
            int j = i - 1; // // Memeriksa elemen sebelumnya

            while (j >= 0 && data[j] > key) { // Memeriksa nilai lebih besar
                data[j + 1] = data[j]; // Menggeser elemen ke kanan
                j--; // Berpindah ke elemen sebelumnya
            } // Akhir perulangan while

            data[j + 1] = key; // Menyisipkan nilai pada posisi tepat
        } // Akhir perulangan for
    } // Akhir method Insertion Sort

    static void printArray(int[] data) { // Method untuk menampilkan array
        System.out.println(Arrays.toString(data)); // Menampilkan isi array
    } // Akhir method printArray

    public static void main(String[] args) { // Method utama program

        int[] data = {1, 2, 5, 7, 9}; // Menentukan data awal

        int[] a = data.clone(); // Salinan untuk Bubble Sort
        int[] b = data.clone(); // Salinan untuk Selection Sort
        int[] c = data.clone(); // Salinan untuk Insertion Sort

        bubbleSort(a); // Menjalankan Bubble Sort
        selectionSort(b); // Menjalankan Selection Sort
        insertionSort(c); // Menjalankan Insertion Sort

        System.out.print("Bubble    : "); // Menampilkan nama algoritma 
        printArray(a); // Menampilkan hasil Bubble Sort

        System.out.print("Selection : "); // Menampilkan nama algoritma
        printArray(b); // Menampilkan hasil Selection Sort

        System.out.print("Insertion : "); // Menampilkan nama algoritma
        printArray(c); // Menampilkan hasil Insertion Sort
    } // Akhir method main
} // Akhir class SortingLab