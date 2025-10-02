package Percabangan; //Nama suatu folder yang akan di isi dengan file

import java.util.Scanner; //Digunakan untuk memanggil kelas scanner dari paket java.util

public class percabanganIF_3 { //Mendeklarasikan suatu class
    public static void main(String[] args) { //Suatu keyword yang mendeklarasikan untuk menjalankan suatu program
        Scanner input = new Scanner(System.in); //Membuat objek Scanner untuk mengambil input dari user

        System.out.print("Inputkan score angka: "); //Diminta untuk memasukkan score angka anda dengan sistem system.out.print
        int score = input.nextInt(); //Untuk mendeklarasikan variabel yang ber tipe data int

        String nilaihuruf; //Untuk mendeklarasikan variabel bertipe data string

        if (score >= 80 && score <= 100) { // Jika score antara 80 dan 100 (inklusif)
            nilaihuruf = "A"; // Nilai hurufnya adalah A
        } else if (score >= 71 && score <= 80) { // Jika score antara 71 dan 80 (inklusif)
            nilaihuruf = "B"; // Nilai hurufnya adalah B
        } else if (score >= 51 && score <= 70) { // Jika score antara 51 dan 70 (inklusif)
            nilaihuruf = "C"; // Nilai hurufnya adalah C
        } else if (score >= 21 && score <= 50) { // Jika score antara 21 dan 50 (inklusif)
            nilaihuruf = "D"; // Nilai hurufnya adalah D
        } else { // Jika score kurang dari atau sama dengan 20
            nilaihuruf = "E"; // Nilai hurufnya adalah E
        }
        
        System.out.println("Nilainya adalah " + nilaihuruf); //Mencetak hasil input dari user dan nilai huruf setiap berbeda angka
            

    }
    
}
