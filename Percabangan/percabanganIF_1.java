package Percabangan; //Nama suatu folder yang akan di isi dengan file

import java.util.Scanner; //Digunakan untuk memanggil kelas scanner dari paket java.util

public class percabanganIF_1 {  //Mendeklarasikan suatu class
    public static void main(String[] args) { //Suatu keyword yang mendeklarasikan untuk menjalankan suatu program
        Scanner input = new Scanner(System.in);  //Membuat objek Scanner untuk mengambil input dari user
        int belanja; //Untuk mendeklarasikan variabel yang ber tipe data int

        System.out.print("Inputkan total belanja anda"); //Diminta untuk memasukkan total belanja anda dengan sistem system.out.print
        belanja = input.nextInt(); //Meminta untuk memasukkan input secara manual

        if (belanja >= 500000) { //Jika keyword if terpenuhi, maka muncullah sebuah kata "Selamat! Anda memenangakan hadiah gantungan kunci"
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci"); //Mencetak kata "Selamat! Anda memenangkan hadiah gantungan kunci"

        }

            
    }
    
}
