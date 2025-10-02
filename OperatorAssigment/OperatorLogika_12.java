package OperatorAssigment;

import java.util.Scanner;

public class OperatorLogika_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Seleksi pegawai mensyaratkan tinggi minimal 160 dan nilai UN minimal 80
        //Variabel ini adalah tinggi dan nilai UN dari calon pegawai yang ikut seleksi
        System.out.print("Inputkkan tinggi badan calon pegawai: ");
        int tinggi = input.nextInt();
        System.out.print("Inputkan nilai UN calon pegawai: ");
        int nilaiUN = input.nextInt();

        //Karena aturannya tinggi minimal 160 dan nilai UN minimal 80
        //Maka aturan tersebut menjadi pembanding
        //Yang mana kedua syarat tersebut dihubungkan dengan operator logika AND
        boolean hasilseleksi = (tinggi >= 160) && (nilaiUN >= 80);
        System.out.println("Hasil seleksi pegawai: " + hasilseleksi);
    }
    
}
