/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul11; // Menentukan package modul11

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class PrintRelation { // Mendefinisikan class PrintRelation
    public static void main(String[] args) { // Method utama untuk menjalankan program
        int a = 7 * 3 + 6 / 2 - 5; // Menghitung nilai a bertipe interger
        int b = 21 - 8 + a % 3 * 11; // Menghitung nilai b bertipe interger
        if(a < b) { // Mengecek apakah a lebih kecil dari b
            System.out.println("A is less than B"); } // Menampilkan bahwa a lebih kecil dari b
        if(a == b) { // Mengecek apakah a sama dengan b
            System.out.println("A is equal to B"); } // Menampilkan bahwa a sama dengan b
        if(a > b) { // Mengecek apakah a lebih besar dari b
            System.out.println("A is greater than B"); } // Menampilkan bahwa a lebih besar b
    } // Mengakhiri method main
} // Mengakhiri class PrintRelation
