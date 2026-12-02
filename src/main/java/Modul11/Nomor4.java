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
public class Nomor4 { // Mendefinisikan class Nomor4
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("Masukkan jumlah barang : "); // Meminta pengguna memasukkan jumlahBarang
        int jumlahBarang = input.nextInt(); // Menyimpan jumlah barang ke variabel jumlahBarang
        double hargaBarang = 100000; // Menentukan harga setiap barang sebesar Rp100.000
        double totalHarga = jumlahBarang * hargaBarang; // Menghitung total harga pembelian
        double discount; // Mendeklarasikan variabel untuk menyimpan discount
        if (totalHarga >= 1000000){ // Mengecek apakah total pembelian minimal Rp1.000.000
            discount = totalHarga * 0.10; // Menghitung discount sebesar 10 persen
        } else { // Jika total pembelian kurang dari Rp1.000.000
            discount = 0; // Memberikan discount sebesar 0
        } // Mengakhiri percabangan if-else
        System.out.println("Total harga = Rp" + totalHarga); // Menampilkan total harga pembelian
        System.out.println("Discount = Rp" + discount); // Menampilkan jumlah discount
    } // Mengakhiri method main
} // Mengakhiri class Nomor4
