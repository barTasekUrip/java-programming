import java.util.Scanner;
public class volumeTabung {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inputkan Jari2");
        int Jari2 = input.nextInt();

        System.out.print("Inputkan phi");
        double phi = input.nextDouble();

        System.out.print("Tentukan tinggi");
        int tinggi = input.nextInt();

        double volumeTabung = 2 * (phi * Jari2 * tinggi);
        System.out.println("\nMaka volumeTabung = " + volumeTabung); 

    }
    
}
