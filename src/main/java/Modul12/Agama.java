/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12; // Menentukan package modul12
import java.util.Scanner; // Mengimpor Scanner untuk menerima input
/**
 *
 * @author Abel Haziel Marmisael 265314031
 */
public class Agama { // Mendefinisikan class Agama
    enum PilihanAgama { // Membuat enum Pilihan agama
        HINDU, // Pilihan agama Hindu
        BUDHA, // Pilihan agama Budha
        YAHUDI, // Pilihan agama Yahudi
        KATOLIK, // Pilihan agama Katolik
        KRISTEN, // Pilihan agama Kristen
        ISLAM, // Pilihan agama Islam
    } // Mengakhiri enum
    public static void main(String[] args) { // Method utama untuk menjalankan program
        Scanner input = new Scanner(System.in); // Membuat objek Scanner untuk membaca input
        int pilihan; // Menyimpan pilihan pengguna
        PilihanAgama agama; // Menyimpan agama yang dipilih
        System.out.println("===PILIHAN AGAMA==="); // Menampilkan judul pilihan agama
        System.out.println("1.Hindu"); // Menampilkan pilihan Hindu
        System.out.println("2.Budha"); // Menampilkan pilihan Budha
        System.out.println("3.Yahudi"); // Menampilkan pilihan Yahudi
        System.out.println("4.Katolik"); // Menampilkan pilihan Katolik
        System.out.println("5.Kristen"); // Menampilkan pilihan Kristen
        System.out.println("6.Islam"); // Menampilkan pilihan Islam
        System.out.println("Masukkan pilihan (1-6) : "); // Meminta pilihan (1-6)
        pilihan = input.nextInt(); // Membaca pilihan (1-6)
        switch (pilihan) { // Menentukan agama
            case 1 : // Pilihan Hindu
                agama = PilihanAgama.HINDU; // Menyimpan Hindu
                break; // Menghentikan switch
            case 2 : // Pilihan Budha
                agama = PilihanAgama.BUDHA; // Menyimpan Budha
                break; // Menghentikan switch
            case 3 : // Pilihan Yahudi
                agama = PilihanAgama.YAHUDI; // Menyimpan Yahudi
                break; // Menghentikan switch
            case 4 : // Pilihan Katolik
                agama = PilihanAgama.KATOLIK; // Menyimpan Katolik
                break; // Menghentikan switch
            case 5 : // Pilihan Kristen
                agama = PilihanAgama.KRISTEN; // Menyimpan Kristen
                break; // Menghentikan switch
            case 6 : // Pilihan Islam
                agama = PilihanAgama.ISLAM; // Menyimpan Islam
                break; // Menghentikan switch
            default: // Jika pilihan tidak valid
                System.out.println("Pilihan tidak valid"); // Menampilkan pilihan tidak valid
                return; // Mengakhiri program
            } // Mengakhiri case 1 sampai 6
            switch (agama) { // Menentukan kitab suci dan nabi
                case HINDU: // Jika agama Hindu
                    System.out.println("Agama : Hindu"); // Menampilkan agama
                    System.out.println("Kitab Suci : Veda"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : - "); // Menampilkan Nabi
                    break; // Menghentikan switch
                case BUDHA: // Jika agama Budha
                    System.out.println("Agama : Budha"); // Menampilkan agama
                    System.out.println("Kitab Suci : Tripitaka"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : Sidarta Gautama"); // Menampilkan Nabi
                    break; // Menghentikan switch
                case YAHUDI: // Jika agama Yahudi
                    System.out.println("Agama : Yahudi"); // Menampilkan agama
                    System.out.println("Kitab Suci : Taurat"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : Musa"); // Menampilkan Nabi
                    break; // Menghentikan switch
                case KATOLIK: // Jika agama Katolik
                    System.out.println("Agama : Katolik"); // Menampilkan agama
                    System.out.println("Kitab Suci : Injil"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : Yesus"); // Menampilkan Nabi
                    break; // Menghentikan switch
                case KRISTEN: // Jika agama Kristen
                    System.out.println("Agama : Kristen"); // Menampilkan agama
                    System.out.println("Kitab Suci : Injil"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : Yesus"); // Menampilkan Nabi
                    break; // Menghentikan switch
                case ISLAM: // Jika agama Islam
                    System.out.println("Agama : Islam"); // Menampilkan agama
                    System.out.println("Kitab Suci : Alquran"); // Menampilkan Kitab Suci
                    System.out.println("Nabi : Muhamad"); // Menampilkan Nabi
                    break; // Menghentikan switch
        } // Menghentikan switch (pilihan)
    } // Mengakhiri method main
} // Mengakhiri class Agama
