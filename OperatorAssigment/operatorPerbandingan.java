package OperatorAssigment;

public class operatorPerbandingan {
    public static void main(String[] args) {
        boolean hasilperbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nNilai b = " + b + "\n");

        //Membandingkan apakah a dengan b sama?
        hasilperbandingan = a == b;
        System.out.println("a == b ? " + hasilperbandingan);

        //Membandingkan apakah a tidak sama dengan b?
        hasilperbandingan = a != b;
        System.out.println("a != b ? " + hasilperbandingan);

        //Membandingkan apakah a lebih besar dari b?
        hasilperbandingan = a > b;
        System.out.println("a > b ? " + hasilperbandingan);

        //Membandingkan apakah a lebih kecil dari b?
        hasilperbandingan = a < b;
        System.out.println("a < b ? " + hasilperbandingan);


    }
    
}