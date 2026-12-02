/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11; // Menentukan package modul11

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class MyClass1 { // Mendefinisikan class MyClass1
    public static void main(String[] args) { // Method utama untuk menjalankan program
        boolean a, b, c; // Membuat variabel a, b, dan c
        a = b = c = true; // Memberikan nilai true pada a, b, dan c
        
        if( !a || ( b && c ) ) { // Mengecek kondisi if
            System.out.println("If executed"); // Menampilkan pesan jika kondisi benar
        } else { // Menjalankan bagian else jika kondisi salah
            System.out.println("else executed"); } // Menampilkan pesan jika kondisi salah
    } // Mengakhiri method main
} // Mengakhiri class MyClass1
