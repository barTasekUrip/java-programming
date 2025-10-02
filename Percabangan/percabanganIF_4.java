package Percabangan;

import java.io.*;

public class percabanganIF_4 {
    public static void main(String[] args) throws IOException {
       // Membuat objek BufferedReader untuk menerima input dari pengguna
       BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        // Menanyakan merk produk
        System.out.print("Merknya apa: ");
        String merk = input.readLine();  // Menyimpan merk yang dimasukkan oleh pengguna

        // Deklarasi variabel ukuran dan harga
        int ukuran = 0;  // Untuk menyimpan ukuran produk
        int harga = 0;   // Untuk menyimpan harga berdasarkan kondisi ukuran

        // Cek apakah merk yang dimasukkan adalah "ABC"
        if (merk.equals("ABC")) {
            // Jika merk adalah ABC, tanya ukuran produk
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());  // Menyimpan ukuran yang dimasukkan

            // Cek ukuran produk untuk menentukan harga
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 160000;  // Harga untuk ukuran 26-30
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 180000;  // Harga untuk ukuran 31-34
            }

            // Menampilkan hasil
            System.out.println("Merk: " + merk);   // Menampilkan merk yang dipilih
            System.out.println("Ukuran: " + ukuran); // Menampilkan ukuran yang dipilih
            System.out.println("Harga: Rp. " + harga); // Menampilkan harga berdasarkan ukuran

        } else if (merk.equals("DEF")) {  // Cek apakah merk yang dimasukkan adalah "DEF"
            // Jika merk adalah DEF, tanya ukuran produk
            System.out.print("Ukurannya apa: ");
            ukuran = Integer.parseInt(input.readLine());  // Menyimpan ukuran yang dimasukkan

            // Cek ukuran produk untuk menentukan harga
            if (ukuran >= 26 && ukuran <= 30) {
                harga = 210000;  // Harga untuk ukuran 26-30
            } else if (ukuran >= 31 && ukuran <= 34) {
                harga = 240000;  // Harga untuk ukuran 31-34
            }

            // Menampilkan hasil
            System.out.println("Merk: " + merk);   // Menampilkan merk yang dipilih
            System.out.println("Ukuran: " + ukuran); // Menampilkan ukuran yang dipilih
            System.out.println("Harga: Rp. " + harga); // Menampilkan harga berdasarkan ukuran

        } else {  // Jika merk yang dimasukkan bukan "ABC" atau "DEF"
            // Pesan error jika merk tidak valid
            System.out.println("Maaf, merk yang Anda inputkan tidak valid.");
        }
    }
}
