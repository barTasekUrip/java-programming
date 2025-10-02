package Percabangan;

import java.util.Scanner;

public class percabanganIF_8 {
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Meminta input angka pertama dari pengguna
        System.out.print("Inputkan angka pertama: ");
        int angka1 = input.nextInt();  // Menyimpan input pertama dalam variabel angka1

        // Meminta input angka kedua dari pengguna
        System.out.print("Inputkan angka kedua: ");
        int angka2 = input.nextInt();  // Menyimpan input kedua dalam variabel angka2

        // Percabangan IF untuk memeriksa apakah angka pertama genap atau ganjil
        if (angka1 % 2 == 0) {  // Memeriksa jika angka pertama genap
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
        } else {  // Jika angka pertama tidak genap, berarti ganjil
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
        }
    }
}
