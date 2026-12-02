/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17; // Menentukan package modul17
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class LuasSegitiga { // Mendefinisikan class LuasSegitiga
    static Scanner input = new Scanner (System.in); // Membuat objek Scanner untuk membaca input
    
    static int x1, y1, x2, y2, x3, y3; // Menyimpan koordinat tiga titik
    
    static void bacaTitik() { // Method membaca koordinat titik
        System.out.println("Titik 1"); // Menampilkan titik pertama 
        System.out.print("Masukkan x : "); // Meminta koordinat x
        x1 = input.nextInt(); // Membaca nilai x1
        System.out.print("Masukkan y : "); // Meminta koordinat y
        y1 = input.nextInt(); // Membaca nilai y1
        
        System.out.println("Titik 2"); // Menampilkan titik kedua
        System.out.print("Masukkan x : "); // Meminta koordinat x
        x2 = input.nextInt(); // Membaca nilai x2
        System.out.print("Masukkan y : "); // Meminta koordinat y
        y2 = input.nextInt();// Membaca nilai y2
        
        System.out.println("Titik 3"); // Menampilkan titik ketiga
        System.out.print("Masukkan x : "); // Meminta koordinat x
        x3 = input.nextInt(); // Membaca nilai x3
        System.out.print("Masukkan y : "); // Meminta koordinat y
        y3 = input.nextInt(); // Membaca nilai y3
    }
    static double hitungJarak (int x1, int y1, int x2, int y2) { // Method menghitung jarak
        return Math.sqrt (Math.pow (x2 - x1, 2) + Math.pow (y2 - y1, 2)); // Menghitung jarak dua titik
    }
    static double hitungKeliling (double a, double b, double c) { // Method menghitung keliling
        return a + b + c; // Menjumlahkan ketiga sisi
    } // Mengakhiri method menghitung keliling
    static void hitungLuas() { // Method menghitung luas segitiga
        double a = hitungJarak(x1, y1, x2, y2); // Menghitung sisi A
        double b = hitungJarak(x2, y2, x3, y3); // Menghitung sisi B
        double c = hitungJarak (x3, y3, x1, y1); // Menghitung sisi C
        
        double keliling = hitungKeliling (a, b, c); // Menghitung keliling
        double s = keliling / 2; // Menghitung setengah keliling
        
        double luas = Math.sqrt (s * (s - a) * (s - b) * (s - c)); // Menghitung luas dengan rumus Heron
        
        System.out.printf("Sisi             : %.2f%n", a); // Menampilkan sisi A
        System.out.printf("Sisi             : %.2f%n", b); // Menampilkan sisi B
        System.out.printf("Sisi             : %.2f%n", c); // Menampilkan sisi C
        
        System.out.printf("Keliling         : %.2f%n", keliling); // Menampilkan keliling
        System.out.printf("Luas Segitiga    : %.2f%n", luas); // Menampilkan luas
    } // Mengakhiri method menghitung luas segitiga 
    public static void main(String[] args) { // Method utama untuk menjalankan program
        bacaTitik(); // Memanggil method bacaTitik
        hitungLuas(); // Memanggil method hitungLuas
        input.close(); // Menutup Scanner
    } // Mengakhiri method main
} // Mengakhiri class LuasSegitiga