package materiPerulangan;

import java.util.Scanner;

public class tugasPerulangan_7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Penambahan = 2;
        int nilai = 3;

        System.out.print("Inputkan jumlah deret");
        int jumlahderet = input.nextInt();

        for (int i = 1; i <= jumlahderet; i++) {
            System.out.print(nilai + " \t");
            nilai += Penambahan;
            Penambahan++;

        }
   
    }
    
}
