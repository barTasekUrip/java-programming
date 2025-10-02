package Percabangan;

import java.util.Scanner;

public class percabanganIF_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka1 = 0, angka2 = 0;

        // Menampilkan menu pilihan
        System.out.println("Pilihan menu: ");
        System.out.println("1. Penentuan Angka Terbesar");
        System.out.println("2. Penentuan Angka Ganjil/Genap");
        System.out.print("Masukkan Pilihan Anda: ");
        int pilihanmenu = input.nextInt();

        // Menentukan aksi berdasarkan pilihan menu
        switch (pilihanmenu) {
            case 1:  // Penentuan angka terbesar
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                // Membandingkan angka pertama dan kedua
                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
                } else {
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
                }
                break;

            case 2:  // Penentuan angka ganjil/genap
                // Memeriksa angka pertama
                System.out.print("Inputkan Angka Pertama: ");
                angka1 = input.nextInt();

                System.out.print("Inputkan Angka Kedua: ");
                angka2 = input.nextInt();

                // Menentukan apakah angka pertama genap atau ganjil
                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                // Menentukan apakah angka kedua genap atau ganjil
                if (angka2 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                } else {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");
                }
                break;

            // Menangani input yang tidak valid
            default:
                System.out.println("Pilihan Anda tidak tersedia");
        }

        // Menutup scanner untuk mencegah resource leak
        input.close();
    }
}
