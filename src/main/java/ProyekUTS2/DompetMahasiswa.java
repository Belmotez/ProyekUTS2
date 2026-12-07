/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyekUTS2;
import java.util.*; // Membuat kelas scanner supaya program bisa mengambi input

/**
 *
 * @author Kelompok 7
 */
public class DompetMahasiswa {
    // Deklarasi variabel global supaya bisa dipakai oleh semua method
    static Scanner sc = new Scanner(System.in); 
    static final int maxData = 100; // berfungsi untuk menentukan kapasitas maksimal array yg bersifat final (tidak dapat diubah lagi)
    static String[] jenisTransaksi = new String[maxData]; 
    static String[] kategoriTransaksi = new String[maxData];
    static int[] nominalTransaksi = new int[maxData];
    static int jumlahTransaksi = 0;
    static int saldo = 0;
    static String lainnya, kebLainnya;
    static String Nama;
    
    public static void main(String[] args) { // Method utama dari program dompet mahasiswa
        
        // Mencetak header
        System.out.println("==========================================");
        System.out.println("          DOMPET MAHASISWA");
        System.out.println("     Sistem Pengelolaan Keuangan");
        System.out.println("==========================================");
        
        // Ucapan selamat datang dari program
        System.out.println("Haloo sobatt, selamat datang di dompet mahasiswa:)");
        System.out.print("Masukkin nama kamu : "); // Meminta pengguna buat masukkin nama
        Nama = sc.next().toUpperCase(); // Input nama pengguna ke variabel nama
        
        // Input saldo awal saat program dijalankan
        System.out.print("Masukkan Saldo Awalmu (Rp) : ");
        saldo = sc.nextInt(); // Input saldo awal ke dalam variabel saldo

        int menu; // deklarasi variabel menu
        do {
            // membuat garis batas
            // Arti \n : membuat baris baru untuk menampilkan teks
            System.out.println("\n------------------------------------------");
            
            // menampilkan informasi saldo awal
            System.out.println("Saldomu Saat Ini : Rp " + saldo);
            
            // Meminta pengguna untuk memilih menu 
            System.out.println("Silakan memilih menu berikut:");
            System.out.println("1. Atur Keuangan (untuk mengubah besar saldo)");
            System.out.println("2. Catat Pemasukan");
            System.out.println("3. Catat Pengeluaran");
            System.out.println("4. Evaluasi Keuangan");
            System.out.println("5. Riwayat Transaksi");
            System.out.println("6. Keluar");

            System.out.print("Menu : ");
            menu = sc.nextInt(); // Input menu yg dipilih pengguna ke variabel menu

             //percabangan dan pemanggilan method sesuai kategori yang dipilih
            switch (menu) {
                case 1:
                    aturKeuangan();
                    break;
                case 2:
                    catatPemasukan();
                    break;
                case 3:
                    catatPengeluaran();
                    break;
                case 4:
                    evaluasiKeuangan();
                    break;
                case 5:
                    riwayatTransaksi();
                    break;
                case 6:
                    keluar();
                    break;
                 // Tampilan teks yg akan muncul jika angka yg diinput bukan angka 1-6
                default:
                    System.out.println("Pilihanmu tidak valid, pilih angka 1-6 yahh....");
            }
        } while (menu != 6); // program ini akan terus berjalan selama menu yg dipilih bukan 6
        
    }
    // Method yang berfungsi untuk mengubah saldo
    static void aturKeuangan(){ // Method untuk menu pertama
        System.out.println("\nATUR KEUANGAN"); // Enter(\n) lalu mencetak judul
        System.out.println("Saldomuu saat ini : Rp " + saldo); // Menampilkan informasi saldo
        System.out.print("Masukkan nominal saldo baru (Rp) : "); // meminta pengguna masukkin saldo yg baru
        int saldoBaru = sc.nextInt(); // Input saldo yg baru ke variabel saldoBaru
        
        // Pengecekkan kondisi
        if (saldoBaru < 0) {
            System.out.println("Hai sobatt, jadi saldo yang dimasukkan tidak boleh kurang dari 0 yah:).");
            
        } else{
            saldo = saldoBaru; // memperbarui saldo awal
            System.out.println("yeayyy berhasil! Saldomu sudah diperbarui menjadi Rp " + saldo);
        }

    
    } // Method untuk mencatat pemasukkan
    static void catatPemasukan() {
        System.out.println("\nCATAT PEMASUKAN"); // Enter lalu mecetak judul method yg ke2
        
        if (jumlahTransaksi >= maxData) {
        System.out.println("Penyimpanan transaksimu sudah penuh!");
        return; // Keluar dari method jika kondisi terjadi
        }
        // Meminta user untuk memilih kategori pemasukan
        System.out.println("Pilih Kategori Pemasukan:");
        System.out.println("1. Uang Bulanan");
        System.out.println("2. Tambahan Orang Tua");
        System.out.println("3. Lainnya");
        System.out.print("Pilih kategori (1-3) : ");
        int pilihKategori = sc.nextInt(); // input kategori yang dipilih ke variabel pilihKategori

        String kategori;
        switch (pilihKategori) {
            case 1:
                kategori = "Uang Bulanan";
                break;
            case 2:
                kategori = "Tambahan Orang Tua";
                break;
            case 3:
                kategori = "Lainnya ";
                System.out.print("Lainnya : ");
                lainnya = sc.next().toUpperCase(); // input jenis pemasukan jika tidak ada pilihan di menu
                break;
            default:
                System.out.println("Kategori tidak valid! Transaksimu gagal");
                return; // Keluar dari method jika kategori bukan dari 1-3
        }
        System.out.print("Masukkan nominal pemasukan (Rp) : "); // meminta user untuk memasukkan nominal pemasukan
        int nominal = sc.nextInt(); // Input nominal pemasukan ke variabek nominal

        if (nominal <= 0) {
            System.out.println("Gagal! Nominal harus lebih dari 0...");

        } else {   
            saldo = saldo + nominal; // saldo lama ditambah dengan nominal pemasukan yg baru
            jenisTransaksi[jumlahTransaksi] = "Pemasukan"; // untuk menandai bahwa transaksi berjenis uang masuk
            // Salah satu kondisi akan di cetak di bagian riwayat transaksi 
            if (pilihKategori == 3){ // Jika memilih lainnya
                kategoriTransaksi[jumlahTransaksi] = lainnya; 
            } else{ //
                kategoriTransaksi[jumlahTransaksi] = kategori;
            }
            // Mengisi nominal kedalam array nominalTransaksi
            nominalTransaksi[jumlahTransaksi] = nominal;
            jumlahTransaksi++; // berpindah ke elemen berikutnya

            System.out.println("Pemasukan berhasil dicatat! Saldomu sekarang: Rp " + saldo); // informasi saldo
        }
        

    }
    static void catatPengeluaran() {
        System.out.println("\nCATAT PENGELUARAN"); // Enter (\n) lalu cetak judul

        // Cek apakah kapasitas array (100 data) sudah penuh
        if (jumlahTransaksi >= maxData) {
            System.out.println("Waduhh, penyimpanan transaksimu penuh!");
            return; // Jika penuh, maka keluar dari method
    }
        // Meminta user memilih kategori pengeluaran
        System.out.println("Pilih Kategori Pengeluaran:");
        System.out.println("1. Makan");
        System.out.println("2. Transportasi");
        System.out.println("3. Kebutuhan Kuliah");
        System.out.println("4. Kebutuhan Lainnya");
        System.out.print("Pilih kategori (1-4) : ");
        int pilihKategori = sc.nextInt(); // input kategori yg dipilih ke variabel pilihKategori

        String kategori; // deklarasi variabel kategori
        switch (pilihKategori) {
            case 1:
                kategori = "Makan";
                break;
            case 2:
                kategori = "Transportasi";
                break;
            case 3:
                kategori = "Kebutuhan Kuliah";
                break;
            case 4:
                kategori = "Kebutuhan Lainnya";
                System.out.print("kebutuhan lainnya : ");
                kebLainnya = sc.next(); // Input nama kategori jika bukan termasuk kategori 1-3
                break;
            default:
                System.out.println("Kategori tidak valid! Transaksi gagal!");
                return; // Keluar dari method secara paksa jika kategori tidak termasuk 1-4
        }
        System.out.print("Masukkan nominal pengeluaran (Rp) : ");  // Meminta user memasukkan nominal pengeluaran
        int nominal = sc.nextInt(); // input nomminal pengeluaran
        
        // Pengecekkan kondisi
        if (nominal <= 0){ // tampilan jika nominal kurang dari 0
            System.out.println("Gagal! Nominal pengeluaran harus lebih dari 0 yah sobat.");
        } else if (nominal > saldo) { // tampilan jika nominal lebih dari 0
            System.out.println("Gagal! Saldomu tidak mencukupi (Saldon: Rp." + saldo + ").");
        } else {
            // Saldo berkurang sesuai dengan pengeluaran
                saldo = saldo - nominal;

            // Masukkan ke dalam array dan akan di cetak jika memilih menu riwayat transaksi
            jenisTransaksi[jumlahTransaksi] = "Pengeluaran";
            // kategori yg akan dimasukkan ke dalam array berdasarkan kondisi ini
            if (pilihKategori == 4){
                kategoriTransaksi[jumlahTransaksi] = kebLainnya;
            } else {
                kategoriTransaksi[jumlahTransaksi] = kategori;
            }
            nominalTransaksi[jumlahTransaksi] = nominal;

            // Geser indeks ke slot berikutnya
            jumlahTransaksi++;

            System.out.println("Mantap!! Pengeluaranmu berhasil dicatat! Sisa saldomu: Rp " + saldo); // informasi saldo
            System.out.println("Jangan lupa untuk selalu Hidup HEMAT yahhh"); // Peringatan dari program
        }
    }
    static void evaluasiKeuangan() { // method menu ke 4
        System.out.println("\nEVALUASI & LAPORAN KEUANGAN"); // enter dan cetak judul method
        
        // deklarasi variabel toal pemasukan dan pengeluaran
        int totalPemasukan = 0;
        int totalPengeluaran = 0;

        // Menelusuri seluruh data transaksi yang sudah tersimpan di array
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (jenisTransaksi[i].equals("Pemasukan")) {
                totalPemasukan = totalPemasukan + nominalTransaksi[i]; 
            } else if (jenisTransaksi[i].equals("Pengeluaran")) {
                totalPengeluaran = totalPengeluaran + nominalTransaksi[i];
            }
        }
        // menampilkan informasi sebagai evaulasi dan laporan keuangan
        System.out.println("Total Pemasukan yg tercatat   : Rp " + totalPemasukan);
        System.out.println("Total Pengeluaran yg Tercatat : Rp " + totalPengeluaran);
        System.out.println("Sisa Saldomu saat Ini         : Rp " + saldo);
        System.out.println("------------------------------------------");

