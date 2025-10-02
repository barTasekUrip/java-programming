package Percabangan; //Nama suatu folder yang akan di isi dengan file

import java.util.Scanner; //Digunakan untuk memanggil kelas scanner dari paket java.util

public class percabanganIF_2 { //Mendeklarasikan suatu class
    public static void main(String[] args) { //Suatu keyword yang mendeklarasikan untuk menjalankan suatu program
        
        int belanja; //Untuk mendeklarasikan variabel yang ber tipe data int

        System.out.print("Inputkan total belanja anda: "); //Diminta untuk memasukkan total belanja anda dengan sistem system.out.print
        belanja = input.nextInt(); //Meminta untuk memasukkan input secara manual

        if (belanja >= 500000) { //Jika keyword if terpenuhi, maka muncullah sebuah kata "Selamat! Anda memenangakan hadiah gantungan kunci"
            System.out.println("Selamat! Anda mendaptakan hadiah gantungan kunci"); //Mencetak kata "Selamat! Anda memenangkan hadiah gantungan kunci"
        } else { 
            int selisihbelanja = 500000 - belanja;
            System.out.println("Belanja anda kurang dari Rp. 500.000");
            System.out.println("Silakan tambah lagi belanjanya senialai Rp. " + selisihbelanja);
            System.out.println("Agar mendapatkan bonus gantungan kunci");

        

        
        }
    }
    
}
