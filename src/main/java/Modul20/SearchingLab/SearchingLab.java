/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul20.SearchingLab; // Menentukan package modul20.SearchingLab
import java.util.Arrays; // Menggunakan Arrays untuk menampilkan data
import java.util.Scanner; // Menggunakan Scanner untuk input pengguna
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SearchingLab { // Membuat class utama

    static int jumlahLinear = 0; // Menyimpan perbandingan Linear Search
    static int jumlahBinary = 0; // Menyimpan perbandingan Binary Search
    static int jumlahInterpolation = 0; // Menyimpan perbandingan Interpolation Search

    // 1. Method Bubble Sort untuk mengurutkan data
    static void bubbleSort(int[] data) {
        int n = data.length; // Menghitung jumlah data

        for (int i = 0; i < n - 1; i++) { // Perulangan dari awal
            for (int j = 0; j < n - 1 - i; j++) { // Membandingkan data berdekatan
                if (data[j] > data[j + 1]) { // Memeriksa apakah data perlu ditukar
                    int sementara = data[j]; // Menyimpan nilai sementara
                    data[j] = data[j + 1]; // Memindahkan nilai yang lebih kecil
                    data[j + 1] = sementara; // Menempatkan nilai sebelumnya
                }
            }
        }
    }

    // 2. Method Linear Search
    static int linearSearch(int[] data, int target) {
        jumlahLinear = 0; // Mengatur ulang jumlah perbandingan

        for (int i = 0; i < data.length; i++) { // Memeriksa data satu per satu
            jumlahLinear++; // Menghitung satu data yang diperiksa

            if (data[i] == target) { // Membandingkan data dengan target
                return i; // Mengembalikan indeks jika ditemukan
            }
        }

        return -1; // Mengembalikan -1 jika tidak ditemukan
    }

    // 3. Method Binary Search
    static int binarySearch(int[] data, int target) {
        jumlahBinary = 0; // Mengatur ulang jumlah perbandingan

        int left = 0; // Menentukan batas awal pencarian
        int right = data.length - 1; // Menentukan batas akhir pencarian

        while (left <= right) { // Mengulang selama batas pencarian tersedia
            int mid = left + (right - left) / 2; // Menghitung indeks tengah
            jumlahBinary++; // Menghitung data tengah yang diperiksa

            if (data[mid] == target) { // Memeriksa apakah target ditemukan
                return mid; // Mengembalikan indeks jika ditemukan
            }

            if (data[mid] < target) { // Jika nilai tengah lebih kecil
                left = mid + 1; // Pindah ke bagian kanan
            } else { // Jika nilai tengah lebih besar
                right = mid - 1; // Pindah ke bagian kiri
            }
        }

        return -1; // Mengembalikan -1 jika tidak ditemukan
    }

    // 4. Method Interpolation Search
    static int interpolationSearch(int[] data, int target) {
        jumlahInterpolation = 0; // Mengatur ulang jumlah perbandingan

        int low = 0; // Menentukan batas awal pencarian
        int high = data.length - 1; // Menentukan batas akhir pencarian

        while (low <= high && target >= data[low]
                && target <= data[high]) { // Memeriksa batas pencarian

            if (data[low] == data[high]) { // Memeriksa apakah nilai batas sama
                jumlahInterpolation++; // Menghitung satu pemeriksaan nilai batas

                if (data[low] == target) { // Membandingkan nilai batas dengan target
                    return low; // Mengembalikan indeks jika ditemukan
                } else { // Jika target tidak sama
                    return -1; // Mengembalikan -1
                }
            }

            // Menghitung perkiraan posisi target
            int pos = low + (int) (((long) (target - data[low])
                    * (high - low)) / (data[high] - data[low]));

            jumlahInterpolation++; // Menghitung data pada posisi perkiraan

            if (data[pos] == target) { // Memeriksa apakah target ditemukan
                return pos; // Mengembalikan indeks jika ditemukan
            }

            if (data[pos] < target) { // Jika nilai lebih kecil dari target
                low = pos + 1; // Memindahkan batas awal ke kanan
            } else { // Jika nilai lebih besar dari target
                high = pos - 1; // Memindahkan batas akhir ke kiri
            }
        }

        return -1; // Mengembalikan -1 jika tidak ditemukan
    }

    // 5. Method utama program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Membuat Scanner untuk input

        int[] dataKu = {42, 15, 78, 23, 56, 91, 34, 67, 10, 85};
        // Menyimpan data awal yang belum terurut

        int[] dataUrut = dataKu.clone(); // Membuat salinan data awal

        bubbleSort(dataUrut); // Mengurutkan salinan data

        System.out.println("=== PROGRAM SEARCHING DASAR ===");
        // Menampilkan judul program

        System.out.println("Data awal: " + Arrays.toString(dataKu));
        // Menampilkan data yang belum terurut

        System.out.println("Data terurut: " + Arrays.toString(dataUrut));
        // Menampilkan data setelah diurutkan

        System.out.print("Masukkan angka yang ingin dicari: ");
        // Meminta pengguna memasukkan angka

        int target = input.nextInt(); // Menyimpan angka yang dicari

        // Menjalankan ketiga algoritma pencarian
        int hasilLinear = linearSearch(dataKu, target);
        int hasilBinary = binarySearch(dataUrut, target);
        int hasilInterpolation = interpolationSearch(dataUrut, target);

        System.out.println("\n=== HASIL PENCARIAN ===");
        // Menampilkan bagian hasil pencarian

        System.out.println("Target: " + target);
        // Menampilkan angka yang dicari

        System.out.println("\nLinear Search:");
        System.out.println("Indeks: " + hasilLinear);
        System.out.println("Jumlah perbandingan: " + jumlahLinear);

        System.out.println("\nBinary Search:");
        System.out.println("Indeks: " + hasilBinary);
        System.out.println("Jumlah perbandingan: " + jumlahBinary);

        System.out.println("\nInterpolation Search:");
        System.out.println("Indeks: " + hasilInterpolation);
        System.out.println("Jumlah perbandingan: " + jumlahInterpolation);

        // Menampilkan keterangan hasil pencarian
        if (hasilLinear == -1) {
            System.out.println("\nData tidak ditemukan.");
        } else {
            System.out.println("\nData berhasil ditemukan.");
        }

        input.close(); // Menutup Scanner
    }
}