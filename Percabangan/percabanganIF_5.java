package Percabangan; 

import java.util.Scanner;

public class percabanganIF_5 { 
    public static void main(String[] args) {
        // Membaca input dari pengguna menggunakan Scanner
        Scanner input = new Scanner(System.in);

        // Meminta pengguna untuk memasukkan angka hari
        System.out.print("Inputkan angka hari: ");
        int angkahari = input.nextInt();  // Menyimpan angka hari yang dimasukkan pengguna

        // Menentukan hari berdasarkan angka yang dimasukkan dengan menggunakan switch
        switch (angkahari) {
            case 1:
                System.out.println("Hari Minggu");  // Jika angka 1, tampilkan "Hari Minggu"
                break;  // Keluar dari switch setelah case 1 dieksekusi
            case 2:
                System.out.println("Hari Senin");  // Jika angka 2, tampilkan "Hari Senin"
                break;  // Keluar dari switch setelah case 2 dieksekusi
            case 3:
                System.out.println("Hari Selasa");  // Jika angka 3, tampilkan "Hari Selasa"
                break;  // Keluar dari switch setelah case 3 dieksekusi
            case 4:
                System.out.println("Hari Rabu");  // Jika angka 4, tampilkan "Hari Rabu"
                break;  // Keluar dari switch setelah case 4 dieksekusi
            case 5:
                System.out.println("Hari Kamis");  // Jika angka 5, tampilkan "Hari Kamis"
                break;  // Keluar dari switch setelah case 5 dieksekusi
            case 6:
                System.out.println("Hari Jumat");  // Jika angka 6, tampilkan "Hari Jumat"
                break;  // Keluar dari switch setelah case 6 dieksekusi
            case 7:
                System.out.println("Hari Sabtu");  // Jika angka 7, tampilkan "Hari Sabtu"
                break;  // Keluar dari switch setelah case 7 dieksekusi
            default:
                System.out.println("Angka yang anda inputkan tidak tersedia");  // Jika angka yang dimasukkan bukan 1-7, tampilkan pesan error
        }

        input.close();  // Menutup objek Scanner setelah selesai digunakan
    }
}
