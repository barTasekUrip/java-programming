package Percabangan;

import java.util.Scanner;

public class percabanganIF_7 {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Meminta input angka pertama dari pengguna
        System.out.print("Inputkan angka pertama: ");
        int angka1 = input.nextInt();  // Menyimpan input pertama dalam variabel angka1

        // Meminta input angka kedua dari pengguna
        System.out.print("Inputkan angka kedua: ");
        int angka2 = input.nextInt();  // Menyimpan input kedua dalam variabel angka2

        // Percabangan IF untuk membandingkan angka1 dan angka2
        if (angka1 > angka2) {  // Jika angka pertama lebih besar dari angka kedua
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
        } else {  // Jika angka pertama tidak lebih besar, berarti angka kedua lebih besar atau keduanya sama
            System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
        }

        input.close();  // Menutup objek Scanner setelah selesai digunakan
    }
}
