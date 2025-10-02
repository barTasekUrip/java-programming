package materiPerulangan;

import java.util.Scanner;

public class tugasPerulangan_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawabanUser = " tidak";

        while (! jawabanUser.equalsIgnoreCase("ya")) {
            System.out.print("Apakah anda ingin keluar? Jawab (ya/tidak): ");
            jawabanUser = input.nextLine();

            
            
        }
        
    }
    
}
