/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16; // Menentukan package modul16
import java .util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class PaketStatistikaUsia { // Mendefinisikan class PaketStatistikaUsia
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int jumlah = 0; // Menyimpan jumlah penduduk
        int pilihan; // Menyimpan pilihan menu
        double total = 0; // Menyimpan total seluruh usia
        double totalKuadrat = 0; // Menyimpan total kuadrat usia
        int kelompok1 = 0; // Menyimpan jumlah usia 0-20
        int kelompok2 = 0; // Menyimpan jumlah usia 21-40
        int kelompok3 = 0; // Menyimpan jumlah usia 41-60
        int kelompok4 = 0; // Menyimpan jumlah usia 61-80
        int kelompok5 = 0; // Menyimpan jumlah usia 81-100
        do { // Memulai perulangan menu
            System.out.println("\n=== PAKET STATISTIK USIA ==="); // Menampilkan judul
            System.out.println("1. Memasukkan data usia"); // Menu input usia
            System.out.println("2. Rata-rata"); // Menu rata-rata
            System.out.println("3. Deviasi standar"); // Menu deviasi standar
            System.out.println("4. Diagram batang"); // Menu diagram batang
            System.out.println("5. Keluar"); // Menu keluar
            System.out.print("Pilih menu : "); // Meminta pilihan
            pilihan = input.nextInt(); // Membaca pilihan
            switch (pilihan) { // Memeriksa pilihan menu
                case 1 : // Awal case 1
                    System.out.print("Jumlah penduduk : "); // Meminta jumlah penduduk
                    jumlah = input.nextInt(); // Membaca jumlah penduduk
                    if (jumlah < 1 || jumlah > 1000) { // Memeriksa jumlah data
                        System.out.println("Jumlah tidak valid!"); // Pesan kesalahan
                        jumlah = 0; // Mengosongkan jumlah
                        break; // Menghentikan case
                    } // Mengakhiri pemeriksaan jumlah data
                    total = 0; // Mengatur ulang total usia
                    totalKuadrat = 0; // Mengatur ulang total kuadrat
                    kelompok1 = 0; // Mengatur ulang kelompok 0-20
                    kelompok2 = 0; // Mengatur ulang kelompok 21-40
                    kelompok3 = 0; // Mengatur ulang kelompok 41-60
                    kelompok4 = 0; // Mengatur ulang kelompok 61-80
                    kelompok5 = 0; // Mengatur ulang kelompok 81-100
                    for (int i = 1; i <= jumlah; i++) { // Mengulang input usia
                        int usia; // Menyimpan usia warga
                        do { // Mengulang jika usia tidak valid
                            System.out.print("Usia warga " + i + " : "); // Meminta usia warga
                            usia = input.nextInt(); // Membaca usia warga

                            if (usia < 0 || usia > 100) { // Memeriksa batas usia
                                System.out.println("Usia harus 0 sampai 100!"); // Menampilkan peringatan
                            } // Mengakhiri Pemeriksaan batas usia
                        } while (usia < 0 || usia > 100); // Mengulang selama usia tidak valid
                        total += usia; // Menjumlahkan seluruh usia
                        totalKuadrat += usia * usia; // Menghitung kuadrat usia
                        if (usia <= 20) { // Memeriksa usia 0-20
                            kelompok1++; // Menambah jumlah kelompok pertama
                        } else if (usia <= 40) { // Memeriksa usia 21-40
                            kelompok2++; // Menambah jumlah kelompok kedua
                        } else if (usia <= 60) { // Memeriksa usia 41-60
                            kelompok3++; // Menambah jumlah kelompok ketiga
                        } else if (usia <= 80) { // Memeriksa usia 61-80
                            kelompok4++; // Menambah jumlah kelompok keempat
                        } else { // Memeriksa usia 81-100
                            kelompok5++; // Menambah jumlah kelompok kelima
                        } // Mengakhiri pemeriksaan usia
                    } // Mengakhiri perulangan input usia
                    System.out.println("Data usia berhasil dimasukkan."); // Menampilkan pesan berhasil
                    break; // Mengakhiri menu 1
                case 2: // Menjalankan menu rata-rata
                    if (jumlah == 0) { // Memeriksa ketersediaan data
                        System.out.println("Masukkan data usia terlebih dahulu."); // Menampilkan peringatan
                        break; // Mengakhiri menu 2
                    } // Mengakhiri pemeriksaan ketersediaan data
                    double rataRata = total / jumlah; // Menghitung rata-rata usia
                    System.out.printf("Rata-rata usia: %.2f%n", rataRata); // Menampilkan rata-rata dua desimal
                    break; // Mengakhiri menu 2
                case 3: // Menjalankan menu deviasi standar
                    if (jumlah == 0) { // Memeriksa ketersediaan data
                        System.out.println("Masukkan data usia terlebih dahulu."); // Menampilkan peringatan
                        break; // Mengakhiri menu 3
                    } // Mengakhiri pemeriksaan ketersediaan data
                    double rata = total / jumlah; // Menghitung rata-rata usia
                    double deviasi = Math.sqrt((totalKuadrat / jumlah) - (rata * rata)); // Menghitung deviasi standar
                    System.out.printf("Deviasi standar: %.2f%n", deviasi); // Menampilkan deviasi dua desimal
                    break; // Mengakhiri menu 3
                case 4: // Menjalankan menu diagram batang
                    if (jumlah == 0) { // Memeriksa ketersediaan data
                        System.out.println("Masukkan data usia terlebih dahulu."); // Menampilkan peringatan
                        break; // Mengakhiri menu 4
                    } // Mengakhiri pemeriksaan ketersediaan data
                    System.out.println("\nDistribusi Usia:"); // Menampilkan judul diagram
                    for (int i = 1; i <= 5; i++) { // Mengulang lima kelompok usia
                        int banyak = 0; // Menyimpan jumlah setiap kelompok
                        if (i == 1) { // Memeriksa kelompok pertama
                            System.out.print("0 - 20   : "); // Menampilkan rentang usia
                            banyak = kelompok1; // Mengambil jumlah kelompok pertama
                        } else if (i == 2) { // Memeriksa kelompok kedua
                            System.out.print("21 - 40  : "); // Menampilkan rentang usia
                            banyak = kelompok2; // Mengambil jumlah kelompok kedua
                        } else if (i == 3) { // Memeriksa kelompok ketiga
                            System.out.print("41 - 60  : "); // Menampilkan rentang usia
                            banyak = kelompok3; // Mengambil jumlah kelompok ketiga
                        } else if (i == 4) { // Memeriksa kelompok keempat
                            System.out.print("61 - 80  : "); // Menampilkan rentang usia
                            banyak = kelompok4; // Mengambil jumlah kelompok keempat
                        } else { // Memeriksa kelompok kelima
                            System.out.print("81 - 100 : "); // Menampilkan rentang usia
                            banyak = kelompok5; // Mengambil jumlah kelompok kelima
                        } // Mengakhiri pemeriksaan kelompok
                        for (int j = 1; j <= banyak; j++) { // Mengulang sesuai jumlah penduduk
                            System.out.print("*"); // Menampilkan simbol bintang
                        } // Mengakhiri perulangan sesuai jumlah penduduk
                        System.out.println(); // Pindah ke baris berikutnya
                    } // Mengakhiri perulangan jumlah setiap kelompok
                    break; // Mengakhiri menu 4
                case 5: // Menjalankan menu keluar
                    System.out.println("Program selesai. Terima kasih!"); // Menampilkan pesan keluar
                    break; // Mengakhiri menu 5
                default: // Menangani pilihan yang salah
                    System.out.println("Pilihan menu tidak tersedia."); // Menampilkan pesan kesalahan
            } // Mengakhiri pemeriksaan pilihan menu
        } while (pilihan != 5); // Mengulang selama pilihan bukan 5
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class PaketStatistikaUsia