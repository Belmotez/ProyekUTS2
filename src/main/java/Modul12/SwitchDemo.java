/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12; // Menentukan package modul12

/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class SwitchDemo { // Mendefinisikan class SwitchDemo
    public static void main(String[] args) { // Method utama untuk menjalankan program
        int month = 8; // Deklarasi variabel monthString untuk menyimpan nama bulan
        String monthString; // Percabangan switch untuk menentukan nama bulan
        switch (month) { // Menentukan nama bulan
            case 1: monthString = "January"; // Bulan January
            break; // Menghentikan switch
            case 2: monthString = "February"; // Bulan February
            break; // Menghentikan switch
            case 3: monthString = "March"; // Bulan March
            break; // Menghentikan switch
            case 4: monthString = "April"; // Bulan April
            break; // Menghentikan switch
            case 5: monthString = "May"; // Bulan May
            break; // Menghentikan switch
            case 6: monthString = "June"; // Bulan June
            break; // Menghentikan switch
            case 7: monthString = "July"; // Bulan July
            break; // Menghentikan switch
            case 8: monthString = "August"; // Bulan August
            break; // Menghentikan switch
            case 9: monthString = "September"; // Bulan September
            break; // Menghentikan switch
            case 10: monthString = "October"; // Bulan October
            break; // Menghentikan switch
            case 11: monthString = "November"; // Bulan November
            break; // Menghentikan switch
            case 12: monthString = "December"; // Bulan December
            break; // Menghentikan switch
            default: monthString = "Invalid month"; // Bulan tidak valid
            break; // Menghentikan switch
        } // Mengakhiri switch (month)
        System.out.println(monthString); // Menampilkan nama bulan
    } // Mengakhiri method main
} // Mengakhiri class SwitchDemo
