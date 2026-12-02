/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18; // Menentukan package modul18
import java.util.Scanner; // Mengimpor Scanner untuk membaca input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Tugas6 { // Membuat kelas Tugas6
    public static void main(String[] args) { // Awal program utama

        Scanner input = new Scanner(System.in); // Membuat objek Scanner

        int n; // Menyimpan jumlah mahasiswa

        do { // Mengulang jika jumlah mahasiswa kurang dari 10
            System.out.print("Masukkan jumlah mahasiswa (minimal 10): "); // Meminta jumlah mahasiswa
            n = input.nextInt(); // Membaca jumlah mahasiswa
        } while (n < 10); // Memastikan jumlah mahasiswa minimal 10

        String[] nim = new String[n]; // Array untuk menyimpan NIM
        String[] nama = new String[n]; // Array untuk menyimpan nama
        double[] us1 = new double[n]; // Array untuk menyimpan nilai US1
        double[] us2 = new double[n]; // Array untuk menyimpan nilai US2
        double[] uas = new double[n]; // Array untuk menyimpan nilai UAS
        double[] totalNil = new double[n]; // Array untuk menyimpan nilai total
        char[] finalNil = new char[n]; // Array untuk menyimpan nilai huruf

        for (int i = 0; i < n; i++) { // Mengulang input setiap mahasiswa

            System.out.println("\nData mahasiswa ke-" + (i + 1)); // Menampilkan nomor mahasiswa

            System.out.print("NIM  : "); // Meminta NIM
            nim[i] = input.next(); // Menyimpan NIM

            System.out.print("Nama : "); // Meminta nama
            nama[i] = input.next(); // Menyimpan nama

            System.out.print("US1  : "); // Meminta nilai US1
            us1[i] = input.nextDouble(); // Menyimpan nilai US1

            System.out.print("US2  : "); // Meminta nilai US2
            us2[i] = input.nextDouble(); // Menyimpan nilai US2

            System.out.print("UAS  : "); // Meminta nilai UAS
            uas[i] = input.nextDouble(); // Menyimpan nilai UAS

            totalNil[i] = (0.30 * us1[i]) + (0.30 * us2[i]) + (0.40 * uas[i]); // Menghitung nilai total

            if (totalNil[i] >= 80) { // Memeriksa nilai minimal 80
                finalNil[i] = 'A'; // Memberikan nilai A
            } else if (totalNil[i] >= 65) { // Memeriksa nilai minimal 65
                finalNil[i] = 'B'; // Memberikan nilai B
            } else if (totalNil[i] >= 55) { // Memeriksa nilai minimal 55
                finalNil[i] = 'C'; // Memberikan nilai C
            } else if (totalNil[i] >= 45) { // Memeriksa nilai minimal 45
                finalNil[i] = 'D'; // Memberikan nilai D
            } else { // Jika nilai kurang dari 45
                finalNil[i] = 'E'; // Memberikan nilai E
            } // Akhir penentuan nilai huruf

        } // Akhir perulangan input mahasiswa

        System.out.println("\nDAFTAR NILAI MAHASISWA TI USD"); // Menampilkan judul tabel

        System.out.printf("%-4s %-13s %-15s %6s %6s %6s %8s %7s%n", // Mengatur format tabel
                "No.", "NIM", "Nama", "US1", "US2", "UAS", "Total", "Final"); // Menampilkan kepala tabel

        for (int i = 0; i < n; i++) { // Mengulang seluruh data mahasiswa
            System.out.printf("%-4d %-13s %-15s %6.0f %6.0f %6.0f %8.2f %7c%n", // Mengatur format data
                    (i + 1), nim[i], nama[i], us1[i], us2[i], uas[i], totalNil[i], finalNil[i]); // Menampilkan data mahasiswa
        } // Akhir perulangan tampilan pertama

        for (int i = 0; i < n - 1; i++) { // Mengulang proses Bubble Sort
            for (int j = 0; j < n - 1 - i; j++) { // Membandingkan elemen yang berdekatan

                if (totalNil[j] < totalNil[j + 1]) { // Memeriksa nilai total yang lebih kecil

                    double tempTotal = totalNil[j]; // Menyimpan sementara nilai total
                    totalNil[j] = totalNil[j + 1]; // Menukar nilai total
                    totalNil[j + 1] = tempTotal; // Memindahkan nilai total sementara

                    String tempNim = nim[j]; // Menyimpan sementara NIM
                    nim[j] = nim[j + 1]; // Menukar NIM
                    nim[j + 1] = tempNim; // Memindahkan NIM sementara

                    String tempNama = nama[j]; // Menyimpan sementara nama
                    nama[j] = nama[j + 1]; // Menukar nama
                    nama[j + 1] = tempNama; // Memindahkan nama sementara

                    double tempUs1 = us1[j]; // Menyimpan sementara nilai US1
                    us1[j] = us1[j + 1]; // Menukar nilai US1
                    us1[j + 1] = tempUs1; // Memindahkan nilai US1 sementara

                    double tempUs2 = us2[j]; // Menyimpan sementara nilai US2
                    us2[j] = us2[j + 1]; // Menukar nilai US2
                    us2[j + 1] = tempUs2; // Memindahkan nilai US2 sementara

                    double tempUas = uas[j]; // Menyimpan sementara nilai UAS
                    uas[j] = uas[j + 1]; // Menukar nilai UAS
                    uas[j + 1] = tempUas; // Memindahkan nilai UAS sementara

                    char tempFinal = finalNil[j]; // Menyimpan sementara nilai huruf
                    finalNil[j] = finalNil[j + 1]; // Menukar nilai huruf
                    finalNil[j + 1] = tempFinal; // Memindahkan nilai huruf sementara

                } // Akhir kondisi pertukaran

            } // Akhir perulangan perbandingan
        } // Akhir proses Bubble Sort

        System.out.println("\nDAFTAR NILAI MAHASISWA TI USD URUT TERBAIK"); // Menampilkan judul tabel kedua

        System.out.printf("%-4s %-13s %-15s %6s %6s %6s %8s %7s%n", // Mengatur format tabel
                "No.", "NIM", "Nama", "US1", "US2", "UAS", "Total", "Final"); // Menampilkan kepala tabel

        for (int i = 0; i < n; i++) { // Mengulang seluruh data yang sudah diurutkan
            System.out.printf("%-4d %-13s %-15s %6.0f %6.0f %6.0f %8.2f %7c%n", // Mengatur format data
                    (i + 1), nim[i], nama[i], us1[i], us2[i], uas[i], totalNil[i], finalNil[i]); // Menampilkan hasil pengurutan
        } // Akhir perulangan tampilan kedua

        input.close(); // Menutup Scanner

    } // Akhir main
} // Akhir kelas
