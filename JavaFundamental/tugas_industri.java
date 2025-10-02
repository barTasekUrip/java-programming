package JavaFundamental;

import java.util.Scanner;

public class tugas_industri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("PT.Humma Tech"); 
        System.out.print("Apakah anda bersedia bekerja di PT.Humma Tech? : ");
        String a = input.nextLine();
        System.out.print("Apakah anda bersedia dengan pekerjaan yang sangat banya? : ");
        String b = input.nextLine();

        String hasil;

        if (a != "ya" && b != "ya") {
            System.out.println("Selamat anda diterima diperusahaan PT.Humma Tech.");
        } else {
            System.out.println("Maaf anda belum diterima.");

        }
        
    }
    
}
