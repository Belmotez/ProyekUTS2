/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11; // Menentukan package modul11

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Animals { // Mendefinisikan class Animals
    public static void main(String[] args) { // Method utama untuk menjalankan program
        boolean rabbit = true; // Menentukan nilai rabbit
        boolean donkey = false; // Menentukan nilai donkey
        boolean leporidae = true; // Menentukan nilai leporidae
        
        if (rabbit & donkey | donkey & leporidae | donkey) // Mengecek kondisi untuk menampilkan DOG
            System.out.print("DOG "); // Menampilkan DOG jika kondisi benar
        if (rabbit & donkey | donkey & leporidae | donkey | rabbit) // Mengecek kondisi untuk menampilkan CAT
            System.out.println("CAT "); // Menampilkan CAT jika kondisi benar
    } // Mengakhiri method main
} // Mengakhiri class Animals
