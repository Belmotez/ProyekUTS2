/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul20.SearchingLab; // Menentukan package modul20.SearchingLab
import java.util.ArrayList; // Menggunakan ArrayList untuk menyimpan seluruh indeks yang ditemukan
import java.util.Arrays; // Menggunakan Arrays untuk menampilkan isi data
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SearchingLab2 { // Membuat class utama

    // Method Linear Search untuk mencari seluruh indeks target
    static ArrayList<Integer> linearSearchAll(int[] data, int target) {
        ArrayList<Integer> hasil = new ArrayList<>(); // Menyimpan indeks yang ditemukan

        for (int i = 0; i < data.length; i++) { // Memeriksa data dari awal sampai akhir
            if (data[i] == target) { // Mengecek apakah data sama dengan target
                hasil.add(i); // Menambahkan indeks ke dalam hasil
            }
        }

        return hasil; // Mengembalikan seluruh indeks yang ditemukan
    }

    // Method Binary Search untuk mencari seluruh indeks target
    static ArrayList<Integer> binarySearchAll(int[] data, int target) {
        ArrayList<Integer> hasil = new ArrayList<>(); // Menyimpan indeks yang ditemukan
        int low = 0; // Batas awal pencarian
        int high = data.length - 1; // Batas akhir pencarian
        int posisi = -1; // Menyimpan posisi target yang ditemukan

        while (low <= high) { // Mengulang selama batas pencarian masih valid
            int mid = low + (high - low) / 2; // Menghitung indeks tengah

            if (data[mid] == target) { // Mengecek apakah data tengah sama dengan target
                posisi = mid; // Menyimpan posisi target
                break; // Menghentikan pencarian setelah satu target ditemukan
            } else if (data[mid] < target) { // Jika nilai tengah lebih kecil dari target
                low = mid + 1; // Menggeser batas awal ke kanan
            } else { // Jika nilai tengah lebih besar dari target
                high = mid - 1; // Menggeser batas akhir ke kiri
            }
        }

        if (posisi != -1) { // Mengecek apakah target berhasil ditemukan
            int kiri = posisi; // Menentukan posisi awal untuk mencari duplikasi di kiri
            int kanan = posisi; // Menentukan posisi awal untuk mencari duplikasi di kanan

            while (kiri > 0 && data[kiri - 1] == target) { // Memeriksa data yang sama di sebelah kiri
                kiri--; // Bergeser satu posisi ke kiri
            }

            while (kanan < data.length - 1 && data[kanan + 1] == target) { // Memeriksa data yang sama di sebelah kanan
                kanan++; // Bergeser satu posisi ke kanan
            }

            for (int i = kiri; i <= kanan; i++) { // Mengambil seluruh indeks target
                hasil.add(i); // Menambahkan indeks ke dalam hasil
            }
        }

        return hasil; // Mengembalikan seluruh indeks yang ditemukan
    }

    // Method Interpolation Search untuk mencari seluruh indeks target
    static ArrayList<Integer> interpolationSearchAll(int[] data, int target) {
        ArrayList<Integer> hasil = new ArrayList<>(); // Menyimpan indeks yang ditemukan
        int low = 0; // Batas awal pencarian
        int high = data.length - 1; // Batas akhir pencarian
        int posisi = -1; // Menyimpan posisi target yang ditemukan

        while (low <= high && target >= data[low] && target <= data[high]) { // Memeriksa batas nilai pencarian
            if (data[low] == data[high]) { // Mengecek apakah nilai batas awal dan akhir sama
                if (data[low] == target) { // Mengecek apakah nilai tersebut sama dengan target
                    posisi = low; // Menyimpan posisi target
                }
                break; // Menghentikan pencarian
            }

            int pos = low + (int) (((long) (target - data[low]) * (high - low))
                    / (data[high] - data[low])); // Memperkirakan posisi target

            if (data[pos] == target) { // Mengecek apakah data pada posisi perkiraan sama dengan target
                posisi = pos; // Menyimpan posisi target
                break; // Menghentikan pencarian setelah satu target ditemukan
            } else if (data[pos] < target) { // Jika nilai lebih kecil dari target
                low = pos + 1; // Menggeser batas awal ke kanan
            } else { // Jika nilai lebih besar dari target
                high = pos - 1; // Menggeser batas akhir ke kiri
            }
        }

        if (posisi != -1) { // Mengecek apakah target berhasil ditemukan
            int kiri = posisi; // Menentukan posisi awal untuk mencari duplikasi di kiri
            int kanan = posisi; // Menentukan posisi awal untuk mencari duplikasi di kanan

            while (kiri > 0 && data[kiri - 1] == target) { // Memeriksa data yang sama di sebelah kiri
                kiri--; // Bergeser satu posisi ke kiri
            }

            while (kanan < data.length - 1 && data[kanan + 1] == target) { // Memeriksa data yang sama di sebelah kanan
                kanan++; // Bergeser satu posisi ke kanan
            }

            for (int i = kiri; i <= kanan; i++) { // Mengambil seluruh indeks target
                hasil.add(i); // Menambahkan indeks ke dalam hasil
            }
        }

        return hasil; // Mengembalikan seluruh indeks yang ditemukan
    }

    // Method utama untuk menjalankan program
    public static void main(String[] args) {
        int[] data = {10, 20, 20, 20, 30, 40, 50}; // Membuat data yang memiliki nilai duplikasi
        int target = 20; // Menentukan nilai yang akan dicari

        System.out.println("Data: " + Arrays.toString(data)); // Menampilkan seluruh data
        System.out.println("Target: " + target); // Menampilkan nilai target

        System.out.println("Linear Search: " + linearSearchAll(data, target)); // Menampilkan seluruh indeks dari Linear Search
        System.out.println("Binary Search: " + binarySearchAll(data, target)); // Menampilkan seluruh indeks dari Binary Search
        System.out.println("Interpolation Search: " + interpolationSearchAll(data, target)); // Menampilkan seluruh indeks dari Interpolation Search
    }
}