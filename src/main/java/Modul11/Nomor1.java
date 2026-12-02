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
public class Nomor1 { // Mendefinisikan class Nomor1
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        System.out.println("Masukkan Bilangan"); // Menampilkan perintah untuk memasukkan bilangan
        int bilangan = input.nextInt(); // Menyimpan bilangan yang dimasukkan ke variabel bilangan
        if (bilangan % 2 == 0) { // Mengecek apakah bilangan habis dibagi 2
            System.out.println("Bilangan Genap"); // Menampilkan bahwa bilangan adalah genap
        } else { // Jika kondisi bilangan genap tidak terpenuhi
            System.out.println("Bilangan Ganjil"); // Menampilkan bahwa bilangan adalah ganjil
        } // Mengakhiri percabangan if-else
    } // Mengakhiri method main
} // Mengakhiri class Nomor1