        // Evaluasi kondisi keuangan dari program
        if (saldo == 0) {
            System.out.println("Wahh saldomu habis nih! Segera atur ulang pengeluaranmu!!");
        } else if (totalPengeluaran > totalPemasukan) {
            System.out.println("Pengeluaranmu lebih besar dari pemasukan. Lebih hemat lagi ya!");
        } else {
            System.out.println("Kondisi keuangan aman dan terkendali, MANTAPP.");
        }
    }
    // Method jika memilih menu ke 4
    static void riwayatTransaksi() {
        System.out.println("\nRIWAYAT TRANSAKSI");// enter(\n) lalu tampilkan judul

        // Cek jika belum ada transaksi sama sekali
        if (jumlahTransaksi == 0) {
            System.out.println("wahh, belum ada transaksi yg tercatat sobattt.");
            return; // Keluar dari method jika kondisi ini dijalankan
        }
        // Menampilkan semua data transaksi dari indeks ke-0
        for (int i = 0; i < jumlahTransaksi; i++) {
            System.out.print(i + 1+". "); // Mencetak angka sebai urutan
            System.out.println("| "+ jenisTransaksi[i] + "| " + kategoriTransaksi[i] + "| => Rp " + nominalTransaksi[i]+"|");

        }        
    }
    static void keluar() { // method jika memilih kategori terakhir
        System.out.println("makasih yah sudah menggunakan Dompet Mahasiswa:)"); // ucapan terima kasih dari program
        System.out.println("Ratenya dong "+Nama+"..."); // Meminta rating untuk program dari user
        System.out.print("Pilih 1 sampai 5 Bintang yahh : ");
        // menampilkan bintang
        int Bintang = sc.nextInt();
            for ( int i = 1; i <= Bintang; i++){
                    System.out.print("* ");
            }
            System.out.println("");
        System.out.println("Thankss atas kerja samanya "+Nama+"");
    }
}
