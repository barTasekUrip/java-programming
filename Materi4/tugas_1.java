package Materi4;
import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama lengkap: ");
        String nama = input.nextLine();

        System.out.print("Usia: ");
        int usia = input.nextInt();

        System.out.print("Kota asal: ");
        String kotaasal = input.next();

        System.out.print("Tinggi Badan: ");
        double tinggi = input.nextDouble();

        System.out.println("Berat badan");
        double Berat = input.nextDouble();

        System.out.println("\n======= Output =======");
        System.out.println("Nama lengkap: " + nama);
        System.out.println("Usia: " + usia);
        System.out.println("Kota Asal: " + kotaasal);
        System.out.println("Tinggi Badan: " + tinggi);
        System.out.println("Berat badan: " + Berat);
    }
}


